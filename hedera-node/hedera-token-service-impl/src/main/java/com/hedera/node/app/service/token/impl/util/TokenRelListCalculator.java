// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.util;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Class that computes the expected results of a token relation operation. That is to say, given a
 * collection of token relations linked together through some combination of {@code prev()} and
 * {@code next()} pointers, this class computes the expected results of modifying these token
 * relationships in some way
 */
public class TokenRelListCalculator {

    private static final Logger log = LogManager.getLogger(TokenRelListCalculator.class);

    private final ReadableTokenRelationStore tokenRelStore;

    /**
     * Constructs a new {@link TokenRelListCalculator} object.
     * @param tokenRelStore the token relation store to use for fetching token relations
     */
    public TokenRelListCalculator(@NonNull final ReadableTokenRelationStore tokenRelStore) {
        this.tokenRelStore = requireNonNull(tokenRelStore);
    }

    @NonNull
    public TokenRelsRemovalResult removeTokenRels(@NonNull final Account account, @NonNull final List<TokenRelation> tokenRelsToDelete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private List<TokenRelation> filterNullsAndDuplicates(final List<TokenRelation> tokenRelsToDelete) {
        // We could use a simple .stream() for this functionality, but don't do so in order to avoid the performance
        // overhead
        final var cleaned = new ArrayList<TokenRelation>(tokenRelsToDelete.size());
        for (final TokenRelation tokenRel : tokenRelsToDelete) {
            if (tokenRel != null && !cleaned.contains(tokenRel)) {
                cleaned.add(tokenRel);
            }
        }
        return cleaned;
    }

    /**
     * Getter method that prioritizes current updates to token relations, and falls back to other
     * sources if no updates for that token relation yet exist.
     *
     * @param updatedTokenRels the collection of token relations that have been updated from their
     *                         original state. Passed in as a map of Token ID -> Token Relation for
     *                         convenience in looking up token relations
     * @param tokenRelsToDeleteByTokenId the collection of token relations that are to be deleted.
     *                                   Also passed in as a map of Token ID -> Token Relation
     *                                   for convenience
     * @param accountId the account ID of the account that the token relations belong to (all token
     *                 relation account IDs must match this value)
     * @param tokenIdToLookup the token ID of the token relation to retrieve
     */
    @Nullable
    private TokenRelation getInPriorityOrder(@NonNull final Map<TokenID, TokenRelation> updatedTokenRels, @NonNull final Map<TokenID, TokenRelation> tokenRelsToDeleteByTokenId, @NonNull final AccountID accountId, final TokenID tokenIdToLookup) {
        // when prev/next is null
        if (tokenIdToLookup == null)
            return null;
        // First we check for the token rel (accountId, token ID) in the updated token relations. This way we get the
        // most recent prev/next pointer changes even though these changes haven't been committed to any store
        final var updatedTokenRelsValue = updatedTokenRels.get(tokenIdToLookup);
        if (updatedTokenRelsValue != null)
            return updatedTokenRelsValue;
        // Next we check for the token rel in our already-loaded collection of token relations to delete
        final var tokensToDeleteRelsValue = tokenRelsToDeleteByTokenId.get(tokenIdToLookup);
        if (tokensToDeleteRelsValue != null)
            return tokensToDeleteRelsValue;
        // Finally, if we haven't found the token rel already, we resort to the token relation store to retrieve it (if
        // it exists)
        return tokenRelStore.get(accountId, tokenIdToLookup);
    }

    /**
     * This method's only job is to create new token relation objects with updated pointers. Given a
     * target token rel (which, by the way, is NOT passed in as an argument), this computes the previous
     * and next token relation objects with updated pointers that will NOT point to the target token
     * relation to remove
     *
     * @param prevTokenRel the previous token relation pointing forward to the target token relation
     * @param nextTokenRel the next token relation pointing back to the target token relation
     * @return a {@link TokenRelPointerUpdateResult} object containing the token relation objects
     * with updated previous and next pointers
     */
    @NonNull
    private TokenRelPointerUpdateResult updatePointersSurroundingTargetTokenRel(@Nullable TokenRelation prevTokenRel, @Nullable final TokenRelation nextTokenRel) {
        final var prevTokenRelTokenId = prevTokenRel != null ? prevTokenRel.tokenId() : null;
        final var nextTokenRelTokenId = nextTokenRel != null ? nextTokenRel.tokenId() : null;
        // Create a copy of `prevTokenRel` with `prevTokenRel.nextToken()` now pointing to `nextTokenRel.tokenNumber()`
        // instead of `targetTokenRel.tokenNumber()`. If `prevTokenRel` is null, then no updated token relation will be
        // created, indicating that there is/was no previous token relation to be updated
        final TokenRelation newPrevTokenRel = prevTokenRel != null ? prevTokenRel.copyBuilder().nextToken(nextTokenRelTokenId).build() : null;
        // Likewise, create a copy of nextTokenRel that points to `prevTokenRel` instead of `targetTokenRel`. Like
        // `prevTokenRel`, if `nextTokenRel` is null, then `newNextTokenRel` will be passed as null to the {@code Pair}
        // return value
        final TokenRelation newNextTokenRel = nextTokenRel != null ? nextTokenRel.copyBuilder().previousToken(prevTokenRelTokenId).build() : null;
        return new TokenRelPointerUpdateResult(newPrevTokenRel, newNextTokenRel);
    }

    /**
     * Given an account's current head token number and a collection of token relations to remove,
     * this method computes the expected new head token number for the account.
     *
     * <p>
     * <b>Note:</b> if the given token rels are in an illegal state, a fallback null value will be
     * returned instead of throwing an exception
     *
     * @param currentHeadTokenId the account's current head token id, i.e. the head token number that may change
     * @param account the account (object, not ID) that the token is related to
     * @param tokenRelsToDeleteByTokenId a map of token relations to delete, keyed by token ID for convenience of lookup
     * @return the new head token number for the account
     */
    private TokenID calculateHeadTokenAfterDeletions(final TokenID currentHeadTokenId, @NonNull final Account account, @NonNull final Map<TokenID, TokenRelation> updatedTokenRels, @NonNull final Map<TokenID, TokenRelation> tokenRelsToDeleteByTokenId) {
        final var accountId = account.accountId();
        if (currentHeadTokenId == null) {
            // there is no head token number to begin with, so we return null
            return null;
        }
        // Calculate the new head token id by walking the linked token rels until we find a token rel that is not in
        // the list of token rels to delete
        var currentTokenId = currentHeadTokenId;
        // We use a safety counter to prevent infinite loops in case of a bug
        var safetyCounter = 0;
        TokenRelation currentWalkedTokenRel;
        do {
            currentWalkedTokenRel = updatedTokenRels.containsKey(currentTokenId) ? updatedTokenRels.get(currentTokenId) : tokenRelStore.get(accountId, currentTokenId);
            if (currentWalkedTokenRel != null) {
                if (!tokenRelsToDeleteByTokenId.containsKey(currentWalkedTokenRel.tokenId())) {
                    // we found the first existing token rel that is not in the list of token rels to delete
                    break;
                } else {
                    // we found a non-null token rel, but it is in the list of token rels to delete; we therefore
                    // continue walking the linked token rels
                    currentTokenId = currentWalkedTokenRel.nextToken();
                }
            } else {
                // We reached the end of the linked token rel pointers chain; there is no token rel that will qualify as
                // the new head token number. We therefore set the new head token number to null and exit the do-while
                // loop (since `currentWalkedTokenRel` is null)
                currentTokenId = null;
            }
            // Default to a null pointer for infinite looping cases
            if (safetyCounter++ > account.numberAssociations()) {
                log.error("Encountered token rels list that exceeds total token associations for account {}.{}.{}", account.accountId().shardNum(), account.accountId().realmNum(), account.accountId().accountNum());
                return null;
            }
        } while (currentWalkedTokenRel != null && currentTokenId != null);
        // At this point, `currentTokenNum` is either null (if we reached the end of the linked token rel pointers
        // chain), zero if a token rel's previous or next pointer was incorrectly set to zero (e.g. initialized by
        // default to zero and not set), or the token number of the first token rel that will NOT be deleted. In the
        // first two cases, this value is the account's new head token number. Otherwise, return null
        return currentTokenId != null && currentTokenId.tokenNum() > 0 ? currentTokenId : null;
    }

    /**
     * This record contains the <b>overall</b> (simulated) results of removing token relations from
     * an account's token relations list. <b>If any change to state must be made as a result of token
     * relation removals, these objects must all be saved to their appropriate entities and stores
     * after obtaining this result</b>
     *
     * @param updatedHeadTokenId the new head token ID for the account. Save this as the account
     *                           entity's new head token number
     * @param updatedTokenRelsStillInChain the updated token relations that are still in the account's
     *                                     token relations list. None of the previous and next pointers
     *                                     on these token relations should point to any of the token
     *                                     relations in {@code tokenRelsToDelete}
     */
    public record TokenRelsRemovalResult(@Nullable TokenID updatedHeadTokenId, @NonNull List<TokenRelation> updatedTokenRelsStillInChain) {
    }

    private record TokenRelPointerUpdateResult(@Nullable TokenRelation updatedPrevTokenRel, @Nullable TokenRelation updatedNextTokenRel) {
    }
}
