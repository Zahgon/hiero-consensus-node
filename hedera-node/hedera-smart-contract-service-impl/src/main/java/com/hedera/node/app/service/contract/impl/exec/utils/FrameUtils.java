// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asNumberedContractId;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.isLongZero;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.numberOfLongZero;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.node.app.service.contract.impl.exec.FeatureFlags;
import com.hedera.node.app.service.contract.impl.exec.gas.SystemContractGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.gas.TinybarValues;
import com.hedera.node.app.service.contract.impl.exec.processors.CustomMessageCallProcessor;
import com.hedera.node.app.service.contract.impl.hevm.HevmPropagatedCallFailure;
import com.hedera.node.app.service.contract.impl.infra.StorageAccessTracker;
import com.hedera.node.app.service.contract.impl.records.ContractOperationStreamBuilder;
import com.hedera.node.app.service.contract.impl.state.ProxyWorldUpdater;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.spi.workflows.record.DeleteCapableTransactionStreamBuilder;
import com.hedera.node.config.data.ContractsConfig;
import com.hedera.node.config.data.HederaConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Optional;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.frame.MessageFrame;

public class FrameUtils {

    public static final String CONFIG_CONTEXT_VARIABLE = "contractsConfig";

    public static final String TRACKER_CONTEXT_VARIABLE = "storageAccessTracker";

    public static final String ACTION_SIDECARS_VARIABLE = "actionSidecars";

    public static final String ACTION_SIDECARS_VALIDATION_VARIABLE = "actionSidecarsValidation";

    public static final String BYTECODE_SIDECARS_VARIABLE = "bytecodeSidecars";

    public static final String TINYBAR_VALUES_CONTEXT_VARIABLE = "tinybarValues";

    public static final String HAPI_RECORD_BUILDER_CONTEXT_VARIABLE = "hapiRecordBuilder";

    public static final String PROPAGATED_CALL_FAILURE_CONTEXT_VARIABLE = "propagatedCallFailure";

    public static final String SYSTEM_CONTRACT_GAS_CALCULATOR_CONTEXT_VARIABLE = "systemContractGasCalculator";

    public static final String PENDING_CREATION_BUILDER_CONTEXT_VARIABLE = "pendingCreationBuilder";

    public static final String OPS_DURATION_COUNTER = "opsDurationCounter";

    public static final String INVALID_ADDRESS_CONTEXT_VARIABLE = "invalidAddressContext";

    public static final String HOOK_OWNER_ADDRESS = "hookOwnerAddress";

    public enum EntityType {

        TOKEN, SCHEDULE_TXN, REGULAR_ACCOUNT
    }

    private FrameUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    @NonNull
    public static Configuration configOf(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractsConfig contractsConfigOf(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static HederaConfig hederaConfigOf(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasBytecodeSidecarsEnabled(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasActionSidecarsEnabled(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasActionValidationEnabled(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasValidatedActionSidecarsEnabled(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static StorageAccessTracker accessTrackerFor(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setPropagatedCallFailure(@NonNull final MessageFrame frame, @NonNull final HevmPropagatedCallFailure failure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HevmPropagatedCallFailure getAndClearPropagatedCallFailure(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static PendingCreationMetadata getAndClearPendingCreationMetadata(@NonNull final MessageFrame frame, @NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ProxyWorldUpdater proxyUpdaterFor(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static TinybarValues tinybarValuesFor(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static DeleteCapableTransactionStreamBuilder selfDestructBeneficiariesFor(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTopLevelTransaction(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static ContractOperationStreamBuilder recordBuilderFor(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static SystemContractGasCalculator systemContractGasCalculatorOf(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean acquiredSenderAuthorizationViaDelegateCall(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDelegateCall(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean transfersValue(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean alreadyHalted(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<MessageFrame> maybeNext(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean stackIncludesActiveAddress(@NonNull final MessageFrame frame, @NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum CallType {

        QUALIFIED_DELEGATE, UNQUALIFIED_DELEGATE, DIRECT_OR_PROXY_REDIRECT
    }

    public static CallType callTypeOf(final MessageFrame frame, final EntityType expectedEntityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static CallType validateParentCallType(@NonNull MessageFrame frame, @NonNull CallType viableType) {
        requireNonNull(frame);
        requireNonNull(viableType);
        // make sure we have a parent calling context
        final var stack = frame.getMessageFrameStack();
        final var frames = stack.iterator();
        frames.next();
        if (!frames.hasNext()) {
            // Impossible to get here w/o a catastrophic EVM bug
            throw new IllegalStateException("No parent frame for delegate call");
        }
        // Even a qualified delegatecall must originate from a non-delegatecall
        return isDelegateCall(frames.next()) ? CallType.UNQUALIFIED_DELEGATE : viableType;
    }

    public static boolean contractRequired(@NonNull final MessageFrame frame, @NonNull final Address address, @NonNull final FeatureFlags featureFlags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given recipient address to the frame is of the expected entity type.
     * @param frame current message frame
     * @param expectedEntity expected entity type
     * @return true if the address is of the expected entity type
     */
    private static boolean isExpectedEntityType(final MessageFrame frame, final EntityType expectedEntity) {
        requireNonNull(frame);
        final var recipientAddress = frame.getRecipientAddress();
        final var updater = (ProxyWorldUpdater) frame.getWorldUpdater();
        final var recipient = updater.getHederaAccount(recipientAddress);
        if (recipient != null) {
            return switch(expectedEntity) {
                case TOKEN ->
                    recipient.isTokenFacade();
                case SCHEDULE_TXN ->
                    recipient.isScheduleTxnFacade();
                case REGULAR_ACCOUNT ->
                    recipient.isRegularAccount();
            };
        }
        return false;
    }

    @NonNull
    public static MessageFrame initialFrameOf(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static PropagatedCallFailureRef propagatedCallFailureReference(@NonNull final MessageFrame frame) {
        return initialFrameOf(frame).getContextVariable(PROPAGATED_CALL_FAILURE_CONTEXT_VARIABLE);
    }

    private static PendingCreationMetadataRef pendingCreationMetadataRef(@NonNull final MessageFrame frame) {
        return initialFrameOf(frame).getContextVariable(PENDING_CREATION_BUILDER_CONTEXT_VARIABLE);
    }

    private static boolean isQualifiedDelegate(@NonNull final Address recipient, @NonNull final MessageFrame frame) {
        return isLongZero(recipient) && contractsConfigOf(frame).permittedDelegateCallers().contains(numberOfLongZero(recipient));
    }

    public static boolean isPrecompileEnabled(@NonNull final Address precompileAddress, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isHookExecution(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Address hookOwnerAddress(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InvalidAddressContext invalidAddressContext(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EntityIdFactory entityIdFactory(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OpsDurationCounter opsDurationCounter(@NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void exceptionalHalt(MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
