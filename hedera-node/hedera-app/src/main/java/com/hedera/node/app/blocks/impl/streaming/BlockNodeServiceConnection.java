// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.blocks.impl.streaming.ConnectionId.ConnectionType;
import com.hedera.node.app.blocks.impl.streaming.config.BlockNodeConfiguration;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockNodeConnectionConfig;
import com.hedera.pbj.runtime.grpc.GrpcException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.block.api.BlockNodeServiceInterface.BlockNodeServiceClient;
import org.hiero.block.api.ServerStatusRequest;
import org.hiero.block.api.ServerStatusResponse;

/**
 * Connection that can be used to query the Block Node Service API (e.g. to retrieve server status).
 */
public class BlockNodeServiceConnection extends AbstractBlockNodeConnection {

    private static final Logger logger = LogManager.getLogger(BlockNodeServiceConnection.class);

    /**
     * Counter used to create unique IDs for each client created.
     */
    private static final AtomicLong clientCtr = new AtomicLong(0);

    /**
     * Holder that contains the client ID and the client instance.
     *
     * @param clientId unique ID of the client
     * @param client the client instance
     */
    record ServiceClientHolder(long clientId, BlockNodeServiceClient client) {
    }

    /**
     * Atomic reference that contains the active client.
     */
    private final AtomicReference<ServiceClientHolder> clientRef = new AtomicReference<>();

    /**
     * Executor used to perform blocking I/O async tasks such as retrieving the block node status.
     */
    private final ExecutorService blockingIoExecutor;

    /**
     * Factory to create Block Node clients.
     */
    private final BlockNodeClientFactory clientFactory;

    /**
     * Create a new instance.
     *
     * @param configProvider the configuration provider to use
     * @param nodeConfig the block node configuration to use for this connection
     * @param blockingIoExecutor the executor service to use for executing blocking I/O tasks
     * @param clientFactory the factory to use for creating clients to the block node
     * @param nodeId the id of the node owning this connection
     */
    public BlockNodeServiceConnection(@NonNull final ConfigProvider configProvider, @NonNull final BlockNodeConfiguration nodeConfig, @NonNull final ExecutorService blockingIoExecutor, @NonNull final BlockNodeClientFactory clientFactory, final long nodeId) {
        super(ConnectionType.SERVER_STATUS, nodeConfig, configProvider, nodeId);
        this.blockingIoExecutor = requireNonNull(blockingIoExecutor, "Blocking I/O executor is required");
        this.clientFactory = requireNonNull(clientFactory, "client factory is required");
    }

    @Override
    void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Task used to create a Block Node service client for this connection.
     */
    class CreateClientTask implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Silently close specified client. This is used for cases where another thread has won initializing the client
         * to use for this connection, and thus we want to close the client created by the losing thread. Any errors
         * that result from closing the client will be suppressed.
         *
         * @param holder the client to close
         */
        private void closeSilently(@NonNull final ServiceClientHolder holder) {
            logger.debug("{} Silently closing client (clientId: {})", BlockNodeServiceConnection.this, holder.clientId);
            try {
                final Future<?> future = blockingIoExecutor.submit(new CloseClientTask(holder));
                future.get(bncConfig().pipelineOperationTimeout().toMillis(), TimeUnit.MILLISECONDS);
            } catch (final Exception e) {
                logger.debug("{} Attempted to close a client (clientId: {}), but it failed; ignoring failure", BlockNodeServiceConnection.this, holder.clientId, e);
            }
        }
    }

    /**
     * Task to close a specific client.
     */
    class CloseClientTask implements Runnable {

        /**
         * The client to close
         */
        private final ServiceClientHolder clientHolder;

        CloseClientTask(@NonNull final ServiceClientHolder clientHolder) {
            this.clientHolder = requireNonNull(clientHolder, "client is required");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public BlockNodeStatus getBlockNodeStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Task to get the server status.
     */
    class GetBlockNodeStatusTask implements Callable<ServerStatusResponse> {

        /**
         * The client to use
         */
        private final BlockNodeServiceClient client;

        private final String correlationId;

        GetBlockNodeStatusTask(@NonNull final BlockNodeServiceClient client) {
            this.client = requireNonNull(client, "client is required");
            this.correlationId = connectionId().toString();
        }

        @Override
        public ServerStatusResponse call() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
