// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.wiring;

import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.swirlds.component.framework.wires.input.NoInput;
import com.swirlds.platform.builder.ApplicationCallbacks;
import com.swirlds.platform.components.EventWindowManager;
import com.swirlds.platform.state.hashlogger.HashLogger;
import com.swirlds.platform.state.iss.IssDetector;
import com.swirlds.platform.state.signed.StateSignatureCollector;
import com.swirlds.platform.state.snapshot.StateDumpRequest;
import com.swirlds.platform.state.snapshot.StateSnapshotManager;
import com.swirlds.platform.system.PlatformMonitor;
import com.swirlds.platform.system.status.StatusActionSubmitter;
import com.swirlds.platform.system.status.StatusStateMachine;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.consensus.event.creator.EventCreatorModule;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.quiescence.QuiescenceCommand;
import org.hiero.consensus.model.status.PlatformStatusAction;
import org.hiero.consensus.model.stream.RunningEventHashOverride;
import org.hiero.consensus.pces.PcesModule;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.SignedState;

/**
 * Responsible for coordinating activities through the component's wire for the platform.
 *
 * @param components
 */
public record PlatformCoordinator(@NonNull PlatformComponents components, @NonNull ApplicationCallbacks callbacks) implements StatusActionSubmitter {

    /**
     * Constructor
     */
    public PlatformCoordinator {
        Objects.requireNonNull(components);
        Objects.requireNonNull(callbacks);
    }

    public void flushIntakePipeline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startGossip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sendStateToHashLogger(@NonNull final SignedState signedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateRunningHash(@NonNull final RunningEventHashOverride runningHashUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void overrideIssDetectorState(@NonNull final ReservedSignedState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void signalEndOfPcesReplay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void consensusSnapshotOverride(@NonNull final ConsensusSnapshot consensusSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flushTransactionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flushStateHasher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void submitStatusAction(@NonNull final PlatformStatusAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void injectPcesMinimumBirthRoundToStore(@NonNull final long minimumBirthRoundNonAncientForOldestState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dumpStateToDisk(@NonNull final StateDumpRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void injectSignatureCollectorState(@NonNull final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void quiescenceCommand(@NonNull final QuiescenceCommand quiescenceCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
