// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.connection;

import java.net.SocketException;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncInputStream;
import org.hiero.consensus.gossip.impl.gossip.sync.SyncOutputStream;
import org.hiero.consensus.gossip.impl.network.Connection;
import org.hiero.consensus.model.node.NodeId;

/**
 * An implementation of {@link Connection} that is used to avoid returning null if there is no connection. This
 * connection will never be connected and will do nothing on disconnect. All other methods will throw an exception.
 */
public class NotConnectedConnection implements Connection {

    private static final Connection SINGLETON = new NotConnectedConnection();

    public static Connection getSingleton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void disconnect() {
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

    @Override
    public boolean connected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTimeout() throws SocketException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(long timeoutMillis) throws SocketException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initForSync() {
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
