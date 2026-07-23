// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming.config;

import com.hedera.node.internal.network.HelidonHttpConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import io.helidon.webclient.http2.Http2ClientProtocolConfig;
import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

/**
 * Proxy configuration for Helidon HTTP/2 client.
 */
public class BlockNodeHelidonHttpConfiguration {

    /**
     * Default "empty" configuration.
     */
    public static final BlockNodeHelidonHttpConfiguration DEFAULT = newBuilder().build();

    private final Duration flowControlBlockTimeout;

    private final Integer initialWindowSize;

    private final Integer maxFrameSize;

    private final Long maxHeaderListSize;

    private final String name;

    private final Boolean ping;

    private final Duration pingTimeout;

    private final Boolean priorKnowledge;

    private BlockNodeHelidonHttpConfiguration(final Builder builder) {
        flowControlBlockTimeout = builder.flowControlBlockTimeout;
        initialWindowSize = builder.initialWindowSize;
        maxFrameSize = builder.maxFrameSize;
        maxHeaderListSize = builder.maxHeaderListSize;
        name = builder.name;
        ping = builder.ping;
        pingTimeout = builder.pingTimeout;
        priorKnowledge = builder.priorKnowledge;
    }

    @NonNull
    public Optional<Duration> flowControlBlockTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Integer> initialWindowSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Integer> maxFrameSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Long> maxHeaderListSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<String> name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Boolean> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Duration> pingTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<Boolean> priorKnowledge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Http2ClientProtocolConfig toHttp2ClientProtocolConfig() {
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
    public static BlockNodeHelidonHttpConfiguration from(@Nullable final HelidonHttpConfig httpConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder newBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private Duration flowControlBlockTimeout;

        private Integer initialWindowSize;

        private Integer maxFrameSize;

        private Long maxHeaderListSize;

        private String name;

        private Boolean ping;

        private Duration pingTimeout;

        private Boolean priorKnowledge;

        private Builder() {
            // no-op
        }

        @NonNull
        public Builder flowControlBlockTimeout(@Nullable final Duration flowControlBlockTimeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder initialWindowSize(@Nullable final Integer initialWindowSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder maxFrameSize(@Nullable final Integer maxFrameSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder maxHeaderListSize(@Nullable final Long maxHeaderListSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder name(@Nullable final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder ping(@Nullable final Boolean ping) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder pingTimeout(@Nullable final Duration pingTimeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder priorKnowledge(@Nullable final Boolean priorKnowledge) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockNodeHelidonHttpConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
