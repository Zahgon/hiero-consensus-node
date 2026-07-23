// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.processors;

import static com.hedera.hapi.streams.ContractActionType.PRECOMPILE;
import static com.hedera.hapi.streams.ContractActionType.SYSTEM;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.*;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.HtsSystemContract.HTS_HOOKS_CONTRACT_ADDRESS;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.hts.create.CreateCommons.createMethodsSet;
import static com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils.*;
import static com.hedera.node.app.service.contract.impl.hevm.HevmPropagatedCallFailure.MISSING_RECEIVER_SIGNATURE;
import static com.hedera.node.app.service.contract.impl.hevm.HevmPropagatedCallFailure.RESULT_CANNOT_BE_EXTERNALIZED;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.numberOfLongZero;
import static org.hyperledger.besu.evm.frame.ExceptionalHaltReason.INSUFFICIENT_GAS;
import static org.hyperledger.besu.evm.frame.MessageFrame.State.EXCEPTIONAL_HALT;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.streams.ContractActionType;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.contract.impl.exec.AddressChecks;
import com.hedera.node.app.service.contract.impl.exec.FeatureFlags;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.exec.systemcontracts.HederaSystemContract;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.hedera.node.app.service.contract.impl.hevm.HEVM;
import com.hedera.node.app.service.contract.impl.state.ProxyEvmContract;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.precompile.PrecompileContractRegistry;
import org.hyperledger.besu.evm.precompile.PrecompiledContract;
import org.hyperledger.besu.evm.precompile.PrecompiledContract.PrecompileContractResult;
import org.hyperledger.besu.evm.processor.MessageCallProcessor;
import org.hyperledger.besu.evm.tracing.OperationTracer;

/**
 * A {@link MessageCallProcessor} customized to,
 * <ol>
 *  <li>Call Hedera-specific precompiles.</li>
 *  <li>Impose Hedera restrictions in the system account range.</li>
 *  <li>Do lazy creation when appropriate.</li>
 * </ol>
 * Note these only require changing {@link MessageCallProcessor#start(MessageFrame, OperationTracer)},
 * and the core {@link MessageCallProcessor#process(MessageFrame, OperationTracer)} logic we inherit.
 */
public class CustomMessageCallProcessor extends PublicMessageCallProcessor {

    private final FeatureFlags featureFlags;

    private final AddressChecks addressChecks;

    private final PrecompileContractRegistry precompiles;

    private final Map<Address, HederaSystemContract> systemContracts;

    private final ContractMetrics contractMetrics;

    private enum ForLazyCreation {

        YES, NO
    }

    /**
     * Constructor.
     * @param evm the evm to use in this call
     * @param featureFlags current evm module feature flags
     * @param precompiles the present precompiles
     * @param addressChecks checks against addresses reserved for Hedera
     * @param systemContracts the Hedera system contracts
     */
    public CustomMessageCallProcessor(@NonNull final HEVM evm, @NonNull final FeatureFlags featureFlags, @NonNull final PrecompileContractRegistry precompiles, @NonNull final AddressChecks addressChecks, @NonNull final Map<Address, HederaSystemContract> systemContracts, @NonNull final ContractMetrics contractMetrics) {
        super(evm, precompiles);
        this.featureFlags = Objects.requireNonNull(featureFlags);
        this.precompiles = Objects.requireNonNull(precompiles);
        this.addressChecks = Objects.requireNonNull(addressChecks);
        this.systemContracts = Objects.requireNonNull(systemContracts);
        this.contractMetrics = Objects.requireNonNull(contractMetrics);
    }

