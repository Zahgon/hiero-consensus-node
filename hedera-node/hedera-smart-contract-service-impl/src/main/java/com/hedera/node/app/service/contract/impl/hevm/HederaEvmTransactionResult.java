// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.hevm;

import static com.hedera.hapi.node.base.ResponseCodeEnum.CONTRACT_EXECUTION_EXCEPTION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.CONTRACT_REVERT_EXECUTED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_PAYER_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_TX_FEE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_CONTRACT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_CHILD_RECORDS_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_CONTRACT_STORAGE_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_STORAGE_IN_PRICE_REGIME_HAS_BEEN_USED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.errorMessageFor;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.accessTrackerFor;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.hasActionSidecarsEnabled;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asHederaLogs;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.bloomForAll;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjLogsFrom;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.txStorageUsageFrom;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.trace.EvmTransactionLog;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.HookId;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.contract.InternalCallContext;
import com.hedera.hapi.streams.ContractAction;
import com.hedera.hapi.streams.ContractActionType;
import com.hedera.node.app.hapi.utils.ethereum.EthTxData;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.state.RootProxyWorldUpdater;
import com.hedera.node.app.service.contract.impl.state.TxStorageUsage;
import com.hedera.node.app.service.contract.impl.utils.ConversionUtils;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.log.Log;

public record HederaEvmTransactionResult(long gasUsed, long gasPrice, @NonNull AccountID senderId, @Nullable ContractID recipientId, @Nullable ContractID recipientEvmAddress, @NonNull Bytes output, @Nullable ExceptionalHaltReason haltReason, @Nullable Bytes revertReason, @NonNull @Deprecated List<Log> logs, @Nullable List<EvmTransactionLog> evmLogs, @Nullable ResponseCodeEnum finalStatus, @Nullable List<ContractAction> actions, @Nullable Long signerNonce, @Nullable TxStorageUsage txStorageUsage) {

    public HederaEvmTransactionResult {
        requireNonNull(senderId);
        requireNonNull(output);
        requireNonNull(logs);
    }

    private static final Bytes MAX_STORAGE_EXCEEDED_REASON = Bytes.wrap(MAX_CONTRACT_STORAGE_EXCEEDED.name());

    private static final Bytes MAX_TOTAL_STORAGE_EXCEEDED_REASON = Bytes.wrap(MAX_STORAGE_IN_PRICE_REGIME_HAS_BEEN_USED.name());

    private static final Bytes INSUFFICIENT_GAS_REASON = Bytes.wrap(INSUFFICIENT_GAS.name());

    private static final Bytes INVALID_CONTRACT_REASON = Bytes.wrap(INVALID_CONTRACT_ID.name());

    private static final Bytes MAX_CHILD_RECORDS_EXCEEDED_REASON = Bytes.wrap(MAX_CHILD_RECORDS_EXCEEDED.name());

    private static final Bytes INSUFFICIENT_TX_FEE_REASON = Bytes.wrap(INSUFFICIENT_TX_FEE.name());

    private static final Bytes INSUFFICIENT_PAYER_BALANCE_REASON = Bytes.wrap(INSUFFICIENT_PAYER_BALANCE.name());

    private static final Bytes CONTRACT_EXECUTION_EXCEPTION_REASON = Bytes.wrap(CONTRACT_EXECUTION_EXCEPTION.name());

