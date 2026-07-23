// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.hevm;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToTuweniBytes;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.HookId;
import com.hedera.hapi.node.contract.ContractCreateTransactionBody;
import com.hedera.hapi.node.hooks.HookDispatchTransactionBody;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;

public record HederaEvmTransaction(@NonNull AccountID senderId, @Nullable AccountID relayerId, @Nullable ContractID contractId, long nonce, @NonNull Bytes payload, @Nullable Bytes chainId, long value, long gasLimit, long offeredGasPrice, long maxGasAllowance, @Nullable ContractCreateTransactionBody hapiCreation, @Nullable HandleException exception, @Nullable HookDispatchTransactionBody hookDispatch) {

    public static final long NOT_APPLICABLE = -1L;

    public boolean hasExpectedNonce() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasOfferedGasPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMaxGasAllowance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean needsInitcodeExternalizedOnFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEthereumTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHookExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isContractCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean permitsMissingContract() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ContractID contractIdOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public org.apache.tuweni.bytes.Bytes evmPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Wei weiValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long gasAvailable(final long intrinsicGas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long upfrontCostGiven(final long gasPrice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long unusedGas(final long gasUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long gasCostGiven(final long gasPrice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long offeredGasCost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean requiresFullRelayerAllowance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HederaEvmTransaction withException(@NonNull final HandleException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public HookId maybeHookId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Address hookOwnerAddress(@NonNull final HederaWorldUpdater worldUpdater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
