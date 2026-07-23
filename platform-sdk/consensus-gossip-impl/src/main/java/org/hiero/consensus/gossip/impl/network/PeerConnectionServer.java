// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;
import org.hiero.consensus.concurrent.manager.ThreadManager;
import org.hiero.consensus.gossip.impl.network.connectivity.InboundConnectionHandler;
import org.hiero.consensus.gossip.impl.network.connectivity.SocketFactory;

/**
 * Listens on a server socket for incoming connections. All new connections are passed on to the supplied handler.
 */
public class PeerConnectionServer implements InterruptableRunnable {

    /**
     * number of milliseconds to sleep when a server socket binds fails until trying again
     */
    private static final int SLEEP_AFTER_BIND_FAILED_MS = 100;

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(PeerConnectionServer.class);

    /**
     * the port that this server listens on for establishing new connections
     */
    private final int port;

    /**
     * responsible for creating and binding the server socket
     */
    private final SocketFactory socketFactory;

    /**
     * handles newly established connections
     */
    private volatile InboundConnectionHandler newConnectionHandler;

    /**
     * a thread pool used to handle incoming connections - we need it, as ssl handshake takes long
     */
    private final ExecutorService incomingConnPool;

    /**
     * @param threadManager            responsible for managing thread lifecycles
     * @param port                     the port ot use
     * @param inboundConnectionHandler handles a new connection after it has been created
     * @param socketFactory            responsible for creating new sockets
     */
    public PeerConnectionServer(final ThreadManager threadManager, int port, InboundConnectionHandler inboundConnectionHandler, SocketFactory socketFactory, int maxThreads) {
        this.port = port;
        this.newConnectionHandler = inboundConnectionHandler;
        this.socketFactory = socketFactory;
        this.incomingConnPool = new ThreadPoolExecutor(0, maxThreads, 60L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>(), new ThreadConfiguration(threadManager).setThreadName("peer_sync_server").buildFactory(), new ThreadPoolExecutor.CallerRunsPolicy());
    }

    @Override
    public void run() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * listens for incoming connections until interrupted or socket is closed
     */
    private void listen(final ServerSocket serverSocket) throws InterruptedException {
        // Handle incoming connections
        while (!serverSocket.isClosed()) {
            try {
                // listen, waiting until someone connects
                final Socket clientSocket = serverSocket.accept();
                incomingConnPool.submit(() -> newConnectionHandler.handle(clientSocket));
            } catch (final SocketTimeoutException expectedWithNonZeroSOTimeout) {
                // A timeout is expected, so we won't log it
                if (Thread.currentThread().isInterrupted()) {
                    // since accept() cannot be interrupted, we check the interrupted status on a timeout and throw
                    throw new InterruptedException();
                }
            } catch (final RuntimeException | IOException e) {
                logger.error(EXCEPTION.getMarker(), "SyncServer serverSocket.accept() error", e);
            }
        }
    }

    public void replacePeers(List<PeerInfo> peers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
