// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.grpc.impl.usage;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import io.grpc.MethodDescriptor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Record that represents an RPC endpoint.
 *
 * @param serviceName the service name associated with the endpoint
 * @param methodName the method name associated with the endpoint
 */
public record RpcEndpointName(@NonNull String serviceName, @NonNull String methodName) {

    private static final String UNKNOWN = "Unknown";

    /**
     * Cache used to hold mappings between long-form RPC names to formatted service and method names.
     * <p>For example, a mapping may be:
     * {@code "proto.MyService/commitTransaction" -> RpcName("MyService", "CommitTransaction")}
     */
    private static final ConcurrentMap<String, RpcEndpointName> rpcNameCache = new ConcurrentHashMap<>(100);

    public RpcEndpointName {
        requireNonNull(serviceName, "serviceName is required");
        requireNonNull(methodName, "methodName is required");
    }

    @NonNull
    public static RpcEndpointName from(@NonNull final MethodDescriptor<?, ?> descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
