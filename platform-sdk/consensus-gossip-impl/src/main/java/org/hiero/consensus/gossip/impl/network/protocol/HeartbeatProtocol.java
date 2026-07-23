// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.protocol;

import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.Objects;
import org.hiero.consensus.gossip.config.SyncConfig;
import org.hiero.consensus.gossip.impl.network.NetworkMetrics;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.status.PlatformStatus;

/**
 * Implementation of a factory for heartbeat protocol
 */
public class HeartbeatProtocol implements Protocol {

    /**
     * The period at which the heartbeat protocol should be executed
     */
    private final Duration heartbeatPeriod;

    /**
     * Network metrics, for recording roundtrip heartbeat time
     */
    private final NetworkMetrics networkMetrics;

    /**
     * Source of time
     */
    private final Time time;

    public HeartbeatProtocol(@NonNull final Duration heartbeatPeriod, @NonNull final NetworkMetrics networkMetrics, @NonNull final Time time) {
        this.heartbeatPeriod = Objects.requireNonNull(heartbeatPeriod);
        this.networkMetrics = Objects.requireNonNull(networkMetrics);
        this.time = Objects.requireNonNull(time);
    }

    public static HeartbeatProtocol create(@NonNull final Configuration configuration, @NonNull final Time time, @NonNull final NetworkMetrics networkMetrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public HeartbeatPeerProtocol createPeerInstance(@NonNull final NodeId peerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updatePlatformStatus(@NonNull final PlatformStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
