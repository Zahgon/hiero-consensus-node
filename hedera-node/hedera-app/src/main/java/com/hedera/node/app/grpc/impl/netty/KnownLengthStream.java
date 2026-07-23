// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.grpc.impl.netty;

import static java.util.Objects.requireNonNull;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import edu.umd.cs.findbugs.annotations.NonNull;
import io.grpc.Drainable;
import io.grpc.KnownLength;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * An {@link InputStream} that implements {@link KnownLength} which allows the gRPC server to do
 * some smarter things when returning responses to clients. This stream is backed by a {@link
 * BufferedData}, with optimal implementations for the InputStream methods.
 */
final class KnownLengthStream extends InputStream implements KnownLength, Drainable {

    private final BufferedData buf;

    public KnownLengthStream(final BufferedData buf) {
        this.buf = requireNonNull(buf);
    }

    @Override
    public int read() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(@NonNull final byte[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(@NonNull final byte[] b, final int off, final int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(final long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int available() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int drainTo(OutputStream outputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
