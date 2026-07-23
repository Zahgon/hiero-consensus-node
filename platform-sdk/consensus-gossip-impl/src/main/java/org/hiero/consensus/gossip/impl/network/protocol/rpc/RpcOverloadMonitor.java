// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.protocol.rpc;

import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.function.Consumer;
import org.hiero.consensus.gossip.config.BroadcastConfig;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncMetrics;

/**
 * Helper class for checking if rpc communication is overloaded (ping or output queue) and informs to disable broadcast
 * if it is the case. From this class point of view it doesn't know anything about broadcast, just informs provided
 * callback about being 'overloaded' Please see {@link BroadcastConfig#throttleOutputQueueThreshold()},
 * {@link BroadcastConfig#disablePingThreshold()} and {@link BroadcastConfig#pauseOnLag()} for configuration
 * options
 */
public class RpcOverloadMonitor {

    private static final long ENABLED = -1L;

    private final BroadcastConfig broadcastConfig;

    private final SyncMetrics syncMetrics;

    private final Time time;

    private final Consumer<Boolean> communicationOverloadHandler;

    private volatile long disabledBroadcastDueToQueueSizeTime = ENABLED;

    private volatile long disabledBroadcastDueToLagTime = ENABLED;

    public RpcOverloadMonitor(@NonNull final BroadcastConfig syncConfig, @NonNull final SyncMetrics syncMetrics, @NonNull final Time time, @NonNull final Consumer<Boolean> communicationOverloadHandler) {
        this.broadcastConfig = Objects.requireNonNull(syncConfig);
        this.syncMetrics = Objects.requireNonNull(syncMetrics);
        this.time = Objects.requireNonNull(time);
        this.communicationOverloadHandler = Objects.requireNonNull(communicationOverloadHandler);
    }

    public void reportOutputQueueSize(final int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportPing(final long pingMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Each time we disable broadcast due to some factor, we don't want to enable it back until that factor is ok for
     * certain period of time, to avoid flickering
     *
     * @param disableTime when the metric breach was observed last time
     * @return has enough time passed since last breach to be able to enable broadcast back
     */
    private boolean enoughTimePassedAfterDisable(final long disableTime) {
        return time.currentTimeMillis() - disableTime > broadcastConfig.pauseOnLag().toMillis();
    }
}
