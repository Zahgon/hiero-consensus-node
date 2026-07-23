// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.structures;

import com.swirlds.logging.legacy.LogMarker;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Stores a sequence of elements ordered by their index. The index for an element never changes, even when elements are
 * removed. Maintains an ordered sequence even if creation happens out of order. Intentionally tries to handle bad calls
 * without throwing.
 */
public class SequentialRingBuffer<T> {

    private static final Logger logger = LogManager.getLogger(SequentialRingBuffer.class);

    /**
     * the default capacity for elements
     */
    private static final int DEFAULT_CAPACITY = 1000;

    /**
     * a deque of elements
     */
    private final RandomAccessDeque<T> elements;

    /**
     * the minimum index stored
     */
    private long minIndex;

    /**
     * @param startingIndex   the lowest index to store
     * @param initialCapacity the initial capacity for elements, will be automatically adjusted if exceeded
     */
    public SequentialRingBuffer(final long startingIndex, final int initialCapacity) {
        this.elements = new RandomAccessDeque<>(initialCapacity);
        this.minIndex = startingIndex;
    }

    public SequentialRingBuffer(final long startingIndex) {
        this(startingIndex, DEFAULT_CAPACITY);
    }

    public void reset(final long minIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean exists(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(final long index, @Nullable final T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeNewerThan(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeOlderThan(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public T get(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public T getLatest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long minIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long maxIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long nextIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int dequeIndex(final long index) {
        final long dequeIndex = index - minIndex;
        if ((int) dequeIndex != dequeIndex) {
            return 0;
        }
        return (int) dequeIndex;
    }
}
