// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.transfer;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_NFT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SENDER_DOES_NOT_OWN_NFT_SERIAL_NO;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SPENDER_DOES_NOT_HAVE_ALLOWANCE;
import static com.hedera.node.app.service.token.impl.util.TokenHandlerHelper.getIfUsable;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.AccountApprovalForAllAllowance;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.WritableNftStore;
import com.hedera.node.app.service.token.impl.WritableTokenRelationStore;
import com.hedera.node.app.service.token.impl.WritableTokenStore;
import com.hedera.node.app.service.token.impl.handlers.BaseTokenHandler;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;

/**
 * Handles the ownership change of NFTs in a token transfer.
 */
public class NFTOwnersChangeStep extends BaseTokenHandler implements TransferStep {

    private final List<TokenTransferList> tokenTransferLists;

    private final AccountID topLevelPayer;

    /**
     * Constructs the {@link NFTOwnersChangeStep} with the given {@link CryptoTransferTransactionBody} and payer
     * {@link AccountID}.
     * @param tokenTransferLists the {@link List} of {@link TokenTransferList}
     * @param topLevelPayer the payer {@link AccountID}
     */
    public NFTOwnersChangeStep(final List<TokenTransferList> tokenTransferLists, final AccountID topLevelPayer) {
        this.tokenTransferLists = tokenTransferLists;
        this.topLevelPayer = topLevelPayer;
    }

    @Override
    public void doIn(final TransferContext transferContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void validateSpenderHasAllowance(final Account owner, final AccountID spender, final TokenID tokenId, final Nft nft) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update the ownership of the nft. It updates the owner of NFT to {@link AccountID#DEFAULT}
     * if it is being transferred back to treasury account. It also updates the number of NFTs
     * owned and number of positive balances by the sender and receiver accounts.
     * Also updates the token relations balance for both sender and receiver accounts.
     * It also wipes the spender on the nft if the nft is being transferred, since
     * owner no more owns the NFT.
     *
     * @param nft - NFT to be transferred
     * @param treasuryId - Treasury account of the token
     * @param senderAccount - Sender account
     * @param receiverAccount - Receiver account
     * @param senderRel - Token relation of sender account
     * @param receiverRel - Token relation of receiver account
     * @param accountStore - Account store
     * @param tokenRelStore - Token relation store
     * @param nftStore - NFT store
     */
    private void updateOwnership(@NonNull final Nft nft, @NonNull final AccountID treasuryId, @NonNull final Account senderAccount, @NonNull final Account receiverAccount, final TokenRelation senderRel, final TokenRelation receiverRel, final WritableAccountStore accountStore, final WritableTokenRelationStore tokenRelStore, final WritableNftStore nftStore) {
        final var nftCopy = nft.copyBuilder();
        final var fromNftsOwned = senderAccount.numberOwnedNfts();
        final var toNftsOwned = receiverAccount.numberOwnedNfts();
        final var fromTokenRelBalance = senderRel.balance();
        final var toTokenRelBalance = receiverRel.balance();
        final var fromNumPositiveBalances = senderAccount.numberPositiveBalances();
        final var toNumPositiveBalances = receiverAccount.numberPositiveBalances();
        final var isTreasuryReturn = treasuryId.equals(receiverAccount.accountId());
        final var isSenderTreasury = treasuryId.equals(senderAccount.accountId());
        // If the token is being returned back to treasury null out the owner
        if (isTreasuryReturn) {
            nftCopy.ownerId((AccountID) null);
        } else {
            nftCopy.ownerId(receiverAccount.accountId());
        }
        // wipe the spender on this NFT
        nftCopy.spenderId((AccountID) null);
        nftStore.put(nftCopy.build());
        // adjust number of positive balances
        final var updatedFromPositiveBalances = fromTokenRelBalance - 1 == 0 ? fromNumPositiveBalances - 1 : fromNumPositiveBalances;
        final var updatedToPositiveBalances = toTokenRelBalance == 0 ? toNumPositiveBalances + 1 : toNumPositiveBalances;
        // update links
        updateLinks(senderAccount, receiverAccount, nft.nftIdOrThrow(), isSenderTreasury, isTreasuryReturn, nftStore, accountStore);
        // Make copies of the objects to be updated
        final var senderAccountCopy = requireNonNull(accountStore.get(senderAccount.accountIdOrThrow())).copyBuilder();
        final var receiverAccountCopy = requireNonNull(accountStore.get(receiverAccount.accountIdOrThrow())).copyBuilder();
        final var senderRelCopy = senderRel.copyBuilder();
        final var receiverRelCopy = receiverRel.copyBuilder();
        accountStore.put(senderAccountCopy.numberOwnedNfts(fromNftsOwned - 1).numberPositiveBalances(updatedFromPositiveBalances).build());
        accountStore.put(receiverAccountCopy.numberOwnedNfts(toNftsOwned + 1).numberPositiveBalances(updatedToPositiveBalances).build());
        tokenRelStore.put(senderRelCopy.balance(fromTokenRelBalance - 1).build());
        tokenRelStore.put(receiverRelCopy.balance(toTokenRelBalance + 1).build());
    }

    public void updateLinks(@NonNull final Account from, @NonNull final Account to, @NonNull final NftID nftId, final boolean isSenderTreasury, final boolean isReceiverTreasury, final WritableNftStore nftStore, final WritableAccountStore accountStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Insert the NFT to the head of the list of NFTs owned by the account.
     * @param nftId - NFT id
     * @param nftStore - NFT store
     * @param to - Account
     * @param accountStore - Account store
     */
    private void insertToList(@NonNull final NftID nftId, @NonNull final WritableNftStore nftStore, @NonNull final Account to, @NonNull final WritableAccountStore accountStore) {
        final var nft = requireNonNull(nftStore.get(nftId));
        final var nftCopy = nft.copyBuilder();
        if (to.hasHeadNftId()) {
            final var headNft = requireNonNull(nftStore.get(to.headNftIdOrThrow()));
            final var headCopy = headNft.copyBuilder();
            headCopy.ownerPreviousNftId(nftId);
            nftStore.put(headCopy.build());
            nftCopy.ownerNextNftId(to.headNftId());
        } else {
            nftCopy.ownerNextNftId((NftID) null);
        }
        nftCopy.ownerPreviousNftId((NftID) null);
        final var toAccountCopy = to.copyBuilder();
        toAccountCopy.headNftId(nftId);
        nftStore.put(nftCopy.build());
        accountStore.put(toAccountCopy.build());
    }

    public static void removeFromList(@NonNull final NftID nftId, @NonNull final WritableNftStore nftStore, @NonNull final Account from, @NonNull final WritableAccountStore accountStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
