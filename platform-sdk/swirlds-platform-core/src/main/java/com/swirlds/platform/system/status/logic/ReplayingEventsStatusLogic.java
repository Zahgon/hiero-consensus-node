// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.system.status.logic;

import com.swirlds.platform.system.status.IllegalPlatformStatusException;
import com.swirlds.platform.system.status.PlatformStatusConfig;
import com.swirlds.platform.system.status.actions.CatastrophicFailureAction;
import com.swirlds.platform.system.status.actions.FallenBehindAction;
import com.swirlds.platform.system.status.actions.FreezePeriodEnteredAction;
import com.swirlds.platform.system.status.actions.ReconnectCompleteAction;
import com.swirlds.platform.system.status.actions.SelfEventReachedConsensusAction;
import com.swirlds.platform.system.status.actions.StateWrittenToDiskAction;
import com.swirlds.platform.system.status.actions.TimeElapsedAction;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.pces.actions.DoneReplayingEventsAction;
import org.hiero.consensus.pces.actions.StartedReplayingEventsAction;

/**
 * Class containing the state machine logic for the {@link PlatformStatus#REPLAYING_EVENTS} status.
 */
public class ReplayingEventsStatusLogic implements PlatformStatusLogic {

    /**
     * The platform status config
     */
    private final PlatformStatusConfig config;

    /**
     * The round number of the freeze period if one has been entered, otherwise null
     */
    private Long freezeRound = null;

    /**
     * Constructor
     *
     * @param config the platform status config
     */
    public ReplayingEventsStatusLogic(@NonNull final PlatformStatusConfig config) {
        this.config = Objects.requireNonNull(config);
    }

    @NonNull
    @Override
    public PlatformStatusLogic processCatastrophicFailureAction(@NonNull final CatastrophicFailureAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processDoneReplayingEventsAction(@NonNull final DoneReplayingEventsAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processFallenBehindAction(@NonNull final FallenBehindAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processFreezePeriodEnteredAction(@NonNull final FreezePeriodEnteredAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processReconnectCompleteAction(@NonNull final ReconnectCompleteAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processSelfEventReachedConsensusAction(@NonNull final SelfEventReachedConsensusAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processStartedReplayingEventsAction(@NonNull final StartedReplayingEventsAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processStateWrittenToDiskAction(@NonNull final StateWrittenToDiskAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatusLogic processTimeElapsedAction(@NonNull final TimeElapsedAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public PlatformStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
