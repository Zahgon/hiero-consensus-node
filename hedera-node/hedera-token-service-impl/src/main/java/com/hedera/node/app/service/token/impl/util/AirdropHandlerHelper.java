// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.util;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_PENDING_AIRDROP_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_RECEIVING_NODE_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.PENDING_AIRDROP_ID_REPEATED;
import static com.hedera.node.app.service.token.impl.handlers.BaseTokenHandler.UNLIMITED_AUTOMATIC_ASSOCIATIONS;
import static com.hedera.node.app.service.token.impl.util.TokenHandlerHelper.getIfUsableForAliasedId;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.PendingAirdropId;
import com.hedera.hapi.node.base.PendingAirdropValue;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.AccountPendingAirdrop;
import com.hedera.hapi.node.state.token.TokenRelation;
import com.hedera.hapi.node.transaction.PendingAirdropRecord;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableAirdropStore;
import com.hedera.node.app.service.token.ReadableTokenRelationStore;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class that provides static methods.
 */
public class AirdropHandlerHelper {

    private static final Long LAST_RESERVED_SYSTEM_ACCOUNT = 1000L;

    public static Set<PendingAirdropId> standardizeAirdropIds(@NonNull final ReadableAccountStore accountStore, @NonNull final ReadableAirdropStore airdropStore, @NonNull final List<PendingAirdropId> airdropIds, @NonNull final Set<IdType> knownExtantIdTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A type of airdrop-involved id to look up in the account store.
     */
    public enum IdType {

        SENDER, RECEIVER
    }

    public record FungibleAirdropLists(@NonNull List<AccountAmount> transferFungibleAmounts, @NonNull List<AccountAmount> pendingFungibleAmounts, int transfersNeedingAutoAssociation) {
    }

    public record NftAirdropLists(@NonNull List<NftTransfer> transferNftList, @NonNull List<NftTransfer> pendingNftList, int transfersNeedingAutoAssociation) {
    }

    private AirdropHandlerHelper() {
        throw new UnsupportedOperationException("Utility class only");
    }

    public static FungibleAirdropLists separateFungibleTransfers(@NonNull final HandleContext context, @NonNull final TokenID tokenId, @NonNull final List<AccountAmount> transfers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NftAirdropLists separateNftTransfers(HandleContext context, TokenID tokenId, List<NftTransfer> transfers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the airdrop to an account is pending airdrop. An airdrop will result into a pending airdrop, iuf
     * the receiver has not signed the transaction when receiverSigRequired is set to true, or if the
     * receiver is no yet associated to teh token but there are no open slots available. In other scenarios,
     * the airdrop is not pending and will be transferred.
     * @param context the context
     * @param receiver the receiver account
     * @param tokenRelation the token relation
     * @return boolean value indicating if the airdrop is pending
     */
    private static boolean isPendingAirdrop(@NonNull final HandleContext context, @NonNull final Account receiver, @Nullable final TokenRelation tokenRelation) {
        // Check if the receiver has signed the transaction. If not, it should result in a pending airdrop
        if (receiver.receiverSigRequired()) {
            var sigVerification = context.keyVerifier().verificationFor(requireNonNull(receiver.key()));
            if (sigVerification.failed()) {
                return true;
            }
        }
        return tokenRelation == null && isAutoAssociationLimitReached(receiver);
    }

    public static PendingAirdropId createFungibleTokenPendingAirdropId(TokenID tokenId, Account sender, Account receiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PendingAirdropId createFungibleTokenPendingAirdropId(TokenID tokenId, AccountID senderId, AccountID receiverId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PendingAirdropId createNftPendingAirdropId(TokenID tokenId, long serialNumber, Account sender, Account receiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountPendingAirdrop createFirstAccountPendingAirdrop(PendingAirdropValue pendingAirdropValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccountPendingAirdrop createAccountPendingAirdrop(@Nullable final PendingAirdropValue pendingAirdropValue, @Nullable final PendingAirdropId next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PendingAirdropRecord createPendingAirdropRecord(@NonNull final PendingAirdropId pendingAirdropId, @Nullable final PendingAirdropValue pendingAirdropValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSystemAccount(@NonNull Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isAutoAssociationLimitReached(@NonNull final Account receiver) {
        return receiver.maxAutoAssociations() <= receiver.usedAutoAssociations() && receiver.maxAutoAssociations() != UNLIMITED_AUTOMATIC_ASSOCIATIONS;
    }
}
