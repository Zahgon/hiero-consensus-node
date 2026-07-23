// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.reconnect.impl;

import static com.swirlds.logging.legacy.LogMarker.RECONNECT;
import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.throttle.RateLimitedLogger;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.reconnect.config.ReconnectConfig;

/**
 * This object is responsible for restricting the frequency of reconnects (in the role of the sender).
 */
public class ReconnectStateTeacherThrottle {

    private static final Logger logger = LogManager.getLogger(ReconnectStateTeacherThrottle.class);

    /**
     * Reconnect settings for this node.
     */
    private final ReconnectConfig config;

    /**
     * A map from node IDs to reconnect times. Nodes not in this map have either never reconnected or have reconnected
     * only in the distant past.
     */
    private final HashMap<NodeId, Instant> lastReconnectTime;

    /**
     * The node that is currently reconnecting, or null of no node is currently reconnecting.
     */
    private NodeId reconnectingNode;

    /**
     * A rate limited logger for rejecting teacher role due to already teaching another node.
     */
    private final RateLimitedLogger alreadyHelpingLogger;

    /**
     * A rate limited logger for rejecting teacher role due to throttle limit.
     */
    private final RateLimitedLogger throttledLogger;

    /**
     * A method used to get the current time. Useful to have for debugging.
     */
    private Supplier<Instant> currentTime;

    public ReconnectStateTeacherThrottle(@NonNull final ReconnectConfig config, @NonNull final Time time) {
        this.config = Objects.requireNonNull(config, "config must not be null");
        Objects.requireNonNull(time);
        lastReconnectTime = new HashMap<>();
        reconnectingNode = null;
        currentTime = Instant::now;
        alreadyHelpingLogger = new RateLimitedLogger(logger, time, config.minimumTimeBetweenReconnects());
        throttledLogger = new RateLimitedLogger(logger, time, config.minimumTimeBetweenReconnects());
    }

    /**
     * Prune records of old reconnect attempts that no longer need to be tracked.
     */
    private void forgetOldReconnects(final Instant now) {
        final Iterator<Instant> iterator = lastReconnectTime.values().iterator();
        while (iterator.hasNext()) {
            final Duration elapsed = Duration.between(iterator.next(), now);
            if (config.minimumTimeBetweenReconnects().minus(elapsed).isNegative()) {
                iterator.remove();
            }
        }
    }

    public synchronized boolean initiateReconnect(final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void reconnectAttemptFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumberOfRecentReconnects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentTime(final Supplier<Instant> currentTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
