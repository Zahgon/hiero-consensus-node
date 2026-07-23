// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.listeners;

import com.swirlds.state.State;
import java.time.Instant;
import org.hiero.consensus.model.notification.AbstractNotification;
import org.hiero.consensus.model.notification.Notification;

/**
 * Class that provides {@link Notification} when reconnect completes
 */
public class ReconnectCompleteNotification extends AbstractNotification {

    private final long roundNumber;

    private final Instant consensusTimestamp;

    private final State state;

    public ReconnectCompleteNotification(final long roundNumber, final Instant consensusTimestamp, final State state) {
        this.roundNumber = roundNumber;
        this.consensusTimestamp = consensusTimestamp;
        this.state = state;
    }

    public long getRoundNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public State getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