    @Override
    public void start(@NonNull final MessageFrame frame, @NonNull final OperationTracer tracer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the message frame is not executing a hook dispatch and if the contract address is not
     * the allowance hook address
     *
     * @param codeAddress the address of the precompile to check
     * @param frame the current message frame
     * @return true if the frame is not executing a hook dispatch or the code address is not the allowance hook
     * address, false otherwise
     */
    private static boolean isNotAllowanceHook(@NonNull final MessageFrame frame, final Address codeAddress) {
        return !FrameUtils.isHookExecution(frame) || !HTS_HOOKS_CONTRACT_ADDRESS.equals(codeAddress);
    }

    /**
     * Checks if the given message frame is a token creation scenario.
     *
     * <p>This method inspects the first four bytes of the input data of the message frame
     * to determine if it matches any of the known selectors for creating fungible or non-fungible tokens.
     *
     * @param frame the message frame to check
     * @return true if the input data matches any of the known create selectors, false otherwise
     */
    private boolean isTokenCreation(MessageFrame frame) {
        if (frame.getInputData().isEmpty()) {
            return false;
        }
        var selector = frame.getInputData().slice(0, 4).toArray();
        return createMethodsSet.stream().anyMatch(s -> Arrays.equals(s.selector(), selector));
    }

    public boolean isImplicitCreationEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handleNonExtantSystemAccount(@NonNull final MessageFrame frame, @NonNull final OperationTracer tracer) {
        final PrecompileContractResult result = PrecompileContractResult.success(Bytes.EMPTY);
        frame.clearGasRemaining();
        finishPrecompileExecution(frame, result, PRECOMPILE, (ActionSidecarContentTracer) tracer);
    }

    private void doExecutePrecompile(@NonNull final PrecompiledContract precompile, @NonNull final MessageFrame frame, @NonNull final OperationTracer tracer) {
        final var gasRequirement = precompile.gasRequirement(frame.getInputData());
        final PrecompileContractResult result;
        // ops duration recording
        final var opsDurationCounter = FrameUtils.opsDurationCounter(frame);
        final var opsDurationSchedule = opsDurationCounter.schedule();
        final var opsDurationCost = gasRequirement * opsDurationSchedule.precompileGasBasedDurationMultiplier() / opsDurationSchedule.multipliersDenominator();
        opsDurationCounter.recordOpsDurationUnitsConsumed(opsDurationCost);
        contractMetrics.opsDurationMetrics().recordPrecompileOpsDuration(precompile.getName(), opsDurationCost);
        if (frame.getRemainingGas() < gasRequirement) {
            result = PrecompileContractResult.halt(Bytes.EMPTY, Optional.of(INSUFFICIENT_GAS));
        } else {
            frame.decrementRemainingGas(gasRequirement);
            result = precompile.computePrecompile(frame.getInputData(), frame);
            if (result.isRefundGas()) {
                frame.incrementRemainingGas(gasRequirement);
            }
        }
        // We must always call tracePrecompileResult() to ensure the tracer is in a consistent
        // state, because AbstractMessageProcessor.process() will not invoke the tracer's
        // tracePostExecution() method unless start() returns with a state of CODE_EXECUTING;
        // but for a precompile call this never happens.
        finishPrecompileExecution(frame, result, PRECOMPILE, (ActionSidecarContentTracer) tracer);
    }

    /**
     * This method is necessary as the system contracts do not calculate their gas requirements until after
     * the call to computePrecompile. Thus, the logic for checking for sufficient gas must be done in a different
     * order vs normal precompiles.
     *
     * @param systemContract the system contract to execute
     * @param frame the current frame
     * @param tracer the operation tracer
     */
    private void doExecuteSystemContract(@NonNull final HederaSystemContract systemContract, @NonNull final Address systemContractAddress, @NonNull final MessageFrame frame, @NonNull final OperationTracer tracer) {
        final var fullResult = systemContract.computeFully(ContractID.newBuilder().contractNum(numberOfLongZero(systemContractAddress)).build(), frame.getInputData(), frame);
        final var gasRequirement = fullResult.gasRequirement();
        final PrecompileContractResult result;
        // ops duration recording
        final var opsDurationCounter = FrameUtils.opsDurationCounter(frame);
        final var opsDurationSchedule = opsDurationCounter.schedule();
        final var opsDurationCost = gasRequirement * opsDurationSchedule.systemContractGasBasedDurationMultiplier() / opsDurationSchedule.multipliersDenominator();
        opsDurationCounter.recordOpsDurationUnitsConsumed(opsDurationCost);
        contractMetrics.opsDurationMetrics().recordSystemContractOpsDuration(systemContract.getName(), systemContractAddress.toHexString(), opsDurationCost);
        if (frame.getRemainingGas() < gasRequirement) {
            result = PrecompileContractResult.halt(Bytes.EMPTY, Optional.of(INSUFFICIENT_GAS));
        } else {
            if (!fullResult.isRefundGas()) {
                frame.decrementRemainingGas(gasRequirement);
            }
            result = fullResult.result();
        }
        finishPrecompileExecution(frame, result, SYSTEM, (ActionSidecarContentTracer) tracer);
    }

    private void finishPrecompileExecution(@NonNull final MessageFrame frame, @NonNull final PrecompileContractResult result, @NonNull final ContractActionType type, @NonNull final ActionSidecarContentTracer tracer) {
        if (result.getState() == MessageFrame.State.REVERT) {
            frame.setRevertReason(result.getOutput());
        } else {
            frame.setOutputData(result.getOutput());
        }
        frame.setState(result.getState());
        frame.setExceptionalHaltReason(result.getHaltReason());
        tracer.tracePrecompileResult(frame, type);
    }

    private void doTransferValueOrHalt(@NonNull final MessageFrame frame, @NonNull final OperationTracer operationTracer) {
        final var proxyWorldUpdater = (ProxyWorldUpdater) frame.getWorldUpdater();
        // Try to lazy-create the recipient address if it doesn't exist
        if (!addressChecks.isPresent(frame.getRecipientAddress(), frame)) {
            final var maybeReasonToHalt = proxyWorldUpdater.tryLazyCreation(frame.getRecipientAddress(), frame);
            maybeReasonToHalt.ifPresent(reason -> doHaltOnFailedLazyCreation(frame, reason, operationTracer));
        }
        if (!alreadyHalted(frame)) {
            final var maybeReasonToHalt = proxyWorldUpdater.tryTransfer(frame.getSenderAddress(), frame.getRecipientAddress(), frame.getValue().toLong(), acquiredSenderAuthorizationViaDelegateCall(frame));
            maybeReasonToHalt.ifPresent(reason -> {
                if (reason == INVALID_SIGNATURE) {
                    setPropagatedCallFailure(frame, MISSING_RECEIVER_SIGNATURE);
                }
                doHalt(frame, reason, operationTracer);
            });
        }
    }

    private void doHaltIfInvalidSystemCall(@NonNull final MessageFrame frame, @NonNull final OperationTracer operationTracer) {
        if (transfersValue(frame)) {
            doHalt(frame, INVALID_CONTRACT_ID, operationTracer);
        }
    }

    private void doHaltOnFailedLazyCreation(@NonNull final MessageFrame frame, @NonNull final ExceptionalHaltReason reason, @NonNull final OperationTracer tracer) {
        doHalt(frame, reason, tracer, ForLazyCreation.YES);
    }

    private void doHalt(@NonNull final MessageFrame frame, @NonNull final ExceptionalHaltReason reason, @NonNull final OperationTracer tracer) {
        doHalt(frame, reason, tracer, ForLazyCreation.NO);
    }

    private void doHalt(@NonNull final MessageFrame frame, @NonNull final ExceptionalHaltReason reason, @Nullable final OperationTracer operationTracer, @NonNull final ForLazyCreation forLazyCreation) {
        frame.setState(EXCEPTIONAL_HALT);
        frame.setExceptionalHaltReason(Optional.of(reason));
        if (forLazyCreation == ForLazyCreation.YES) {
            frame.decrementRemainingGas(frame.getRemainingGas());
            if (reason == INSUFFICIENT_CHILD_RECORDS) {
                setPropagatedCallFailure(frame, RESULT_CANNOT_BE_EXTERNALIZED);
            }
        }
        if (operationTracer != null) {
            if (forLazyCreation == ForLazyCreation.YES) {
                operationTracer.traceAccountCreationResult(frame, Optional.of(reason));
            } else {
                ((ActionSidecarContentTracer) operationTracer).traceNotExecuting(frame);
            }
        }
    }
}
