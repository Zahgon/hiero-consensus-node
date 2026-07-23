// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static com.hedera.hapi.node.base.ResponseCodeEnum.FAIL_INVALID;
import static com.hedera.hapi.node.base.TokenType.NON_FUNGIBLE_UNIQUE;
import static com.hedera.node.app.service.token.impl.comparator.TokenComparators.ACCOUNT_AMOUNT_COMPARATOR;
import static com.hedera.node.app.service.token.impl.comparator.TokenComparators.NFT_TRANSFER_COMPARATOR;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingRewardsHelper.asAccountAmounts;
import static com.hedera.node.app.service.token.impl.handlers.transfer.customfees.AdjustmentUtils.addExactOrThrowReason;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.state.common.EntityIDPair;
import com.hedera.hapi.node.state.token.Token;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public abstract class RecordFinalizerBase {

    protected static final AccountID ZERO_ACCOUNT_ID = AccountID.newBuilder().accountNum(0).build();

    /**
     * Whether system entities are being created (which in particular requires non-zero sum
     * hbar balance changes).
     */
    protected abstract boolean systemEntitiesCreated();

    @NonNull
    protected Map<AccountID, Long> hbarChangesFrom(@NonNull final WritableAccountStore writableAccountStore, final long maxLegalBalance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum IsCryptoTransfer {

        YES, NO
    }

    @NonNull
    protected Map<EntityIDPair, Long> tokenRelChangesFrom(@NonNull final WritableTokenRelationStore writableTokenRelStore, @NonNull final IsCryptoTransfer isCryptoTransfer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected List<TokenTransferList> asTokenTransferListFrom(@NonNull final Map<EntityIDPair, Long> fungibleChanges, @NonNull final IsCryptoTransfer isCryptoTransfer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Map<TokenID, List<NftTransfer>> nftChangesFrom(@NonNull final WritableNftStore writableNftStore, @NonNull final WritableTokenStore writableTokenStore, final Map<EntityIDPair, Long> tokenRelChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if both the original token and modified token exist and the treasury account ID has changed.
     * @param originalToken the {@link Token} representing the original token
     * @param modifiedToken the {@link Token} representing the modified token
     * @return true if both the original token and modified token exist and the treasury account ID has changed
     */
    private static boolean bothExistButTreasuryChanged(@Nullable final Token originalToken, @NonNull final Token modifiedToken) {
        return originalToken != null && !originalToken.treasuryAccountId().equals(modifiedToken.treasuryAccountIdOrElse(AccountID.DEFAULT));
    }

    /**
     * Updates the given {@link Map} of {@link TokenID} to {@link List} of {@link NftTransfer} representing the nft
     * ownership changes.
     * While building the nft changes, we also update the token relation changes. If there are any token relation
     * changes for the sender and receiver of the NFTs, we reduce the balance change for that relation by 1 for the
     * receiver and increment the balance change for sender by 1. This is to ensure that the NFT transfer is not double
     * counted in the token relation changes and the NFT changes.
     * We also update the token relation changes for the treasury account when the treasury account changes.
     *
     * @param nftId             the {@link NftID} representing the nft
     * @param senderAccountId   the {@link AccountID} representing the sender account ID
     * @param receiverAccountId the {@link AccountID} representing the receiver account ID
     * @param nftChanges        the {@link Map} of {@link TokenID} to {@link List} of {@link NftTransfer} representing the nft
     * @param tokenRelChanges  the {@link Map} of {@link EntityIDPair} to {@link Long} representing the token relation
     */
    private static void updateNftChanges(final NftID nftId, final AccountID senderAccountId, final AccountID receiverAccountId, final Map<TokenID, List<NftTransfer>> nftChanges, @Nullable final Map<EntityIDPair, Long> tokenRelChanges) {
        final var isMint = senderAccountId.accountNum() == 0;
        final var isWipeOrBurn = receiverAccountId.accountNum() == 0;
        final var isTreasuryChange = nftId.serialNumber() == -1;
        final var nftTransfer = NftTransfer.newBuilder().serialNumber(nftId.serialNumber()).senderAccountID(senderAccountId).receiverAccountID(receiverAccountId).build();
        if (!nftChanges.containsKey(nftId.tokenId())) {
            nftChanges.put(nftId.tokenId(), new ArrayList<>());
        }
        final var currentNftChanges = nftChanges.get(nftId.tokenId());
        currentNftChanges.add(nftTransfer);
        nftChanges.put(nftId.tokenId(), currentNftChanges);
        if (!tokenRelChanges.isEmpty()) {
            final var receiverEntityIdPair = EntityIDPair.newBuilder().accountId(receiverAccountId).tokenId(nftId.tokenId()).build();
            final var senderEntityIdPair = EntityIDPair.newBuilder().accountId(senderAccountId).tokenId(nftId.tokenId()).build();
            if (isMint || isWipeOrBurn || isTreasuryChange) {
                // The mint amount is not shown in the token transfer list. So for a mint transaction we need not show
                // the token transfer changes to treasury. If it is a treasury change, we need not show the transfer
                // changes to treasury
                tokenRelChanges.remove(receiverEntityIdPair);
                tokenRelChanges.remove(senderEntityIdPair);
            } else {
                // Because the NFT transfer list already contains all information about how the
                // sender/receiver # of owned NFT counts are changing, we don't repeat this in
                // the tokenTransferLists; these merge() calls remove the duplicate information
                if (tokenRelChanges.merge(receiverEntityIdPair, -1L, Long::sum) == 0) {
                    tokenRelChanges.remove(receiverEntityIdPair);
                }
                // We don't need to show the mint amounts in token transfer List
                if (tokenRelChanges.merge(senderEntityIdPair, 1L, Long::sum) == 0) {
                    tokenRelChanges.remove(senderEntityIdPair);
                }
            }
        }
    }

    protected List<TokenTransferList> asTokenTransferListFromNftChanges(final Map<TokenID, List<NftTransfer>> nftChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
