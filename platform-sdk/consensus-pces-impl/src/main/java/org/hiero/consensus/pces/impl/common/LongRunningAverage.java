// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import static com.swirlds.base.formatting.StringFormattingUtils.formattedList;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <p>
 * Tracks a running average of the last N long values. This class does not "forget" values based on time, it
 * only cares about the last N values regardless of when they were added relative to the clock. It does not
 * do any special weighting, all of the last N values are weighted equally.
 * </p>
 *
 * <p>
 * By design, this class is not thread safe. If thread safety is require then the caller must synchronize.
 * </p>
 */
public class LongRunningAverage {

    private final Deque<Long> values;

    private final int capacity;

    private long runningSum;

    /**
     * Create an object for tracking the running average.
     *
     * @param capacity
     * 		the number of recent values to include in the average
     */
    public LongRunningAverage(final int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be non-zero positive");
        }
        this.values = new ArrayDeque<>(capacity);
        this.capacity = capacity;
    }

    public void add(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAverage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
