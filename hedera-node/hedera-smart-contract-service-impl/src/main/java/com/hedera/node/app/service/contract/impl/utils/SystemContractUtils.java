// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.utils;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static java.util.Objects.requireNonNull;
import com.google.common.primitives.Longs;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.ScheduleID;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.contract.InternalCallContext;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * Utilities for system contracts.
 */
public final class SystemContractUtils {

    public static final String HTS_PRECOMPILED_CONTRACT_ADDRESS = "0x167";

    public static final ContractID HTS_PRECOMPILE_MIRROR_ID = contractIdFromEvmAddress(Address.fromHexString(HTS_PRECOMPILED_CONTRACT_ADDRESS).toArrayUnsafe());

    private SystemContractUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public enum ResultStatus {

        IS_SUCCESS, IS_ERROR
    }

    @NonNull
    public static ContractFunctionResult successResultOfZeroValueTraceable(final long gasUsed, final Bytes result, final long gas, @NonNull final Bytes inputData, @NonNull final AccountID senderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static EvmTransactionResult txSuccessResultOfZeroValueTraceable(final long gasUsed, final Bytes result, final long gas, @NonNull final Bytes inputData, @NonNull final AccountID senderId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractFunctionResult successResultOf(@NonNull final AccountID senderId, @NonNull final FullResult fullResult, @NonNull final MessageFrame frame, final boolean includeTraceabilityFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static EvmTransactionResult txSuccessResultOf(@NonNull final AccountID senderId, @NonNull final FullResult fullResult, @NonNull final MessageFrame frame, final boolean includeTraceabilityFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractFunctionResult contractFunctionResultFailedFor(@NonNull final AccountID senderId, @NonNull final FullResult fullResult, final String errorMsg, final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractFunctionResult contractFunctionResultFailedFor(@NonNull final AccountID senderId, @NonNull final Bytes result, final long gasRequirement, final String errorMsg, final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static EvmTransactionResult txResultFailedFor(@NonNull final AccountID senderId, @NonNull final Bytes result, final long gasRequirement, final String errorMsg, final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ContractID contractIdFromEvmAddress(final byte[] bytes) {
        return ContractID.newBuilder().contractNum(Longs.fromByteArray(Arrays.copyOfRange(bytes, 12, 20))).build();
    }

    public static com.hedera.pbj.runtime.io.buffer.Bytes messageFromScheduleId(final ScheduleID scheduleId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
