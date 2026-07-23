// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_FROZEN_FOR_TOKEN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_IS_TREASURY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_STILL_OWNS_NFTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TOKEN_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_ID_REPEATED_IN_TOKEN_LIST;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_IS_PAUSED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TOKEN_NOT_ASSOCIATED_TO_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.TRANSACTION_REQUIRES_ZERO_TOKEN_BALANCES;
import static com.hedera.hapi.node.base.TokenType.NON_FUNGIBLE_UNIQUE;
import static com.hedera.node.app.hapi.fees.usage.SingletonEstimatorUtils.ESTIMATOR_UTILS;
import static com.hedera.node.app.hapi.fees.usage.crypto.CryptoOpsUsage.txnEstimateFactory;
import static com.hedera.node.app.service.token.impl.handlers.BaseCryptoHandler.hasAccountNumOrAlias;
import static com.hedera.node.app.spi.fees.Fees.CONSTANT_FEE_DATA;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateFalsePreCheck;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.hapi.node.token.TokenDissociateTransactionBody;
import com.hedera.node.app.hapi.fees.usage.SigUsage;
import com.hedera.node.app.hapi.fees.usage.token.TokenDissociateUsage;
import com.hedera.node.app.hapi.utils.CommonPbjConverters;
import com.hedera.node.app.hapi.utils.fee.SigValueObj;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.WritableTokenRelationStore;
import com.hedera.node.app.service.token.impl.util.TokenHandlerHelper;
import com.hedera.node.app.service.token.impl.util.TokenRelListCalculator;
import com.hedera.node.app.service.token.impl.validators.TokenListChecks;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.validation.ExpiryValidator;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hederahashgraph.api.proto.java.FeeData;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class contains all workflow-related functionality regarding {@link
 * HederaFunctionality#TOKEN_DISSOCIATE_FROM_ACCOUNT}.
 */
@Singleton
public class TokenDissociateFromAccountHandler implements TransactionHandler {

    // a sentinel value for headTokenId to indicate that no tokens are associated with the account
    private static final TokenID NO_ASSOCIATED_TOKENS = TokenID.newBuilder().tokenNum(-1).build();

    /**
     * Default constructor for injection.
     */
    @Inject
    public TokenDissociateFromAccountHandler() {
        // exists for injection
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void handle(@NonNull final HandleContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Performs checks that require state and context.
     */
    @NonNull
    private ValidatedResult validateSemantics(@NonNull final AccountID accountId, @NonNull final List<TokenID> tokenIds, @NonNull final WritableAccountStore accountStore, @NonNull final ReadableTokenStore tokenStore, @NonNull final WritableTokenRelationStore tokenRelStore, @NonNull final ExpiryValidator expiryValidator) {
        // Check that the account is usable
        final var acct = TokenHandlerHelper.getIfUsable(accountId, accountStore, expiryValidator, INVALID_ACCOUNT_ID);
        // Construct the dissociation for each token ID
        final var dissociations = new ArrayList<Dissociation>();
        for (final var tokenId : tokenIds) {
            final var tokenRel = tokenRelStore.get(accountId, tokenId);
            validateTrue(tokenRel != null, TOKEN_NOT_ASSOCIATED_TO_ACCOUNT);
            // Here we check/retrieve a token that may not be "usable," but since we are dissociating token relations,
            // we don't require a usable token (or even an existing token). We only need to update the token relation
            validateTrue(tokenId.tokenNum() > 0, INVALID_TOKEN_ID);
            final var possiblyUnusableToken = tokenStore.get(tokenId);
            final TokenRelation dissociatedTokenTreasuryRel;
            if (possiblyUnusableToken != null) {
                validateFalse(possiblyUnusableToken.paused(), TOKEN_IS_PAUSED);
                // If there is no treasury, or the token is deleted, we don't return
                // the dissociated balance to the treasury
                if (!possiblyUnusableToken.deleted() && possiblyUnusableToken.treasuryAccountId() != null) {
                    final var tokenTreasuryAcct = possiblyUnusableToken.treasuryAccountId();
                    dissociatedTokenTreasuryRel = tokenRelStore.get(tokenTreasuryAcct, tokenId);
                } else {
                    dissociatedTokenTreasuryRel = null;
                }
            } else {
                // If the token isn't found, assume the treasury token rel is null
                dissociatedTokenTreasuryRel = null;
            }
            final Dissociation dissociation = new Dissociation(possiblyUnusableToken, tokenRel, acct, dissociatedTokenTreasuryRel);
            dissociations.add(dissociation);
        }
        return new ValidatedResult(acct, dissociations);
    }

    private record ValidatedResult(@NonNull Account account, @NonNull List<Dissociation> dissociations) {
    }

    private record Dissociation(@Nullable Token token, // This is the relation of the submitted account ID and the token ID
    @NonNull TokenRelation tokenRel, @NonNull Account acct, // This is the relation of the token's treasury account ID and the token ID
    @Nullable TokenRelation treasuryTokenRel) {
    }

    @NonNull
    @Override
    public Fees calculateFees(@NonNull final FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData usageGiven(final com.hederahashgraph.api.proto.java.TransactionBody txn, final SigValueObj svo, final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
