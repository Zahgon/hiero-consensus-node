// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.NETWORK;
import com.swirlds.config.api.Configuration;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.io.exceptions.BadIOException;
import org.hiero.consensus.gossip.config.SocketConfig;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncInputStream;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncOutputStream;
import org.hiero.consensus.model.node.NodeId;

/**
 * Manage a single connection with another member, which can be initiated by self or by them. Once the connection is
 * established, it can be used for syncing, and will have heartbeats that keep it alive.
 */
public class SocketConnection implements Connection {

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(SocketConnection.class);

    private final NodeId selfId;

    private final NodeId otherId;

    private final SyncInputStream dis;

    private final SyncOutputStream dos;

    private final Socket socket;

    private final ConnectionTracker connectionTracker;

    private final AtomicBoolean connected = new AtomicBoolean(true);

    private final boolean outbound;

    private final String description;

    private final Configuration configuration;

    /**
     * @param connectionTracker tracks open connections
     * @param selfId            the ID number of the local member
     * @param otherId           the ID number of the other member
     * @param outbound          is the connection outbound
     * @param socket            the socket connecting the two members over TCP/IP
     * @param dis               the input stream
     * @param dos               the output stream
     * @param configuration     the configuration from the platform
     */
    protected SocketConnection(final NodeId selfId, final NodeId otherId, final ConnectionTracker connectionTracker, final boolean outbound, final Socket socket, final SyncInputStream dis, final SyncOutputStream dos, final Configuration configuration) {
        Objects.requireNonNull(socket);
        Objects.requireNonNull(dis);
        Objects.requireNonNull(dos);
        Objects.requireNonNull(configuration);
        this.selfId = selfId;
        this.otherId = otherId;
        this.connectionTracker = connectionTracker;
        this.outbound = outbound;
        this.description = generateDescription();
        this.socket = socket;
        this.dis = dis;
        this.dos = dos;
        this.configuration = configuration;
    }

    public static SocketConnection create(final NodeId selfId, final NodeId otherId, final ConnectionTracker connectionTracker, final boolean outbound, final Socket socket, final SyncInputStream dis, final SyncOutputStream dos, final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NodeId getSelfId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NodeId getOtherId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SyncInputStream getDis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SyncOutputStream getDos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Socket getSocket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTimeout() throws SocketException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(final long timeoutMillis) throws SocketException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void disconnect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean connected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initForSync() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOutbound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
