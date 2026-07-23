// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming.config;

import com.hedera.node.internal.network.HelidonGrpcConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import io.helidon.webclient.grpc.GrpcClientProtocolConfig;
import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

/**
 * Proxy configuration for Helidon gRPC client.
 */
public class BlockNodeHelidonGrpcConfiguration {

    /**
     * Default "empty" configuration.
     */
    public static final BlockNodeHelidonGrpcConfiguration DEFAULT = newBuilder().build();

    private final Boolean abortPollTimeExpired;

    private final Duration heartbeatPeriod;

    private final Integer initialBufferSize;

    private final String name;

    private final Duration pollWaitTime;

    private BlockNodeHelidonGrpcConfiguration(final Builder builder) {
        abortPollTimeExpired = builder.abortPollTimeExpired;
        heartbeatPeriod = builder.heartbeatPeriod;
        initialBufferSize = builder.initialBufferSize;
        name = builder.name;
        pollWaitTime = builder.pollWaitTime;
    }

    @NonNull
    public Optional<Boolean> abortPollTimeExpired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Duration> heartbeatPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Integer> initialBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<String> name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Duration> pollWaitTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public GrpcClientProtocolConfig toGrpcClientProtocolConfig() {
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
    public static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BlockNodeHelidonGrpcConfiguration from(@Nullable final HelidonGrpcConfig grpcConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private Boolean abortPollTimeExpired;

        private Duration heartbeatPeriod;

        private Integer initialBufferSize;

        private String name;

        private Duration pollWaitTime;

        private Builder() {
            // no-op
        }

        @NonNull
        public Builder abortPollTimeExpired(@Nullable final Boolean abortPollTimeExpired) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder heartbeatPeriod(@Nullable final Duration heartbeatPeriod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder initialBufferSize(@Nullable final Integer initialBufferSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder name(@Nullable final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder pollWaitTime(@Nullable final Duration pollWaitTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockNodeHelidonGrpcConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
