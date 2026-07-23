// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming.config;

import static java.util.Objects.requireNonNull;
import com.hedera.node.internal.network.BlockNodeConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * Configuration for a single block node.
 */
public class BlockNodeConfiguration {

    /**
     * Default message soft limit size - in bytes: 2 MB.
     */
    // 2 MB
    public static final long DEFAULT_MESSAGE_SOFT_LIMIT_BYTES = 2L * 1024 * 1024;

    /**
     * The streaming endpoint associated with this block node.
     */
    private final BlockNodeEndpoint streamingEndpoint;

    /**
     * The service endpoint associated with this block node.
     */
    private final BlockNodeEndpoint serviceEndpoint;

    /**
     * Priority of the block node.
     */
    private final int priority;

    /**
     * Message size soft limit (in bytes). This size represents the max size of a typical request.
     */
    private final long messageSizeSoftLimitBytes;

    /**
     * Message size hard limit (in bytes). This size represents the max size a single request may "burst" up to when
     * very large block items need to be sent that exceed the soft limit size.
     */
    private final long messageSizeHardLimitBytes;

    /**
     * Custom Helidon client HTTP/2 configuration.
     */
    private final BlockNodeHelidonHttpConfiguration clientHttpConfig;

    /**
     * Custom Helidon client gRPC configuration.
     */
    private final BlockNodeHelidonGrpcConfiguration clientGrpcConfig;

    private BlockNodeConfiguration(final Builder builder) {
        requireNonNull(builder.address, "Address must be specified");
        clientHttpConfig = requireNonNull(builder.clientHttpConfig, "Client HTTP config must be specified");
        clientGrpcConfig = requireNonNull(builder.clientGrpcConfig, "Client gRPC config must be specified");
        // default the service port to the streaming port
        final int servicePort = builder.servicePort == -1 ? builder.streamingPort : builder.servicePort;
        priority = builder.priority;
        messageSizeSoftLimitBytes = builder.messageSizeSoftLimitBytes;
        messageSizeHardLimitBytes = builder.messageSizeHardLimitBytes;
        if (builder.address.isBlank()) {
            throw new IllegalArgumentException("Address must not be empty");
        }
        if (builder.streamingPort < 1) {
            throw new IllegalArgumentException("Streaming port must be greater than or equal to 1");
        }
        if (servicePort < 1) {
            throw new IllegalArgumentException("Service port must be greater than or equal to 1");
        }
        if (priority < 0) {
            throw new IllegalArgumentException("Priority must be greater than or equal to 0");
        }
        if (messageSizeSoftLimitBytes <= 0) {
            throw new IllegalArgumentException("Message size soft limit must be greater than 0");
        }
        if (messageSizeHardLimitBytes < messageSizeSoftLimitBytes) {
            throw new IllegalArgumentException("Message size hard limit (" + messageSizeHardLimitBytes + ") must be greater than or equal to soft limit size (" + messageSizeSoftLimitBytes + ")");
        }
        streamingEndpoint = new BlockNodeEndpoint(builder.address, builder.streamingPort);
        serviceEndpoint = new BlockNodeEndpoint(builder.address, servicePort);
    }

    @NonNull
    public BlockNodeEndpoint streamingEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockNodeEndpoint serviceEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int streamingPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int servicePort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int priority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long messageSizeSoftLimitBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long messageSizeHardLimitBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockNodeHelidonHttpConfiguration clientHttpConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockNodeHelidonGrpcConfiguration clientGrpcConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BlockNodeConfiguration from(@NonNull final BlockNodeConfig config, final long defaultHardLimitBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private String address;

        private int streamingPort;

        private int servicePort = -1;

        private int priority;

        private long messageSizeSoftLimitBytes;

        private long messageSizeHardLimitBytes;

        private BlockNodeHelidonGrpcConfiguration clientGrpcConfig;

        private BlockNodeHelidonHttpConfiguration clientHttpConfig;

        private Builder() {
            // no-op
        }

        @NonNull
        public Builder address(final String address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder streamingPort(final int streamingPort) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder servicePort(final int servicePort) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder priority(final int priority) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder messageSizeSoftLimitBytes(final long messageSizeSoftLimitBytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder messageSizeHardLimitBytes(final long messageSizeHardLimitBytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder clientHttpConfig(@NonNull final BlockNodeHelidonHttpConfiguration clientHttpConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder clientGrpcConfig(@NonNull final BlockNodeHelidonGrpcConfiguration clientGrpcConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockNodeConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
