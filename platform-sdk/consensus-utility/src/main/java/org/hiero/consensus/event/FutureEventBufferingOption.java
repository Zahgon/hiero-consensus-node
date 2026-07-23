// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event;

import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * Specifies the option for buffering future events with the {@link FutureEventBuffer}.
 */
public enum FutureEventBufferingOption {

    /**
     * Buffer events that are greater the pending consensus round.
     */
    PENDING_CONSENSUS_ROUND,
    /**
     * Buffer events that are greater the desired event birth round.
     */
    EVENT_BIRTH_ROUND;

    public long getOldestRoundToBuffer(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMaximumReleasableRound(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
