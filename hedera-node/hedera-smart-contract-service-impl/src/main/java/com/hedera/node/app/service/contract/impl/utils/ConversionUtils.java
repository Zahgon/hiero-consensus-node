// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.utils;

import static com.esaulpaugh.headlong.abi.Address.toChecksumAddress;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.hapi.utils.contracts.HookUtils.leftPad32;
import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.MISSING_ENTITY_NUMBER;
import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.NON_CANONICAL_REFERENCE_NUMBER;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.proxyUpdaterFor;
import static com.hedera.node.app.service.contract.impl.utils.ConstantUtils.ZERO_CONTRACT_ID;
import static com.hedera.node.app.service.contract.impl.utils.SynthTxnUtils.hasNonDegenerateAutoRenewAccountId;
import static com.hedera.node.app.service.token.AliasUtils.extractEvmAddress;
import static java.math.BigInteger.ZERO;
import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Tuple;
import com.hedera.hapi.block.stream.trace.ContractSlotUsage;
import com.hedera.hapi.block.stream.trace.EvmTransactionLog;
import com.hedera.hapi.block.stream.trace.SlotRead;
import com.hedera.hapi.block.stream.trace.WrittenSlotKeys;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.contract.ContractCreateTransactionBody;
import com.hedera.hapi.node.contract.ContractLoginfo;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.hapi.streams.ContractStateChange;
import com.hedera.hapi.streams.ContractStateChanges;
import com.hedera.hapi.streams.StorageChange;
import com.hedera.node.app.service.contract.impl.exec.CallOutcome;
import com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.infra.StorageAccessTracker;
import com.hedera.node.app.service.contract.impl.records.ContractOperationStreamBuilder;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.state.RootProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.state.StorageAccesses;
import com.hedera.node.app.service.contract.impl.state.TxStorageUsage;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.HederaConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.bytes.Bytes32;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.log.Log;
import org.hyperledger.besu.evm.log.LogTopic;
import org.hyperledger.besu.evm.log.LogsBloomFilter;

/**
 * Some utility methods for converting between PBJ and Besu types and the various kinds of addresses and ids.
 */
public class ConversionUtils {

    /**
     * The standard length as long of an address in Ethereum.
     */
    public static final long EVM_ADDRESS_LENGTH_AS_LONG = 20L;

    /**
     * The standard length of an address in Ethereum.
     */
    public static final int EVM_ADDRESS_LENGTH_AS_INT = 20;

    /**
     * The count of zero bytes in a long-zero address format.
     */
    public static final int NUM_LONG_ZEROS = 12;

    /**
     * Fee schedule units per tinycent.
     */
    public static final long FEE_SCHEDULE_UNITS_PER_TINYCENT = 1000;

    private static final BigInteger MIN_LONG_VALUE = BigInteger.valueOf(Long.MIN_VALUE);

    private static final BigInteger MAX_LONG_VALUE = BigInteger.valueOf(Long.MAX_VALUE);

