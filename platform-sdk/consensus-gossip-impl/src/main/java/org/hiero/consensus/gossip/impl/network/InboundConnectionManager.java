// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static com.swirlds.logging.legacy.LogMarker.SOCKET_EXCEPTIONS;
import java.util.concurrent.locks.Condition;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.concurrent.locks.AutoClosableResourceLock;
import org.hiero.base.concurrent.locks.Locks;
import org.hiero.base.concurrent.locks.locked.LockedResource;
import org.hiero.consensus.gossip.impl.network.connection.NotConnectedConnection;

/**
 * Manages a connection that is initiated by the peer. If a new connection is established by the peer, the previous one
 * will be closed.
 *
 * Calls to the method {@link #newConnection(Connection)} are thread safe. Calls to {@link #waitForConnection()} and
 * {@link #getConnection()} are not. It is assumed that these methods will either be always called by the same thread, or
 * there should be some external synchronization on them.
 */
public class InboundConnectionManager implements ConnectionManager {

    private static final Logger logger = LogManager.getLogger(InboundConnectionManager.class);

    /**
     * the current connection in use, initially not connected. there is no synchronization on this variable
     */
    private Connection currentConn = NotConnectedConnection.getSingleton();

    /**
     * locks the connection managed by this instance
     */
    private final AutoClosableResourceLock<Connection> lock = Locks.createResourceLock(currentConn);

    /**
     * condition to wait on for a new connection
     */
    private final Condition newConnectionSignal = lock.newCondition();

    @Override
    public Connection waitForConnection() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Connection getConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Waits for a new connection until it's supplied via the {@link #newConnection(Connection)} method
     *
     * @return the new connection
     * @throws InterruptedException
     * 		if interrupted while waiting
     */
    private Connection waitForNewConnection() throws InterruptedException {
        try (final LockedResource<Connection> lockedConn = lock.lock()) {
            while (!lockedConn.getResource().connected()) {
                newConnectionSignal.await();
            }
            return lockedConn.getResource();
        }
    }

    @Override
    public void newConnection(final Connection connection) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOutbound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
