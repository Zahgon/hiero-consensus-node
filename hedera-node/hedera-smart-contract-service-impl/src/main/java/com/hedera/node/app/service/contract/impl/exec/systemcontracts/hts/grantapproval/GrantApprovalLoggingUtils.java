// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.grantapproval;

import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.grantapproval.ClassicGrantApprovalCall.APPROVAL_EVENT;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asLongZeroAddress;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.priorityAddressOf;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.LogBuilder;
import com.hedera.node.app.service.token.ReadableAccountStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Util class used for logging on granting approvals
 */
public class GrantApprovalLoggingUtils {

    private GrantApprovalLoggingUtils() {
    }

    public static void logSuccessfulFTApprove(@NonNull final TokenID tokenId, @NonNull final AccountID sender, @NonNull final AccountID spender, final long amount, @NonNull final ReadableAccountStore accountStore, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logSuccessfulNFTApprove(@NonNull final TokenID tokenId, @NonNull final AccountID sender, @NonNull final AccountID spender, final long amount, @NonNull final ReadableAccountStore accountStore, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LogBuilder builderFor(@NonNull final TokenID tokenId, @NonNull final AccountID senderId, @NonNull final AccountID spenderId, @NonNull final ReadableAccountStore accountStore) {
        final var tokenAddress = asLongZeroAddress(tokenId.tokenNum());
        final var senderAddress = priorityAddressOf(requireNonNull(accountStore.getAccountById(senderId)));
        final var spenderAccount = accountStore.getAccountById(spenderId);
        final var spenderAddress = spenderAccount != null ? priorityAddressOf(spenderAccount) : Bytes.EMPTY;
        return LogBuilder.logBuilder().forLogger(tokenAddress).forEventSignature(APPROVAL_EVENT).forIndexedArgument(senderAddress).forIndexedArgument(spenderAddress);
    }
}
