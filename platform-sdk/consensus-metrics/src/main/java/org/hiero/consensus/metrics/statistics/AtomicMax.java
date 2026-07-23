// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

import java.util.concurrent.atomic.AtomicLong;

/**
 * A maximum value that is updated atomically and is thread safe
 */
public class AtomicMax {

    /**
     * default value to return if max is not initialized
     */
    private static final long DEFAULT_UNINITIALIZED = 0;

    private final AtomicLong max;

    /**
     * the value to return before any values update the max
     */
    private final long uninitializedValue;

    public AtomicMax(final long uninitializedValue) {
        this.uninitializedValue = uninitializedValue;
        max = new AtomicLong(uninitializedValue);
    }

    public AtomicMax() {
        this(DEFAULT_UNINITIALIZED);
    }

    public long get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAndReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
