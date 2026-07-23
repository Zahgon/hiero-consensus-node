// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_KYC_NOT_GRANTED_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.FAIL_INVALID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_TOKEN_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_MINT_AMOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TREASURY_ACCOUNT_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_ENTITIES_IN_PRICE_REGIME_HAVE_BEEN_CREATED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.NO_REMAINING_AUTOMATIC_ASSOCIATIONS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKENS_PER_ACCOUNT_LIMIT_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_ALREADY_ASSOCIATED_TO_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_MAX_SUPPLY_REACHED;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TokenAssociation;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenSupplyType;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.hapi.node.token.TokenUpdateTransactionBody;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.WritableTokenRelationStore;
import com.hedera.node.app.service.token.impl.WritableTokenStore;
import com.hedera.node.app.service.token.impl.util.TokenHandlerHelper;
import com.hedera.node.app.service.token.impl.util.TokenKey;
import com.hedera.node.app.spi.validation.ExpiryValidator;
import com.hedera.node.config.data.EntitiesConfig;
import com.hedera.node.config.data.TokensConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Provides common functionality for token handlers.
 */
public class BaseTokenHandler {

    private static final Logger log = LogManager.getLogger(BaseTokenHandler.class);

    /**
     * The set of token keys that are not admin keys.
     */
    protected static final Set<TokenKey> NON_ADMIN_TOKEN_KEYS = EnumSet.complementOf(EnumSet.of(TokenKey.ADMIN_KEY));

    /**
     * The set of all token keys.
     */
    protected static final Set<TokenKey> TOKEN_KEYS = EnumSet.allOf(TokenKey.class);

    /**
     * The value for unlimited automatic associations.
     */
    public static final int UNLIMITED_AUTOMATIC_ASSOCIATIONS = -1;

