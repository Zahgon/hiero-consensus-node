// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.tracers;

import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.hasActionSidecarsEnabled;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.hasActionValidationEnabled;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.hasValidatedActionSidecarsEnabled;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.evm.frame.MessageFrame.State.CODE_EXECUTING;
import static org.hyperledger.besu.evm.frame.MessageFrame.State.CODE_SUSPENDED;
import com.hedera.hapi.streams.CallOperationType;
import com.hedera.hapi.streams.ContractAction;
import com.hedera.hapi.streams.ContractActionType;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.utils.ActionStack;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Optional;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.operation.Operation;

/**
 * Tracer implementation that chooses an appropriate {@link ActionStack} method to call based on the
 * {@link MessageFrame} state and system configuration.
 */
public class EvmActionTracer implements ActionSidecarContentTracer {

    private static final Logger log = LogManager.getLogger(EvmActionTracer.class);

    private final ActionStack actionStack;

    /**
     * @param actionStack the action stack of the contract
     */
    public EvmActionTracer(@NonNull final ActionStack actionStack) {
        this.actionStack = requireNonNull(actionStack);
    }

    @Override
    public void traceOriginAction(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sanitizeTracedActions(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
    public void tracePrecompileResult(@NonNull final MessageFrame frame, @NonNull final ContractActionType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<ContractAction> contractActions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceAccountCreationResult(@NonNull final MessageFrame frame, @NonNull final Optional<ExceptionalHaltReason> haltReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ActionStack.Validation stackValidationChoice(@NonNull final MessageFrame frame) {
        requireNonNull(frame);
        return hasActionValidationEnabled(frame) ? ActionStack.Validation.ON : ActionStack.Validation.OFF;
    }

    // Called as a hot call from the Bonneville EVM.
    // Frame is in State CODE_EXECUTING.
    @Override
    public void tracePerOpcode(MessageFrame frame, long gas, ExceptionalHaltReason halt, Operation op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Called as a hot call from the Bonneville EVM.
    // Caller already checked that side-car data is enabled, and that the
    // parent is in State CODE_SUSPENDED.
    @Override
    public void traceSuspended(MessageFrame parent, MessageFrame child, CallOperationType opCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Called as a hot call from the Bonneville EVM.
    // Caller already checked that side-car data is enabled, and that the
    // child is NOT in State CODE_EXECUTING.
    @Override
    public void traceNotExecuting(MessageFrame child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
