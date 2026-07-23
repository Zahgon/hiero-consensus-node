// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.connectivity;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.NETWORK;
import static com.swirlds.logging.legacy.LogMarker.SOCKET_EXCEPTIONS;
import static com.swirlds.logging.legacy.LogMarker.TCP_CONNECT_EXCEPTIONS;
import static java.util.Objects.requireNonNull;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.gossip.config.GossipConfig;
import org.hiero.consensus.gossip.config.NetworkEndpoint;
import org.hiero.consensus.gossip.config.SocketConfig;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncInputStream;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncOutputStream;
import org.hiero.consensus.gossip.impl.network.Connection;
import org.hiero.consensus.gossip.impl.network.ConnectionTracker;
import org.hiero.consensus.gossip.impl.network.NetworkUtils;
import org.hiero.consensus.gossip.impl.network.PeerInfo;
import org.hiero.consensus.gossip.impl.network.SocketConnection;
import org.hiero.consensus.gossip.impl.network.connection.NotConnectedConnection;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterEntryNotFoundException;

/**
 * Creates outbound connections to the requested peers
 */
public class OutboundConnectionCreator {

    private static final Logger logger = LogManager.getLogger(OutboundConnectionCreator.class);

    private static final String LOCALHOST = "127.0.0.1";

    private final NodeId selfId;

    private final SocketConfig socketConfig;

    private final GossipConfig gossipConfig;

    private final ConnectionTracker connectionTracker;

    private final SocketFactory socketFactory;

    private final Configuration configuration;

    private final Map<NodeId, PeerInfo> peers = new HashMap<>();

    public OutboundConnectionCreator(@NonNull final Configuration configuration, @NonNull final NodeId selfId, @NonNull final ConnectionTracker connectionTracker, @NonNull final SocketFactory socketFactory, @NonNull final List<PeerInfo> peers) {
        this.configuration = requireNonNull(configuration);
        this.selfId = requireNonNull(selfId);
        this.connectionTracker = requireNonNull(connectionTracker);
        this.socketFactory = requireNonNull(socketFactory);
        this.peers.putAll(peers.stream().collect(Collectors.toMap(PeerInfo::nodeId, Function.identity())));
        this.socketConfig = configuration.getConfigData(SocketConfig.class);
        this.gossipConfig = configuration.getConfigData(GossipConfig.class);
    }

    public Connection createConnection(final NodeId otherId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
