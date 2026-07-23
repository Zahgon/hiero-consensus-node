// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.systemcontracts.common;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.contract.InternalCallContext;
import com.hedera.hapi.node.scheduled.SchedulableTransactionBody;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.FullResult;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.records.ContractCallStreamBuilder;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.precompile.PrecompiledContract.PrecompileContractResult;

/**
 * Encapsulates a call to the HTS system contract.
 */
public interface Call {

    /**
     * Encapsulates the result of a call to the HAS/HSS/HTS system contract. There are two elements,
     * <ol>
     *     <li>The "full result" of the call, including both its EVM-standard {@link PrecompileContractResult}
     *     and gas requirement (which is often difficult to compute without executing the call); as well as
     *     any {@link ContractCallStreamBuilder} created
     *     as a side effect of executing the system contract.</li>
     *     <li>Any additional cost <i>beyond</i> the gas requirement.</li>
     * </ol>
     *
     * @param fullResult the full result of the call
     * @param nonGasCost any additional cost beyond the gas requirement
     * @param responseCode the response code after the execution
     */
    record PricedResult(FullResult fullResult, long nonGasCost, ResponseCodeEnum responseCode, boolean isViewCall) {

        public static PricedResult gasOnly(FullResult result, ResponseCodeEnum responseCode, boolean isViewCall) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static PricedResult gasPlus(FullResult result, ResponseCodeEnum responseCode, boolean isViewCall, long nonGasCost) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ContractFunctionResult asResultOfInsufficientGasRemaining(@NonNull final AccountID senderId, @NonNull final ContractID contractId, @NonNull final Bytes functionParameters, final long remainingGas) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public EvmTransactionResult txAsResultOfInsufficientGasRemaining(@NonNull final AccountID senderId, @NonNull final ContractID contractId, @NonNull final Bytes functionParameters, final long remainingGas) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ContractFunctionResult asResultOfCall(@NonNull final AccountID senderId, @NonNull final ContractID contractId, @NonNull final Bytes functionParameters, final long remainingGas) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public EvmTransactionResult txAsResultOfCall(@NonNull final AccountID senderId, @NonNull final ContractID contractId, @NonNull final Bytes functionParameters, final long remainingGas) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @NonNull
    default PricedResult execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default PricedResult execute(MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean allowsStaticFrame() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default SchedulableTransactionBody asSchedulableDispatchIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setSystemContractMethod(@NonNull final SystemContractMethod systemContractMethod);

    SystemContractMethod getSystemContractMethod();
}
