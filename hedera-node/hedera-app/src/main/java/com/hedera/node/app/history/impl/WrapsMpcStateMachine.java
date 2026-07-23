// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history.impl;

import static com.hedera.hapi.node.state.history.WrapsPhase.AGGREGATE;
import static com.hedera.hapi.node.state.history.WrapsPhase.POST_AGGREGATION;
import static com.hedera.hapi.node.state.history.WrapsPhase.R1;
import static com.hedera.hapi.node.state.history.WrapsPhase.R2;
import static com.hedera.hapi.node.state.history.WrapsPhase.R3;
import static com.hedera.node.app.service.roster.impl.RosterTransitionWeights.moreThanHalfOfTotal;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.history.WrapsPhase;
import com.hedera.node.app.history.ReadableHistoryStore.WrapsMessagePublication;
import com.hedera.node.app.service.roster.impl.RosterTransitionWeights;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * State machine logic for the multi-party computation (MPC) phases of the WRAPS protocol.
 */
@Singleton
public class WrapsMpcStateMachine {

    public static final Set<WrapsPhase> POST_MPC_PHASES = Set.of(AGGREGATE, POST_AGGREGATION);

    @Inject
    public WrapsMpcStateMachine() {
        // Dagger2
    }

    /**
     * Represents a transition of the WRAPS signing state machine; may be a no-op transition, and always is
     * if the publication triggering the transition was not accepted (e.g., because it was for the wrong phase
     * or was a duplicate).
     * @param publicationAccepted whether the publication triggering the transition was accepted
     * @param newCurrentPhase the new current phase after the transition
     * @param gracePeriodEndTimeUpdate the new grace period end time after the transition, if applicable
     */
    public record Transition(boolean publicationAccepted, @NonNull WrapsPhase newCurrentPhase, @Nullable Instant gracePeriodEndTimeUpdate) {

        public Transition {
            requireNonNull(newCurrentPhase);
        }

        public static Transition rejectedAt(@NonNull final WrapsPhase currentPhase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Transition incorporatedIn(@NonNull final WrapsPhase currentPhase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Transition advanceTo(@NonNull final WrapsPhase currentPhase, @Nullable final Instant gracePeriodEndTimeUpdate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Transition onNext(@NonNull final WrapsMessagePublication publication, @NonNull final WrapsPhase currentPhase, @NonNull final RosterTransitionWeights weights, @NonNull final Duration gracePeriod, @NonNull final Map<WrapsPhase, SortedMap<Long, WrapsMessagePublication>> phaseMessages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
