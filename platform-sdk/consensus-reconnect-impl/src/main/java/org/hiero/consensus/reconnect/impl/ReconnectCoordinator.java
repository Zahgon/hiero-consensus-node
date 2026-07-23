// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.reconnect.impl;

import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.platformstate.PlatformStateUtils.consensusSnapshotOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.legacyRunningEventHashOf;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.swirlds.component.framework.wires.input.NoInput;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.components.AppNotifier;
import com.swirlds.platform.event.branching.BranchDetector;
import com.swirlds.platform.event.branching.BranchReporter;
import com.swirlds.platform.listeners.ReconnectCompleteNotification;
import com.swirlds.platform.state.nexus.SignedStateNexus;
import com.swirlds.platform.state.signed.StateSignatureCollector;
import com.swirlds.platform.system.status.StatusStateMachine;
import com.swirlds.platform.wiring.PlatformComponents;
import com.swirlds.platform.wiring.PlatformCoordinator;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.event.intake.EventIntakeModule;
import org.hiero.consensus.hashgraph.config.ConsensusConfig;
import org.hiero.consensus.model.status.PlatformStatusAction;
import org.hiero.consensus.model.stream.RunningEventHashOverride;
import org.hiero.consensus.pces.PcesModule;
import org.hiero.consensus.roster.RosterHistory;
import org.hiero.consensus.roster.RosterStateUtils;
import org.hiero.consensus.round.EventWindowUtils;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.SignedState;

/**
 * Responsible for coordinating activities through the component's wire for reconnect-related operations.
 */
public class ReconnectCoordinator {

    private final PlatformComponents components;

    private final PlatformCoordinator platformCoordinator;

    /**
     * Constructor
     *
     * @param components the components to coordinate
     * @param platformCoordinator the platform coordinator to use for certain operations
     */
    public ReconnectCoordinator(@NonNull final PlatformComponents components, @NonNull final PlatformCoordinator platformCoordinator) {
        this.components = requireNonNull(components);
        this.platformCoordinator = requireNonNull(platformCoordinator);
    }

    public void submitStatusAction(@NonNull final PlatformStatusAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resumeGossip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pauseGossip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sendReconnectCompleteNotification(@NonNull final SignedState signedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadReconnectState(@NonNull final Configuration configuration, @NonNull final SignedState signedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see StateSignatureCollector#addReservedState
     */
    private void putSignatureCollectorState(@NonNull final ReservedSignedState reserve) {
        components.stateSignatureCollectorWiring().getInputWire(StateSignatureCollector::addReservedState).put(reserve);
    }

    /**
     * @see EventIntakeModule#rosterHistoryInputWire()
     */
    private void injectRosterHistory(@NonNull final RosterHistory rosterHistory) {
        components.eventIntakeModule().rosterHistoryInputWire().inject(rosterHistory);
    }

    /**
     * @see PcesModule#discontinuityInputWire()
     */
    private void registerPcesDiscontinuity(final long round) {
        components.pcesModule().discontinuityInputWire().inject(round);
    }
}
