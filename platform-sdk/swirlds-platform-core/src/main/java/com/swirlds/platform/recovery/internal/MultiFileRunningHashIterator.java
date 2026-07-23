// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.recovery.internal;

import java.io.IOException;
import java.util.Objects;
import org.hiero.consensus.event.stream.RunningHashCalculatorForStream;
import org.hiero.consensus.io.IOIterator;
import org.hiero.consensus.model.event.CesEvent;

/**
 * A wrapper around {@link EventStreamMultiFileIterator}
 * that computes a running hash of the iterated events.
 */
public class MultiFileRunningHashIterator implements IOIterator<CesEvent> {

    private final EventStreamMultiFileIterator iterator;

    private final RunningHashCalculatorForStream<CesEvent> runningHashCalculator;

    /**
     * @param iterator
     * 		the iterator that reads event stream files
     * @throws NullPointerException in case {@code iterator} parameter is {@code null}
     */
    public MultiFileRunningHashIterator(final EventStreamMultiFileIterator iterator) {
        this.iterator = Objects.requireNonNull(iterator, "iterator must not be null");
        this.runningHashCalculator = new RunningHashCalculatorForStream<>();
        runningHashCalculator.setRunningHash(iterator.getStartHash());
        for (final CesEvent skippedEvent : iterator.getSkippedEvents()) {
            runningHashCalculator.addObject(skippedEvent);
        }
    }

    @Override
    public boolean hasNext() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CesEvent next() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CesEvent peek() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBytesRead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDamagedFileCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