    public ContractFunctionResult asProtoResultOf(@Nullable final EthTxData ethTxData, @NonNull final RootProxyWorldUpdater updater, @Nullable final Bytes callData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EvmTransactionResult asEvmTxResultOf(@Nullable final EthTxData ethTxData, @NonNull final RootProxyWorldUpdater updater, @Nullable final Bytes callData, @Nullable final HookId hookId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContractFunctionResult asQueryResult(@NonNull final ProxyWorldUpdater updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EvmTransactionResult asEvmQueryResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResponseCodeEnum finalStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaEvmTransactionResult successFrom(final long gasUsed, @NonNull final AccountID senderId, @NonNull final ContractID recipientId, @NonNull final ContractID recipientEvmAddress, @NonNull final MessageFrame frame, @NonNull final ActionSidecarContentTracer tracer, @NonNull final EntityIdFactory entityIdFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaEvmTransactionResult failureFrom(final long gasUsed, @NonNull final AccountID senderId, @NonNull final MessageFrame frame, @Nullable final ContractID recipientId, @NonNull final ActionSidecarContentTracer tracer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaEvmTransactionResult resourceExhaustionFrom(@NonNull final AccountID senderId, final long gasUsed, final long gasPrice, @NonNull final ResponseCodeEnum reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HederaEvmTransactionResult fromAborted(@NonNull final AccountID senderId, @Nullable ContractID recipientId, @NonNull final ResponseCodeEnum reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Bytes evmAddressIfCreatedIn(@NonNull final RootProxyWorldUpdater updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ContractFunctionResult withMaybeEthFields(@NonNull final ContractFunctionResult.Builder builder, @Nullable final EthTxData ethTxData, @Nullable final Bytes callData) {
        if (ethTxData != null) {
            builder.gas(ethTxData.gasLimit()).amount(ethTxData.getAmount()).senderId(senderId).functionParameters(requireNonNull(callData));
        }
        return builder.build();
    }

    private EvmTransactionResult txWithMaybeEthFields(@NonNull final EvmTransactionResult.Builder builder, @Nullable final EthTxData ethTxData, @Nullable final Bytes callData, @Nullable final HookId hookId) {
        if (ethTxData != null) {
            builder.senderId(senderId).internalCallContext(new InternalCallContext(ethTxData.gasLimit(), ethTxData.getAmount(), requireNonNull(callData)));
            if (signerNonce != null) {
                builder.signerNonce(signerNonce);
            }
        }
        if (hookId != null) {
            builder.executedHookId(hookId);
        }
        if (hookId != null) {
            builder.executedHookId(hookId);
        }
        return builder.build();
    }

    private ContractFunctionResult.Builder asUncommittedFailureResult(@NonNull final String errorMessage) {
        requireNonNull(errorMessage);
        final var builder = ContractFunctionResult.newBuilder().gasUsed(gasUsed).errorMessage(errorMessage).signerNonce(signerNonce);
        // checking first action.callType is CREATE to indicate 'create contract' call
        // we are not setting recipientId as contractID for create contract call  because failed block/receipt should
        // not contain contractID
        if (actions == null || actions.isEmpty() || !ContractActionType.CREATE.equals(actions.getFirst().callType())) {
            builder.contractID(recipientId);
        }
        return builder;
    }

    private EvmTransactionResult.Builder asUncommittedFailureResultBuilder(@NonNull final String errorMessage) {
        requireNonNull(errorMessage);
        final var builder = EvmTransactionResult.newBuilder().gasUsed(gasUsed).errorMessage(errorMessage);
        // checking first action.callType is CREATE to indicate 'create contract' call
        // we are not setting recipientId as contractID for create contract call  because failed block/receipt should
        // not contain contractID
        if (actions == null || actions.isEmpty() || !ContractActionType.CREATE.equals(actions.getFirst().callType())) {
            builder.contractId(recipientId);
        }
        return builder;
    }

    private ContractFunctionResult.Builder asSuccessResultForCommitted(@NonNull final RootProxyWorldUpdater updater) {
        final var createdIds = updater.getCreatedContractIds();
        return ContractFunctionResult.newBuilder().gasUsed(gasUsed).bloom(bloomForAll(logs)).contractCallResult(output).contractID(recipientId).createdContractIDs(createdIds).logInfo(pbjLogsFrom(updater.entityIdFactory(), logs)).evmAddress(recipientEvmAddressIfCreatedIn(createdIds)).contractNonces(updater.getUpdatedContractNonces()).errorMessage("").signerNonce(signerNonce);
    }

    private EvmTransactionResult.Builder asSuccessResultForCommittedBuilder(@NonNull final RootProxyWorldUpdater updater) {
        return EvmTransactionResult.newBuilder().gasUsed(gasUsed).resultData(output).contractId(recipientId).contractNonces(updater.getUpdatedContractNonces()).errorMessage("");
    }

    private ContractFunctionResult asSuccessResultForQuery(@NonNull final ProxyWorldUpdater updater) {
        return ContractFunctionResult.newBuilder().gasUsed(gasUsed).bloom(bloomForAll(logs)).contractCallResult(output).contractID(recipientId).logInfo(pbjLogsFrom(updater.entityIdFactory(), logs)).errorMessage("").signerNonce(signerNonce).build();
    }

    private EvmTransactionResult txAsSuccessResultForQuery() {
        return EvmTransactionResult.newBuilder().gasUsed(gasUsed).resultData(output).contractId(recipientId).errorMessage("").build();
    }

    @Nullable
    private Bytes recipientEvmAddressIfCreatedIn(@NonNull final List<ContractID> contractIds) {
        return contractIds.contains(recipientId) ? requireNonNull(recipientEvmAddress).evmAddressOrThrow() : null;
    }

    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static List<ContractAction> maybeActionsFrom(@NonNull final MessageFrame frame, @NonNull final ActionSidecarContentTracer tracer) {
        return hasActionSidecarsEnabled(frame) ? tracer.contractActions() : null;
    }

    private static String errorMessageForRevert(@NonNull final Bytes reason) {
        requireNonNull(reason);
        return "0x" + reason.toHex();
    }

    public HederaEvmTransactionResult withSignerNonce(@Nullable final Long signerNonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HederaEvmTransactionResult withTxStorageUsage(@Nullable final TxStorageUsage txStorageUsage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
