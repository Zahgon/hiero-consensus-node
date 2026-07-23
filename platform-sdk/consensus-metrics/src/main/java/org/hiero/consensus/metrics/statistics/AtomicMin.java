// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

import java.util.concurrent.atomic.AtomicLong;

/**
 * A minimum value that is updated atomically and is thread safe
 */
public class AtomicMin {

    private final AtomicLong min;

    /**
     * the value to return before any values update the min
     */
    private final long uninitializedValue;

    public AtomicMin(final long uninitializedValue) {
        this.uninitializedValue = uninitializedValue;
        min = new AtomicLong(uninitializedValue);
    }

    public AtomicMin() {
        this(Long.MAX_VALUE);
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
