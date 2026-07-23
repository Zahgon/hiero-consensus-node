// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.grpc.impl.netty;

import static java.util.Objects.requireNonNull;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import edu.umd.cs.findbugs.annotations.NonNull;
import io.grpc.MethodDescriptor;
import java.io.InputStream;
import java.nio.ByteBuffer;

/**
 * A thread-safe implementation of a gRPC marshaller which does nothing but pass through byte arrays as {@link
 * BufferedData}s. A single implementation of this class is designed to be used by multiple threads,
 * including by multiple app instances within a single JVM!
 */
/*@ThreadSafe*/
final class DataBufferMarshaller implements MethodDescriptor.Marshaller<BufferedData> {

    private final int bufferCapacity;

    private final int tooBigMessageSize;

    /**
     * Per-thread shared ByteBuffer for reading. We store these in a thread local, because we do not
     * have control over the thread pool used by the underlying gRPC server.
     */
    @SuppressWarnings(// looks like a false positive ("ThreadLocal" variables should be cleaned up when no longer
    "java:S5164")
    private static final ThreadLocal<BufferedData> // the application
    BUFFER_THREAD_LOCAL = new ThreadLocal<>();

    /**
     * Constructs a new {@link DataBufferMarshaller}. Only called by {@link GrpcServiceBuilder}.
     */
    DataBufferMarshaller(final int bufferCapacity, final int maxMessageSize) {
        if (bufferCapacity < maxMessageSize) {
            throw new IllegalArgumentException("Buffer capacity must be greater than or equal to the maximum message size.");
        }
        this.bufferCapacity = bufferCapacity + 1;
        this.tooBigMessageSize = maxMessageSize + 1;
    }

    @Override
    @NonNull
    public InputStream stream(@NonNull final BufferedData buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public BufferedData parse(@NonNull final InputStream stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
