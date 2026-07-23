// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.transfer;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asLongZeroAddress;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.priorityAddressOf;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.NftTransfer;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.base.TokenTransferList;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.LogBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractCallStreamBuilder;
import com.hedera.node.app.service.token.ReadableAccountStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Helper for logging ERC transfer events for fungible and non-fungible transfers.
 */
public class TransferEventLoggingUtils {

    // Keccak-256 hash of the event signature "Transfer(address,address,uint256)".
    // This hash is used as the topic0 in Ethereum logs to identify Transfer events.
    private static final Bytes TRANSFER_EVENT = Bytes.fromHexString("ddf252ad1be2c89b69c2b068fc378daa952ba7f163c4a11628f55a4df523b3ef");

    private TransferEventLoggingUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static void emitErcLogEventsFor(@NonNull final ContractCallStreamBuilder recordBuilder, @NonNull final ReadableAccountStore accountStore, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Holder for AccountAmount values. Sorted as a Comparable implementation to try to produce fewer transfer events.
     */
    private static class AccountChange implements Comparable<AccountChange> {

        private static final Comparator<AccountChange> COMPARATOR = Comparator.<AccountChange>comparingLong(e -> e.amount).// amount DESC
        reversed().thenComparing(// shard ASC
        e -> e.accountId.shardNum()).thenComparing(// realm ASC
        e -> e.accountId.realmNum()).thenComparing(// accountNum ASC
        e -> e.accountId.hasAccountNum() ? e.accountId.accountNum() : 0L);

        public final AccountID accountId;

        // using not final var because it will be changed during the conversion algorithm
        public long amount;

        public AccountChange(final AccountID accountId, long amount) {
            this.accountId = accountId;
            this.amount = amount;
        }

        @Override
        public int compareTo(@NonNull final TransferEventLoggingUtils.AccountChange other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static void logSuccessfulFungibleTransfer(@NonNull final TokenID tokenId, @NonNull final List<AccountAmount> adjusts, @NonNull final ReadableAccountStore accountStore, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logSuccessfulNftTransfer(@NonNull final TokenID tokenId, @NonNull final NftTransfer nftTransfer, @NonNull final ReadableAccountStore accountStore, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LogBuilder builderFor(@NonNull final TokenID tokenId, @NonNull final AccountID senderId, @NonNull final AccountID receiverId, @NonNull final ReadableAccountStore accountStore) {
        final var tokenAddress = asLongZeroAddress(tokenId.tokenNum());
        final var senderAddress = priorityAddressOf(requireNonNull(accountStore.getAliasedAccountById(senderId)));
        final var receiverAddress = priorityAddressOf(requireNonNull(accountStore.getAliasedAccountById(receiverId)));
        return LogBuilder.logBuilder().forLogger(tokenAddress).forEventSignature(TRANSFER_EVENT).forIndexedArgument(senderAddress).forIndexedArgument(receiverAddress);
    }
}
