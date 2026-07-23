// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io.counting;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.OutputStream;
import org.hiero.consensus.io.counting.internal.FastByteCounter;
import org.hiero.consensus.io.counting.internal.ModifiableByteCounter;
import org.hiero.consensus.io.counting.internal.ThreadSafeByteCounter;

/**
 * An {@link OutputStream} that counts the number of bytes written to it. The count can be retrieved
 * at any time using the {@link #byteCounter()} method.
 */
public class CountingOutputStream extends OutputStream {

    private final OutputStream outputStream;

    private final ModifiableByteCounter countingResult;

    /**
     * Constructs a {@code CountingOutputStream}
     *
     * @param outputStream the base {@link OutputStream}
     * @param counterType the {@link CounterType}
     */
    public CountingOutputStream(@NonNull final OutputStream outputStream, @NonNull final CounterType counterType) {
        this.outputStream = requireNonNull(outputStream);
        this.countingResult = counterType == CounterType.THREAD_SAFE ? new ThreadSafeByteCounter() : new FastByteCounter();
    }

    @NonNull
    public ByteCounter byteCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(final int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(@NonNull final byte[] bytes, final int offset, final int length) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
