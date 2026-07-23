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
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Base implementation for a connection to a block node.
 */
public abstract class AbstractBlockNodeConnection implements AutoCloseable {

    private static final Logger logger = LogManager.getLogger(AbstractBlockNodeConnection.class);

    /**
     * The block node configuration.
     */
    private final BlockNodeConfiguration configuration;

    /**
     * The unique (for the life of the JVM) connection identifier.
     */
    private final ConnectionId connectionId;

    /**
     * Mechanism to retrieve configuration data.
     */
    private final ConfigProvider configProvider;

    /**
     * The current state of this connection.
     */
    private final AtomicReference<ConnectionState> stateRef;

    /**
     * The type of connection this instance represents.
     */
    private final ConnectionType type;

    /**
     * The timestamp of when this connection was created.
     */
    private final Instant createTimestamp;

    /**
     * The timestamp of when this connection became active - else null if it hasn't transitioned to active.
     */
    private final AtomicReference<Instant> activeTimestampRef = new AtomicReference<>();

    /**
     * The timestamp of when this connection became closed - else null if it hasn't transitioned to closed.
     */
    private final AtomicReference<Instant> closeTimestampRef = new AtomicReference<>();

    /**
     * The reason why the connection was closed - else null if the connection wasn't closed or no reason was provided.
     */
    private final AtomicReference<CloseReason> closeReasonRef = new AtomicReference<>();

    /**
     * An integer representation of the IP address.
     */
    private volatile long ipAsInteger = -1;

    /**
     * Flag indicating whether resolving the IP address failed and whether it was the first time encountering the issue.
     * This is mainly used as a control mechanism to ensure we only log the resolution failure once, instead of every
     * time the method to retrieve the IP fails.
     */
    private volatile boolean isInitialIpError = true;

    /**
     * Initialize this connection.
     *
     * @param type the type of connection being created
     * @param configuration the block node configuration associated with this connection
     * @param configProvider the {@link ConfigProvider} that can be used to retrieve configuration data
     * @param nodeId the consensus node ID to include in correlation IDs
     */
    AbstractBlockNodeConnection(@NonNull final ConnectionType type, @NonNull final BlockNodeConfiguration configuration, @NonNull final ConfigProvider configProvider, final long nodeId) {
        this.configuration = requireNonNull(configuration, "configuration is required");
        this.configProvider = requireNonNull(configProvider, "configProvider is required");
        this.type = requireNonNull(type, "type is required");
        connectionId = ConnectionId.newConnectionId(nodeId, type);
        stateRef = new AtomicReference<>(ConnectionState.UNINITIALIZED);
        createTimestamp = Instant.now();
    }

    @NonNull
    final BlockNodeConnectionConfig bncConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final long ipV4AddressAsInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    final ConnectionId connectionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    final String blockRequestCorrelationId(final long blockNumber, final int blockRequestNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    final String buildRequestCorrelationId(final long connectionRequestNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    final String buildRequestCorrelationId(final long connectionRequestNumber, final long blockNumber, final int blockRequestNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    final String connectionContext(@Nullable final String correlationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void updateConnectionState(@NonNull final ConnectionState newState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final boolean updateConnectionState(@Nullable final ConnectionState expectedState, @NonNull final ConnectionState newState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    final Instant createTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    final Instant activeTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    final Instant closeTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void setCloseReason(@NonNull final CloseReason closeReason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    final CloseReason closeReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void onActiveStateTransition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void onTerminalStateTransition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initialize this connection by creating the underlying client/socket to a block node. If successful, this
     * connection should have its state updated to READY.
     */
    abstract void initialize();

    /**
     * Closes this connection. The connection should transition to a CLOSING state upon entering this method and then
     * at the conclusion of this method (either successful or failed) the state should transition to CLOSED.
     */
    public abstract void close();

    @NonNull
    final ConfigProvider configProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public final ConnectionState currentState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public final BlockNodeConfiguration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GrpcException findGrpcException(final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
