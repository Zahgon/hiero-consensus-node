// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec;

import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.stream.trace.EvmTransactionLog;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.ContractNonceInfo;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.streams.ContractAction;
import com.hedera.node.app.service.contract.impl.hevm.HederaEvmTransactionResult;
import com.hedera.node.app.service.contract.impl.records.ContractCallStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractCreateStreamBuilder;
import com.hedera.node.app.service.contract.impl.state.TxStorageUsage;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;

/**
 * Summarizes the outcome of an EVM message call.
 *
 * @param result the result of the call
 * @param status the resolved status of the call
 * @param recipientId if known, the Hedera id of the contract that was called
 * @param actions any contract actions that should be externalized in a sidecar
 * @param logs if not null, any EVM transaction logs that should be externalized in trace data
 * @param changedNonceInfos if not null, any contract IDs that had their nonce changed during the call
 * @param createdContractIds
 * @param txResult the concise EVM transaction result
 * @param newSenderNonce if not null, the new sender nonce after the call
 * @param createdEvmAddress if not null, the EVM address of the contract that was created
 * @param txStorageUsage if not null, the storage usage for the transaction
 */
public record CallOutcome(@NonNull @Deprecated ContractFunctionResult result, @NonNull ResponseCodeEnum status, @Nullable ContractID recipientId, @Nullable List<ContractAction> actions, @Nullable List<EvmTransactionLog> logs, @Nullable List<ContractNonceInfo> changedNonceInfos, @Nullable List<ContractID> createdContractIds, @NonNull EvmTransactionResult txResult, @Nullable Long newSenderNonce, @Nullable Bytes createdEvmAddress, @Nullable TxStorageUsage txStorageUsage) {

    public boolean hasNewSenderNonce() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long newSenderNonceOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasTxStorageUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TxStorageUsage txStorageUsageOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasLogs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasChangedNonces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCreatedContractIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EvmTransactionLog> logsOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<ContractNonceInfo> changedNonceInfosOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<ContractID> createdContractIdsOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CallOutcome fromResultsWithMaybeSidecars(@Deprecated @NonNull final ContractFunctionResult result, @NonNull final EvmTransactionResult txResult, @Nullable final List<ContractNonceInfo> changedNonceInfos, @Nullable final List<ContractID> createdContractIds, @Nullable final Bytes evmAddress, @NonNull final HederaEvmTransactionResult hevmResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CallOutcome fromResultsWithoutSidecars(@NonNull final ContractFunctionResult result, @NonNull final EvmTransactionResult txResult, @Nullable final List<ContractNonceInfo> updatedNonceInfos, @Nullable final List<ContractID> createdContractIds, @Nullable Bytes evmAddress, @NonNull final HederaEvmTransactionResult hevmResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param result the result of the call
     * @param status the resolved status of the call
     * @param recipientId if known, the Hedera id of the contract that was called
     * @param actions any contract actions that should be externalized in a sidecar
     * @param logs any EVM transaction logs that should be externalized in trace data
     * @param changedNonceInfos the contract IDs that had their nonce changed during the call
     * @param createdContractIds if not null, the contract IDs that were created during the call
     * @param txResult the concise EVM transaction result
     * @param newSenderNonce if applicable, the new sender nonce after the call
     * @param createdEvmAddress if applicable, the EVM address of the contract that was created
     * @param txStorageUsage if applicable, the storage usage for the transaction
     */
    public CallOutcome {
        requireNonNull(result);
        requireNonNull(txResult);
        requireNonNull(status);
    }

    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCallDetailsTo(@NonNull final ContractCallStreamBuilder streamBuilder, @NonNull final HandleContext context, @NonNull final EntityIdFactory idFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCalledContractIfNotAborted(@NonNull final ContractCallStreamBuilder streamBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCreateDetailsTo(@NonNull final ContractCreateStreamBuilder streamBuilder, @NonNull final HandleContext context, @NonNull final EntityIdFactory idFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public ContractID recipientIdIfCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean representsTopLevelCreation() {
        return isSuccess() && createdEvmAddress != null;
    }

    private boolean callWasAborted() {
        return txResult.gasUsed() == 0L;
    }
}
