// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static java.util.Objects.requireNonNull;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.base.concurrent.locks.AutoClosableLock;
import org.hiero.base.concurrent.locks.Locks;
import org.hiero.consensus.concurrent.framework.StoppableThread;
import org.hiero.consensus.concurrent.framework.TypedStoppableThread;
import org.hiero.consensus.concurrent.framework.config.StoppableThreadConfiguration;
import org.hiero.consensus.concurrent.manager.ThreadManager;
import org.hiero.consensus.gossip.config.GossipConfig;
import org.hiero.consensus.gossip.config.SocketConfig;
import org.hiero.consensus.gossip.config.SyncConfig;
import org.hiero.consensus.gossip.impl.network.communication.NegotiationProtocols;
import org.hiero.consensus.gossip.impl.network.communication.ProtocolNegotiatorThread;
import org.hiero.consensus.gossip.impl.network.connectivity.InboundConnectionHandler;
import org.hiero.consensus.gossip.impl.network.protocol.Protocol;
import org.hiero.consensus.gossip.impl.network.protocol.ProtocolRunnable;
import org.hiero.consensus.gossip.impl.network.topology.ConnectionManagerFactory;
import org.hiero.consensus.gossip.impl.network.topology.DynamicConnectionManagers;
import org.hiero.consensus.gossip.impl.network.topology.StaticTopology;
import org.hiero.consensus.model.node.KeysAndCerts;
import org.hiero.consensus.model.node.NodeId;

/**
 * Opening and monitoring of new connections for gossip/broadcast neighbours.
 */
public class PeerCommunication implements ConnectionTracker {

    private static final Logger logger = LogManager.getLogger(PeerCommunication.class);

    public static final String PLATFORM_THREAD_POOL_NAME = "platform-core";

    private final AutoClosableLock peerLock = Locks.createAutoLock();

    private final NetworkMetrics networkMetrics;

    private StaticTopology topology;

    private final KeysAndCerts ownKeysAndCerts;

    private final Configuration configuration;

    private final Time time;

    private List<PeerInfo> peers;

    private final PeerInfo selfPeer;

    private DynamicConnectionManagers connectionManagers;

    private ThreadManager threadManager;

    private final NodeId selfId;

    private List<ProtocolRunnable> handshakeProtocols;

    private List<Protocol> protocolList;

    private PeerConnectionServer connectionServer;

    private final Map<Object, DedicatedStoppableThread<NodeId>> dedicatedThreads = new HashMap<>();

    private final List<DedicatedStoppableThread<NodeId>> dedicatedThreadsToModify = new ArrayList<>();

    private boolean started = false;

    private TypedStoppableThread<InterruptableRunnable> connectionServerThread;

    /**
     * Create manager of communication with neighbouring nodes for exchanging events.
     *
     * @param configuration the platform configuration
     * @param metrics the metrics system
     * @param time source of time
     * @param peers the current list of peers
     * @param selfPeer this node's data
     * @param ownKeysAndCerts private keys and public certificates for this node
     */
    public PeerCommunication(@NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final List<PeerInfo> peers, @NonNull final PeerInfo selfPeer, @NonNull final KeysAndCerts ownKeysAndCerts) {
        this.configuration = requireNonNull(configuration);
        this.time = requireNonNull(time);
        this.ownKeysAndCerts = requireNonNull(ownKeysAndCerts);
        this.peers = Collections.unmodifiableList(requireNonNull(peers));
        this.selfPeer = requireNonNull(selfPeer);
        this.selfId = selfPeer.nodeId();
        this.networkMetrics = new NetworkMetrics(metrics, selfPeer.nodeId(), peers);
        metrics.addUpdater(networkMetrics::update);
        this.topology = new StaticTopology(peers, selfPeer.nodeId());
    }

