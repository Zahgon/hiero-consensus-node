// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io.counting;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.InputStream;
import org.hiero.consensus.io.counting.internal.FastByteCounter;
import org.hiero.consensus.io.counting.internal.ModifiableByteCounter;
import org.hiero.consensus.io.counting.internal.ThreadSafeByteCounter;

/**
 * An {@link InputStream} that counts the number of bytes read from it. The count can be retrieved
 * at any time using the {@link #byteCounter()} method.
 */
public class CountingInputStream extends InputStream {

    private final InputStream inputStream;

    private final ModifiableByteCounter countingResult;

    /**
     * Constructs a {@code CountingInputStream}
     *
     * @param inputStream the base {@link InputStream}
     * @param counterType the {@link CounterType}
     */
    public CountingInputStream(@NonNull final InputStream inputStream, @NonNull final CounterType counterType) {
        this.inputStream = requireNonNull(inputStream);
        this.countingResult = counterType == CounterType.THREAD_SAFE ? new ThreadSafeByteCounter() : new FastByteCounter();
    }

    @NonNull
    public ByteCounter byteCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(@NonNull final byte[] bytes, final int offset, final int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public byte[] readNBytes(final int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readNBytes(@NonNull final byte[] bytes, final int offset, final int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(final long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void skipNBytes(final long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int available() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mark(final int readLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean markSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
