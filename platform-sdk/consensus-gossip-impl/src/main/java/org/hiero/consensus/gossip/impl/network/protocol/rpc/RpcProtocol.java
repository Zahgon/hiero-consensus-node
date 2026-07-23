// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.protocol.rpc;

import static com.swirlds.logging.legacy.LogMarker.FREEZE;
import com.hedera.hapi.platform.event.GossipEvent;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.pool.CachedPoolParallelExecutor;
import org.hiero.consensus.event.IntakeEventCounter;
import org.hiero.consensus.gossip.config.BroadcastConfig;
import org.hiero.consensus.gossip.config.SyncConfig;
import org.hiero.consensus.gossip.impl.gossip.GossipController;
import org.hiero.consensus.gossip.impl.gossip.permits.SyncGuard;
import org.hiero.consensus.gossip.impl.gossip.permits.SyncGuardFactory;
import org.hiero.consensus.gossip.impl.gossip.permits.SyncPermitProvider;
import org.hiero.consensus.gossip.impl.gossip.shadowgraph.RpcPeerHandler;
import org.hiero.consensus.gossip.impl.gossip.shadowgraph.ShadowgraphSynchronizer;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncMetrics;
import org.hiero.consensus.gossip.impl.network.NetworkMetrics;
import org.hiero.consensus.gossip.impl.network.NetworkUtils;
import org.hiero.consensus.gossip.impl.network.protocol.PeerProtocol;
import org.hiero.consensus.gossip.impl.network.protocol.Protocol;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.monitoring.FallenBehindMonitor;

/**
 * Implementation of a factory for rpc protocol, encompassing new sync and broadcast atm
 */
public class RpcProtocol implements Protocol, GossipController {

    private static final Logger logger = LogManager.getLogger(RpcProtocol.class);

    private final CachedPoolParallelExecutor executor;

    private final AtomicReference<PlatformStatus> platformStatus = new AtomicReference<>(PlatformStatus.STARTING_UP);

    private final NetworkMetrics networkMetrics;

    private final Time time;

    private final SyncMetrics syncMetrics;

    private final SyncConfig syncConfig;

    private final BroadcastConfig broadcastConfig;

    private final ShadowgraphSynchronizer synchronizer;

    private final SyncPermitProvider permitProvider;

    private final AtomicBoolean gossipHalted = new AtomicBoolean(false);

    private final IntakeEventCounter intakeEventCounter;

    /**
     * Our own node id
     */
    private final NodeId selfId;

    /**
     * Control for making sure that in case of limited amount of concurrent syncs we are not synchronizing with the same
     * peers over and over.
     */
    private final SyncGuard syncGuard;

    private final FallenBehindMonitor fallenBehindMonitor;

    private final Consumer<PlatformEvent> receivedEventHandler;

    private volatile boolean started;

    /**
     * List of all started sync exchanges with remote peers
     */
    private final List<RpcPeerHandler> allRpcPeers = new CopyOnWriteArrayList<>();

    /**
     * Constructs a new sync protocol
     *
     * @param configuration the platform configuration
     * @param metrics  the platform metrics
     * @param time source of time
     * @param synchronizer the shadow graph synchronizer, responsible for actually doing the sync
     * @param executor  executor to run read/write threads
     * @param intakeEventCounter keeps track of how many events have been received from each peerr
     * @param rosterSize estimated roster size
     * @param networkMetrics network metrics to register data about communication traffic and latencies
     * @param syncMetrics metrics tracking syncing platform
     * @param selfId id of the current node
     * @param fallenBehindMonitor shared monitoring of our event window falling behind peers
     * @param receivedEventHandler events that are received are passed here
     */
    public RpcProtocol(@NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final ShadowgraphSynchronizer synchronizer, @NonNull final CachedPoolParallelExecutor executor, @NonNull final IntakeEventCounter intakeEventCounter, final int rosterSize, @NonNull final NetworkMetrics networkMetrics, @NonNull final SyncMetrics syncMetrics, @NonNull final NodeId selfId, @NonNull final FallenBehindMonitor fallenBehindMonitor, @NonNull final Consumer<PlatformEvent> receivedEventHandler) {
        this.synchronizer = synchronizer;
        this.intakeEventCounter = Objects.requireNonNull(intakeEventCounter);
        this.syncConfig = configuration.getConfigData(SyncConfig.class);
        this.broadcastConfig = configuration.getConfigData(BroadcastConfig.class);
        final int permitCount;
        if (syncConfig.onePermitPerPeer()) {
            permitCount = rosterSize - 1;
        } else {
            permitCount = syncConfig.syncProtocolPermitCount();
        }
        this.permitProvider = new SyncPermitProvider(configuration, metrics, time, permitCount);
        this.executor = Objects.requireNonNull(executor);
        this.networkMetrics = Objects.requireNonNull(networkMetrics);
        this.time = Objects.requireNonNull(time);
        this.syncMetrics = Objects.requireNonNull(syncMetrics);
        this.selfId = selfId;
        this.syncGuard = SyncGuardFactory.create(syncConfig.fairMaxConcurrentSyncs(), syncConfig.fairMinimalRoundRobinSize(), rosterSize);
        this.fallenBehindMonitor = fallenBehindMonitor;
        this.receivedEventHandler = receivedEventHandler;
    }

    @Override
    public PeerProtocol createPeerInstance(@NonNull final NodeId peerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updatePlatformStatus(@NonNull final PlatformStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEvent(@NonNull final PlatformEvent platformEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void adjustTotalPermits(final int permitsDifference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportUnhealthyDuration(@NonNull final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
