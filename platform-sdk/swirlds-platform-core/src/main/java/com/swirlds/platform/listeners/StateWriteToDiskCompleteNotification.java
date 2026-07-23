// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.listeners;

import java.time.Instant;
import org.hiero.consensus.model.notification.AbstractNotification;
import org.hiero.consensus.model.notification.Notification;

/**
 * Class that provides {@link Notification} when state is written to disk
 */
public class StateWriteToDiskCompleteNotification extends AbstractNotification {

    private final long roundNumber;

    private final Instant consensusTimestamp;

    private final boolean isFreezeState;

    public StateWriteToDiskCompleteNotification(final long roundNumber, final Instant consensusTimestamp, final boolean isFreezeState) {
        this.roundNumber = roundNumber;
        this.consensusTimestamp = consensusTimestamp;
        this.isFreezeState = isFreezeState;
    }

    public long getRoundNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFreezeState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
