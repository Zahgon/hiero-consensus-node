// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.counters;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * This object counter combines multiple counters into a single counter. Every time a method on this object is called,
 * the same method is also called on all child counters.
 */
public class MultiObjectCounter extends ObjectCounter {

    private final ObjectCounter[] counters;

    /**
     * Constructor.
     *
     * @param counters one or more counters. The first counter in the array is the primary counter. {@link #getCount()}
     *                 always return the count of the primary counter. When {@link #attemptOnRamp()} is called,
     *                 on-ramping is attempted in the primary counter. If that fails, no other counter is on-ramped. If
     *                 that succeeds then on-ramping is forced in all other counters.
     */
    public MultiObjectCounter(@NonNull final ObjectCounter... counters) {
        this.counters = Objects.requireNonNull(counters);
        if (counters.length == 0) {
            throw new IllegalArgumentException("Must have at least one counter");
        }
    }

    @Override
    public void onRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean attemptOnRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forceOnRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void offRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void waitUntilEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