    public void initialize(@NonNull final ThreadManager threadManager, @NonNull final List<ProtocolRunnable> handshakeProtocols, @NonNull final List<Protocol> protocols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NetworkMetrics getNetworkMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRemovePeers(@NonNull final List<PeerInfo> added, @NonNull final List<PeerInfo> removed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void newConnectionOpened(@NonNull final Connection sc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void connectionClosed(final boolean outbound, @NonNull final Connection conn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<DedicatedStoppableThread<NodeId>> buildProtocolThreads(Collection<NodeId> peers) {
        final GossipConfig gossipConfig = configuration.getConfigData(GossipConfig.class);
        final SyncConfig syncConfig = configuration.getConfigData(SyncConfig.class);
        final Duration hangingThreadDuration = gossipConfig.hangingThreadDuration();
        final ArrayList<DedicatedStoppableThread<NodeId>> syncProtocolThreads = new ArrayList<DedicatedStoppableThread<NodeId>>();
        for (final NodeId otherId : peers) {
            syncProtocolThreads.add(new DedicatedStoppableThread<NodeId>(otherId, new StoppableThreadConfiguration<>(threadManager).setPriority(Thread.NORM_PRIORITY).setNodeId(selfId).setComponent(PLATFORM_THREAD_POOL_NAME).setOtherNodeId(otherId).setThreadName("SyncProtocolWith" + otherId).setHangingThreadPeriod(hangingThreadDuration).setWork(new ProtocolNegotiatorThread(connectionManagers.getManager(otherId), syncConfig.syncSleepAfterFailedNegotiation(), handshakeProtocols, new NegotiationProtocols(protocolList.stream().map(protocol -> protocol.createPeerInstance(otherId)).toList()), time)).build()));
        }
        return syncProtocolThreads;
    }

    private PeerConnectionServer createConnectionServer() {
        var inboundConnectionHandler = new InboundConnectionHandler(configuration, time, this, peers, selfId, connectionManagers::newConnection);
        // allow other members to create connections to me
        // Assume all ServiceEndpoints use the same port and use the port from the first endpoint.
        // Previously, this code used a "local port" corresponding to the internal endpoint,
        // which should normally be the second entry in the endpoints list if it's obtained via
        // a regular AddressBook -> Roster conversion.
        // The assumption must be correct, otherwise, if ports were indeed different, then the old code
        // using the AddressBook would never have listened on a port associated with the external endpoint,
        // thus not allowing anyone to connect to the node from outside the local network, which we'd have noticed.
        var socketFactory = NetworkUtils.createSocketFactory(selfId, peers, ownKeysAndCerts, configuration);
        return new PeerConnectionServer(threadManager, selfPeer.port(), inboundConnectionHandler, socketFactory, configuration.getConfigData(SocketConfig.class).maxSocketAcceptThreads());
    }

    /**
     * Registers threads which should be started when {@link #start()} method is called and stopped on {@link #stop()}
     * Order in which this method is called is important, so don't call it concurrently without external control.
     *
     * @param things thread to start
     */
    private void registerDedicatedThreads(@NonNull final Collection<DedicatedStoppableThread<NodeId>> things) {
        requireNonNull(things);
        dedicatedThreadsToModify.addAll(things);
    }

    /**
     * Should be called after {@link #registerDedicatedThreads(Collection)} to actually start/stop threads; it is split
     * into half because this method can be called only for running system, so during startup, dedicated threads will be
     * registered a lot earlier than started Method can be called many times, it will be no-op if no dedicate thread
     * changes were made in meantime Do NOT call this method concurrently; it is not protected against such access and
     * can have undefined behaviour
     */
    private void applyDedicatedThreadsToModify() {
        if (!started) {
            logger.warn("Cannot apply dedicated threads status when gossip is not started");
            return;
        }
        for (DedicatedStoppableThread<NodeId> dst : dedicatedThreadsToModify) {
            var newThread = dst.thread();
            var oldThread = dedicatedThreads.remove(dst.key());
            if (newThread == null) {
                if (oldThread != null && oldThread.thread() != null) {
                    // we are doing interrupt here (and below) instead of stop(), because stop() can block forever
                    // in case of non-cooperating thread blocking in strange place; as future extension, stop()
                    // behaviour can be extended to do best effort stop only, to avoid locking thread
                    oldThread.thread().interrupt();
                } else {
                    logger.warn("Dedicated thread {} was not found, but we were asked to stop it", dst.key());
                }
            } else {
                if (oldThread != null && oldThread.thread() != null) {
                    oldThread.thread().interrupt();
                }
                dedicatedThreads.put(dst.key(), dst);
                newThread.start();
            }
        }
        dedicatedThreadsToModify.clear();
    }
}

/**
 * Represents a thread created for a specific context
 *
 * @param key opaque context for which this thread is created
 * @param thread thread itself, to be started/stopped/forgotten depending on the key context
 */
record DedicatedStoppableThread<E>(@NonNull E key, @Nullable StoppableThread thread) {
}
