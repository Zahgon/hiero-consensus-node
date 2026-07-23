// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.tracers;

import com.hedera.hapi.streams.CallOperationType;
import com.hedera.hapi.streams.ContractActionType;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import java.util.List;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.operation.Operation;

public class NoTracer implements ActionSidecarContentTracer {

    public static final NoTracer NO_TRACER = new NoTracer();

    @Override
    public void traceOriginAction(MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sanitizeTracedActions(MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tracePrecompileResult(MessageFrame frame, ContractActionType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tracePostExecution(MessageFrame frame, Operation.OperationResult operationResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List contractActions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tracePerOpcode(MessageFrame frame, long gas, ExceptionalHaltReason halt, Operation op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceSuspended(MessageFrame parent, MessageFrame child, CallOperationType opCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void traceNotExecuting(MessageFrame child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
