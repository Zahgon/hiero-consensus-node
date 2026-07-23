// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.tracers;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.streams.CallOperationType;
import com.hedera.hapi.streams.ContractAction;
import com.hedera.hapi.streams.ContractActionType;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Transaction;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.log.Log;
import org.hyperledger.besu.evm.operation.Operation;
import org.hyperledger.besu.evm.tracing.OperationTracer;
import org.hyperledger.besu.evm.worldstate.WorldView;

/**
 * An {@link ActionSidecarContentTracer} that delegates just the relevant callbacks to a {@link EvmActionTracer},
 * and all {@link ActionSidecarContentTracer} callbacks to a list of "add on" tracers.
 */
public class AddOnEvmActionTracer implements ActionSidecarContentTracer {

    private final EvmActionTracer evmActionTracer;

    private final List<ActionSidecarContentTracer> addOnTracers;

    /**
     * @param evmActionTracer the evm action tracer
     * @param addOnTracers all action sidecar content tracer callbacks
     */
    public AddOnEvmActionTracer(@NonNull final EvmActionTracer evmActionTracer, @NonNull final List<ActionSidecarContentTracer> addOnTracers) {
        this.evmActionTracer = requireNonNull(evmActionTracer);
        this.addOnTracers = requireNonNull(addOnTracers);
    }

    // ---------------------------------------------------------------------------------------------
    // ActionSidecarContentTracer methods - delegate to evmActionTracer and forward to add-on tracers
    // ---------------------------------------------------------------------------------------------
    @Override
    public void traceOriginAction(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sanitizeTracedActions(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tracePrecompileResult(@NonNull final MessageFrame frame, @NonNull final ContractActionType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<ContractAction> contractActions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------------------------------
    // Two OperationTracer methods we delegate to both the evmActionTracer and our add-on tracers
    // ---------------------------------------------------------------------------------------------
    //  The BESU API design here requires an allocated OperationResult per-
    //  opcode-executed which is a hard performance fail.  Replace it with an
    //  "open" API where the parts (gas, halt reason) are passed in instead of
    //  making a wrapper object.  Keeping the old API for running BESU EVM
    //  tests.  Hedera and Bonneville EVMs should not call this.
    @Override
    public void tracePostExecution(@NonNull final MessageFrame frame, @NonNull final Operation.OperationResult operationResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceAccountCreationResult(@NonNull final MessageFrame frame, @NonNull final Optional<ExceptionalHaltReason> haltReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------------------------------
    // The remaining OperationTracer methods aren't used for contract actions, so we only delegate
    // them to our add-on tracers, not the evmActionTracer
    // ---------------------------------------------------------------------------------------------
    @Override
    public void tracePreExecution(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tracePrecompileCall(@NonNull final MessageFrame frame, final long gasRequirement, @Nullable final Bytes output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tracePrepareTransaction(@NonNull final WorldView worldView, @NonNull final Transaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceStartTransaction(@NonNull final WorldView worldView, @NonNull final Transaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceEndTransaction(@NonNull final WorldView worldView, @NonNull final Transaction tx, final boolean status, @Nullable final Bytes output, @NonNull final List<Log> logs, final long gasUsed, final Set<Address> selfDestructs, final long timeNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceContextEnter(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceContextReEnter(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceContextExit(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isExtendedTracing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Called as a hot call from the Bonneville EVM.
    // Frame is in State CODE_EXECUTING.
    @Override
    public void tracePerOpcode(MessageFrame frame, long gas, ExceptionalHaltReason halt, Operation op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Caller already checked that side-car data is enabled.
    @Override
    public void traceSuspended(MessageFrame parent, MessageFrame child, CallOperationType opCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Caller already checked that side-car data is enabled.
    @Override
    public void traceNotExecuting(MessageFrame child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
