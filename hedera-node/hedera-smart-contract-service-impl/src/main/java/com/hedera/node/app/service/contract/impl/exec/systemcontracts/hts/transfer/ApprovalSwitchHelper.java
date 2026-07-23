// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.transfer;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.hapi.node.base.TransferList;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.function.Predicate;

/**
 * Helper class for switching unauthorized debits to approvals in a synthetic
 * {@link com.hedera.hapi.node.token.CryptoTransferTransactionBody}.
 */
public class ApprovalSwitchHelper {

    /**
     * Singleton instance.
     */
    public static final ApprovalSwitchHelper APPROVAL_SWITCH_HELPER = new ApprovalSwitchHelper();

    private ApprovalSwitchHelper() {
        // Singleton
    }

    public CryptoTransferTransactionBody switchToApprovalsAsNeededIn(@NonNull final CryptoTransferTransactionBody original, @NonNull final Predicate<Key> signatureTest, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AccountID senderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AccountAmount[] revisedAdjusts(@NonNull final List<AccountAmount> original, @NonNull final Predicate<Key> signatureTest, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AccountID senderId) {
        final AccountAmount[] revision = new AccountAmount[original.size()];
        for (int i = 0, n = original.size(); i < n; i++) {
            revision[i] = revisedAdjust(original.get(i), signatureTest, nativeOperations, senderId);
        }
        return revision;
    }

    private AccountAmount revisedAdjust(@NonNull final AccountAmount original, @NonNull final Predicate<Key> signatureTest, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AccountID senderId) {
        if (original.amount() < 0) {
            final var debitedAccountId = original.accountIDOrThrow();
            if (senderId.equals(debitedAccountId)) {
                return original;
            }
            final var key = nativeOperations.getAccountKey(debitedAccountId);
            if (key != null && !signatureTest.test(key)) {
                return original.copyBuilder().isApproval(true).build();
            }
        }
        return original;
    }

    private NftTransfer[] revisedOwnershipChanges(@NonNull final List<NftTransfer> original, @NonNull final Predicate<Key> signatureTest, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AccountID senderId) {
        final NftTransfer[] revision = new NftTransfer[original.size()];
        for (int i = 0, n = original.size(); i < n; i++) {
            revision[i] = revisedNftTransfer(original.get(i), signatureTest, nativeOperations, senderId);
        }
        return revision;
    }

    private NftTransfer revisedNftTransfer(@NonNull final NftTransfer original, @NonNull final Predicate<Key> signatureTest, @NonNull final HederaNativeOperations nativeOperations, @NonNull final AccountID senderId) {
        final var transferAccountId = original.senderAccountIDOrThrow();
        if (senderId.equals(transferAccountId)) {
            return original;
        }
        final var key = nativeOperations.getAccountKey(transferAccountId);
        if (key != null && !signatureTest.test(key)) {
            return original.copyBuilder().isApproval(true).build();
        }
        return original;
    }
}
