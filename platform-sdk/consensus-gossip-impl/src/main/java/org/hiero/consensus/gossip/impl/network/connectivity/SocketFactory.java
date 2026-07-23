// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.connectivity;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Objects;
import org.hiero.consensus.gossip.config.GossipConfig;
import org.hiero.consensus.gossip.config.NetworkEndpoint;
import org.hiero.consensus.gossip.config.SocketConfig;
import org.hiero.consensus.gossip.impl.network.PeerInfo;
import org.hiero.consensus.model.node.NodeId;

/**
 * Creates, binds and connects server and client sockets
 */
public interface SocketFactory {

    /**
     * The IPv4 address to listen all interface: [0.0.0.0].
     */
    byte[] ALL_INTERFACES = new byte[] { 0, 0, 0, 0 };

    int IP_TOP_MIN = 0;

    int IP_TOP_MAX = 255;

    static boolean isIpTopInRange(final int ipTos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void configureAndBind(@NonNull final NodeId selfId, @NonNull final ServerSocket serverSocket, @NonNull final SocketConfig socketConfig, @NonNull final GossipConfig gossipConfig, final int port) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void configureAndConnect(@NonNull final Socket clientSocket, @NonNull final SocketConfig socketConfig, @NonNull final String hostname, final int port) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new ServerSocket, then binds it to the given port on all interfaces
     *
     * @param port
     * 		the port to bind to
     * @return a new server socket
     * @throws IOException
     * 		if the socket cannot be created
     */
    @NonNull
    ServerSocket createServerSocket(final int port) throws IOException;

    /**
     * Create a new Socket, then connect to the given ip and port.
     *
     * @param hostname
     * 		the address to connect to
     * @param port
     * 		the port to connect to
     * @return the new socket
     * @throws IOException
     * 		if the connection cannot be made
     */
    @NonNull
    Socket createClientSocket(@NonNull final String hostname, final int port) throws IOException;

    /**
     * Reloads the trust store with peer certificates
     *
     * @param peers the updated list of peers
     */
    void reload(@NonNull final Collection<PeerInfo> peers);
}
