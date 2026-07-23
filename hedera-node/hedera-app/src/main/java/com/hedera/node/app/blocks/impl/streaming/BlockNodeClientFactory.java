// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.blocks.impl.streaming.config.BlockNodeConfiguration;
import com.hedera.pbj.grpc.client.helidon.PbjGrpcClient;
import com.hedera.pbj.grpc.client.helidon.PbjGrpcClientConfig;
import com.hedera.pbj.runtime.grpc.ServiceInterface;
import com.hedera.pbj.runtime.grpc.ServiceInterface.RequestOptions;
import edu.umd.cs.findbugs.annotations.NonNull;
import io.helidon.common.tls.Tls;
import io.helidon.webclient.api.WebClient;
import io.helidon.webclient.spi.ProtocolConfig;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import org.hiero.block.api.BlockNodeServiceInterface.BlockNodeServiceClient;
import org.hiero.block.api.BlockStreamPublishServiceInterface.BlockStreamPublishServiceClient;

/**
 * Factory class to create instances of {@link BlockStreamPublishServiceClient} or {@link org.hiero.block.api.BlockNodeServiceInterface.BlockNodeServiceClient} for communicating with block nodes.
 * This factory is necessary to test clients to mock the creation of the gRPC client. PBJ will create the underlying
 * connections in the constructor and there is no way to mock that.
 */
public class BlockNodeClientFactory {

    public static final String CORRELATION_ID_HEADER = "hiero-correlation-id";

    private static class DefaultRequestOptions implements ServiceInterface.RequestOptions {

        private final Map<String, String> metadata;

        private DefaultRequestOptions(@NonNull final Map<String, String> metadata) {
            this.metadata = requireNonNull(metadata);
        }

        @Override
        @NonNull
        public Optional<String> authority() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public String contentType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public Map<String, String> metadata() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private enum ClientType {

        STREAMING, SERVICE
    }

    /**
     * Create a new PBJ gRPC client using the specified configuration.
     *
     * @param config the block node configuration to use
     * @param timeout the timeout to use
     * @return a new {@link PbjGrpcClient} instance
     */
    private PbjGrpcClient buildPbjClient(@NonNull final ClientType clientType, @NonNull final BlockNodeConfiguration config, @NonNull final Duration timeout) {
        requireNonNull(config, "config is required");
        requireNonNull(timeout, "timeout is required");
        requireNonNull(clientType, "client type is required");
        final Tls tls = Tls.builder().enabled(false).build();
        final PbjGrpcClientConfig pbjConfig = new PbjGrpcClientConfig(timeout, tls, Optional.of(""), "application/grpc");
        final ProtocolConfig httpConfig = config.clientHttpConfig().toHttp2ClientProtocolConfig();
        final ProtocolConfig grpcConfig = config.clientGrpcConfig().toGrpcClientProtocolConfig();
        final int port = switch(clientType) {
            case STREAMING ->
                config.streamingPort();
            case SERVICE ->
                config.servicePort();
        };
        final WebClient webClient = WebClient.builder().baseUri("http://" + config.address() + ":" + port).tls(tls).addProtocolConfig(httpConfig).addProtocolConfig(grpcConfig).connectTimeout(timeout).build();
        return new PbjGrpcClient(webClient, pbjConfig);
    }

    public BlockStreamPublishServiceClient createStreamingClient(@NonNull final BlockNodeConfiguration config, @NonNull final Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockStreamPublishServiceClient createStreamingClient(@NonNull final BlockNodeConfiguration config, @NonNull final Duration timeout, final String connectionCorrelationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockNodeServiceClient createServiceClient(@NonNull final BlockNodeConfiguration config, @NonNull final Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockNodeServiceClient createServiceClient(@NonNull final BlockNodeConfiguration config, @NonNull final Duration timeout, final String connectionCorrelationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ServiceInterface.RequestOptions requestOptionsForCorrelationId(final String correlationId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