    private ConversionUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static TokenID[] asTokenIds(@NonNull final EntityIdFactory entityIdFactory, @NonNull final com.esaulpaugh.headlong.abi.Address... tokenAddresses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractID asNumericContractId(@NonNull final EntityIdFactory entityIdFactory, @NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TokenID asTokenId(@NonNull final EntityIdFactory entityIdFactory, @NonNull final com.esaulpaugh.headlong.abi.Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long asExactLongValueOrZero(@NonNull final BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long asLongLimitedToZeroOrMax(@NonNull final BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address headlongAddressOf(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address headlongAddressOf(@NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address headlongAddressOf(@NonNull final ScheduleID scheduleID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address headlongAddressOf(@NonNull final com.hederahashgraph.api.proto.java.ScheduleID scheduleID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address headlongAddressOf(@NonNull final TokenID tokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Address priorityAddressOf(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractID asPriorityId(@NonNull final ContractID contractID, @NonNull final ReadableAccountStore accountStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address headlongAddressOf(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.esaulpaugh.headlong.abi.Address asHeadlongAddress(@NonNull final byte[] explicit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ContractLoginfo> pbjLogsFrom(@NonNull final EntityIdFactory entityIdFactory, @NonNull final List<Log> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static org.hyperledger.besu.datatypes.Hash ethHashFrom(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes sha384Hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static ContractStateChanges asPbjStateChanges(@Nullable final List<StorageAccesses> storageAccesses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static List<ContractSlotUsage> asPbjSlotUsages(@Nullable final List<StorageAccesses> storageAccesses, final boolean traceExplicitWrites) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractLoginfo pbjLogFrom(@NonNull final EntityIdFactory entityIdFactory, @NonNull final Log log) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<EvmTransactionLog> asHederaLogs(@NonNull final List<Log> logs, @NonNull final EntityIdFactory entityIdFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EvmTransactionLog asHederaLog(@NonNull final EntityIdFactory entityIdFactory, @NonNull final Log log) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long hederaIdNumOfContractIn(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long hederaIdNumOfOriginatorIn(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a {@link MessageFrame}, returns the id number of the given address's Hedera id.
     *
     * @param frame the {@link MessageFrame}
     * @param address the address to get the id number of
     * @return the id number of the given address's Hedera id
     */
    private static long hederaIdNumberIn(@NonNull final MessageFrame frame, @NonNull final Address address) {
        return isLongZero(address) ? numberOfLongZero(address) : proxyUpdaterFor(frame).getHederaContractId(address).contractNumOrThrow();
    }

    public static Address longZeroAddressOfRecipient(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long accountNumberForEvmReference(@NonNull final com.esaulpaugh.headlong.abi.Address address, @NonNull final HederaNativeOperations nativeOperations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long maybeMissingNumberOf(@NonNull final Address address, @NonNull final HederaNativeOperations nativeOperations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("java:S2201")
    public static long numberOfLongZero(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isLongZero(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isLongZero(@NonNull final com.esaulpaugh.headlong.abi.Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isLongZeroAddress(final byte[] explicit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hedera.pbj.runtime.io.buffer.Bytes aliasFrom(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Address asLongZeroAddress(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Address asLongZeroAddress(@NonNull final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static com.hedera.pbj.runtime.io.buffer.Bytes tuweniToPbjBytes(@NonNull final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractID asEvmContractId(@NonNull final EntityIdFactory entityIdFactory, @NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractID asNumberedContractId(@NonNull final EntityIdFactory entityIdFactory, @NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ContractID asContractId(@NonNull final EntityIdFactory entityIdFactory, @NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ScheduleID addressToScheduleID(@NonNull final EntityIdFactory entityIdFactory, @NonNull final com.esaulpaugh.headlong.abi.Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void throwIfUnsuccessfulCall(@NonNull final CallOutcome outcome, @NonNull final EthereumTransactionRollbackHandler rollbackHandler, @NonNull final ContractOperationStreamBuilder streamBuilder, @NonNull final HandleContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean hasExceededTraceDataSizeLimit(@NonNull final ContractOperationStreamBuilder streamBuilder, @NonNull final HandleContext context) {
        if (streamBuilder.hasTraceDataSizeLimitExceeded()) {
            return true;
        }
        final var totalContractBytecodeSize = totalEstimatedContractBytecodeSize(streamBuilder, context);
        return totalContractBytecodeSize > 0 && !streamBuilder.ensureTraceDataSizeLimitWithAdditionalBytes(totalContractBytecodeSize);
    }

    private static long totalEstimatedContractBytecodeSize(@NonNull final ContractOperationStreamBuilder baseBuilder, @NonNull final HandleContext context) {
        final long[] total = { baseBuilder.estimatedContractBytecodeSize() };
        context.savepointStack().forEachNonBaseBuilder(StreamBuilder.class, builder -> {
            if (builder instanceof ContractOperationStreamBuilder contractBuilder) {
                total[0] = saturatedAdd(total[0], contractBuilder.estimatedContractBytecodeSize());
            }
        });
        return total[0];
    }

    private static long saturatedAdd(final long current, final long additional) {
        if (current == Long.MAX_VALUE || additional == Long.MAX_VALUE || additional < 0) {
            return Long.MAX_VALUE;
        }
        final var total = current + additional;
        return total < 0 ? Long.MAX_VALUE : total;
    }

    @NonNull
    public static Bytes pbjToTuweniBytes(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEvmAddress(@Nullable final com.hedera.pbj.runtime.io.buffer.Bytes alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Address pbjToBesuAddress(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Hash pbjToBesuHash(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static UInt256 pbjToTuweniUInt256(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static com.hedera.pbj.runtime.io.buffer.Bytes bloomForAll(@NonNull final List<Log> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static byte[] clampedBytes(@NonNull final com.hedera.pbj.runtime.io.buffer.Bytes bytes, final int minLength, final int maxLength) {
        final var length = Math.toIntExact(requireNonNull(bytes).length());
        if (length < minLength) {
            throw new IllegalArgumentException("Expected at least " + minLength + " bytes, got " + bytes);
        }
        if (length > maxLength) {
            throw new IllegalArgumentException("Expected at most " + maxLength + " bytes, got " + bytes);
        }
        final byte[] data = new byte[length];
        bytes.getBytes(0, data);
        return data;
    }

    public static byte[] asEvmAddress(final long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] copyToLeftPaddedByteArray(long value, final byte[] dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] explicitFromHeadlong(@NonNull final com.esaulpaugh.headlong.abi.Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long numberOfLongZero(@NonNull final byte[] explicit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // too many arguments
    @SuppressWarnings("java:S107")
    private static long longFrom(final byte b1, final byte b2, final byte b3, final byte b4, final byte b5, final byte b6, final byte b7, final byte b8) {
        return (b1 & 0xFFL) << 56 | (b2 & 0xFFL) << 48 | (b3 & 0xFFL) << 40 | (b4 & 0xFFL) << 32 | (b5 & 0xFFL) << 24 | (b6 & 0xFFL) << 16 | (b7 & 0xFFL) << 8 | (b8 & 0xFFL);
    }

    public static com.hedera.pbj.runtime.io.buffer.Bytes bloomFor(@NonNull final Log log) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Address longZeroAddressIn(@NonNull final MessageFrame frame, @NonNull final Address address) {
        return isLongZero(address) ? address : asLongZeroAddress(proxyUpdaterFor(frame).getHederaContractId(address).contractNumOrThrow());
    }

    private static long maybeMissingNumberOf(@NonNull final byte[] explicit, @NonNull final HederaNativeOperations nativeOperations) {
        if (isLongZeroAddress(explicit)) {
            return longFrom(explicit[12], explicit[13], explicit[14], explicit[15], explicit[16], explicit[17], explicit[18], explicit[19]);
        } else {
            final var evmAddress = extractEvmAddress(com.hedera.pbj.runtime.io.buffer.Bytes.wrap(explicit));
            final var config = nativeOperations.configuration().getConfigData(HederaConfig.class);
            return evmAddress == null ? HederaNativeOperations.MISSING_ENTITY_NUMBER : nativeOperations.resolveAlias(config.shard(), config.realm(), evmAddress);
        }
    }

    public static byte[] explicitAddressOf(@NonNull final Account account) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Address fromHeadlongAddress(@NonNull final com.esaulpaugh.headlong.abi.Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long fromTinycentsToTinybars(final ExchangeRate exchangeRate, final long tinycents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long fromTinybarsToTinycents(final ExchangeRate exchangeRate, final long tinyBars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BigInteger fromAToB(@NonNull final BigInteger aAmount, final int bEquiv, final int aEquiv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Address contractIDToBesuAddress(@NonNull final EntityIdFactory entityIdFactory, @NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Long contractIDToNum(final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractCreateTransactionBody sponsorCustomizedCreation(@NonNull final ContractCreateTransactionBody op, @NonNull final Account sponsor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractCreateTransactionBody selfManagedCustomizedCreation(@NonNull final ContractCreateTransactionBody op, @NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Tuple keyTupleFor(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] removeIfAnyLeading0x(com.hedera.pbj.runtime.io.buffer.Bytes contents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Log asBesuLog(@NonNull final EvmTransactionLog log, @NonNull final List<com.hedera.pbj.runtime.io.buffer.Bytes> paddedTopics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static TxStorageUsage txStorageUsageFrom(@Nullable final ProxyWorldUpdater updater, @Nullable final StorageAccessTracker accessTracker, final boolean checkForWrites) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