    protected long mintFungible(@NonNull final Token token, @NonNull final TokenRelation treasuryRel, final long amount, @NonNull final WritableAccountStore accountStore, @NonNull final WritableTokenStore tokenStore, @NonNull final WritableTokenRelationStore tokenRelationStore, @NonNull final ExpiryValidator expiryValidator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long changeSupply(@NonNull final Token token, @NonNull final TokenRelation treasuryRel, final long amount, @NonNull final ResponseCodeEnum invalidSupplyCode, @NonNull final WritableAccountStore accountStore, @NonNull final WritableTokenStore tokenStore, @NonNull final WritableTokenRelationStore tokenRelationStore, @NonNull final ExpiryValidator expiryValidator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createAndLinkTokenRels(@NonNull final Account account, @NonNull final List<Token> tokens, @NonNull final WritableAccountStore accountStore, @NonNull final WritableTokenRelationStore tokenRelStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Link all the new token relations created for the account together, and then link them to the account.
     * @param account the account to link the tokens to
     * @param newTokenRels the new token relations to link to the account
     * @param tokenRelStore the token relation store
     */
    private void linkTokenRels(@NonNull final Account account, @NonNull final List<TokenRelation> newTokenRels, @NonNull final WritableTokenRelationStore tokenRelStore) {
        // Now all the NEW token relations are linked together, but they are not yet linked to the account. First,
        // compute where the account's current head token number should go in the linked list of tokens
        final var currentHeadTokenNum = account.headTokenId();
        // NOTE: if currentHeadTokenNum is less than 1, it means the account isn't associated with any tokens yet, so
        // we'll just set the head to the first token, i.e. the first token ID list from the transaction (since the new
        // tokenRels are all linked, and in the order of the token IDs as they appeared in the original list)
        if (isValidTokenId(currentHeadTokenNum)) {
            // The account is already associated with some tokens, so we need to insert the new
            // tokenRels at the beginning of the list of existing token numbers first. We start by
            // retrieving the token rel object with the currentHeadTokenNum at the head of the
            // account
            final var headTokenRel = tokenRelStore.get(account.accountId(), currentHeadTokenNum);
            if (headTokenRel != null) {
                // Recreate the current head token's tokenRel, but with its previous pointer set to
                // the last of the new tokenRels. This links the new token rels to the rest of the
                // token rels connected via the old head token rel
                final var lastOfNewTokenRels = newTokenRels.remove(newTokenRels.size() - 1);
                final var headTokenAsNonHeadTokenRel = headTokenRel.copyBuilder().previousToken(lastOfNewTokenRels.tokenId()).// the old head token rel is no longer the head
                build();
                // Also connect the last of the new tokenRels to the old head token rel
                newTokenRels.add(lastOfNewTokenRels.copyBuilder().nextToken(headTokenAsNonHeadTokenRel.tokenId()).build());
                tokenRelStore.put(headTokenAsNonHeadTokenRel);
            } else {
                // This shouldn't happen, but if it does we'll log the error and continue with creating the token
                // associations
                AccountID accountId = account.accountId();
                log.error("Unable to get head tokenRel for account {}.{}.{}, token {}.{}.{}! " + "Linked-list relations are likely in a bad state", accountId.shardNum(), accountId.realmNum(), accountId.accountNum(), currentHeadTokenNum.shardNum(), currentHeadTokenNum.realmNum(), currentHeadTokenNum.tokenNum());
            }
        }
    }

    /**
     * Creates list of {@link TokenRelation}s for each token association to account.
     * @param account the account to link the tokens to
     * @param tokens the tokens to link to the account
     * @return the list of token relations to be added
     */
    private List<TokenRelation> createTokenRelsToAccount(@NonNull final Account account, @NonNull final List<Token> tokens) {
        final var newTokenRels = new ArrayList<TokenRelation>();
        for (int i = 0; i < tokens.size(); i++) {
            final var token = tokens.get(i);
            // Link each of the new token IDs together in a doubly-linked list way by setting each
            // token relation's previous and next token IDs.
            // Compute the previous and next token IDs.
            TokenID prevTokenId = null;
            TokenID nextTokenId = null;
            if (i - 1 >= 0) {
                // if there is a previous token
                prevTokenId = Optional.ofNullable(tokens.get(i - 1)).map(Token::tokenId).orElse(null);
            }
            if (i + 1 < tokens.size()) {
                // if there is a next token
                nextTokenId = Optional.ofNullable(tokens.get(i + 1)).map(Token::tokenId).orElse(null);
            }
            // Create the new token relation
            boolean isTreasuryAccount = Objects.equals(token.treasuryAccountId(), account.accountId());
            final var isFrozen = token.hasFreezeKey() && token.accountsFrozenByDefault() && !isTreasuryAccount;
            final var kycGranted = !token.hasKycKey() || isTreasuryAccount;
            final var newTokenRel = new TokenRelation(token.tokenId(), account.accountId(), 0, isFrozen, kycGranted, false, prevTokenId, nextTokenId);
            newTokenRels.add(newTokenRel);
        }
        return newTokenRels;
    }

    protected TokenRelation autoAssociate(@NonNull final AccountID accountId, @NonNull final Token token, @NonNull final WritableAccountStore accountStore, @NonNull final WritableTokenRelationStore tokenRelStore, @NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void adjustBalance(@NonNull final TokenRelation tokenRel, @NonNull final Account account, final long adjustment, @NonNull final WritableTokenRelationStore tokenRelStore, @NonNull final WritableAccountStore accountStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validateNotFrozenAndKycOnRelation(@NonNull final TokenRelation rel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ------------------------- Helper functions ------------------------- */
    protected static boolean updatesAdminOnlyNonKeyTokenProperty(@NonNull final TokenUpdateTransactionBody op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static TokenID asToken(final long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidTokenId(final TokenID tokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TokenAssociation asTokenAssociation(final TokenID tokenId, final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasUnlimitedAutoAssociations(@NonNull final Account account, @NonNull EntitiesConfig entitiesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
