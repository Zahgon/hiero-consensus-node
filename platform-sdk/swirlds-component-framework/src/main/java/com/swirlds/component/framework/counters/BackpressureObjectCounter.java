// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.counters;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinPool.ManagedBlocker;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLong;

/**
 * A utility for counting the number of objects in various parts of the pipeline. Will apply backpressure if the number
 * of objects exceeds a specified capacity.
 * <p>
 * In order to achieve higher performance in high contention environments, this class allows the count returned by
 * {@link #getCount()} to temporarily exceed the capacity even if {@link #forceOnRamp()} is not used. This doesn't allow
 * objects to be on-ramped in excess of the capacity, but it may add some slight fuzziness to the count.
 */
public class BackpressureObjectCounter extends ObjectCounter {

    private final String name;

    private final AtomicLong count = new AtomicLong(0);

    private final long capacity;

    /**
     * The amount of time to sleep while waiting for capacity to become available, or 0 to not sleep.
     */
    private final long sleepNanos;

    /**
     * When waiting for the count to reach zero, this object is used to efficiently sleep on the fork join pool.
     */
    private final ManagedBlocker waitUntilEmptyBlocker;

    /**
     * Constructor.
     *
     * @param name          the name of the object counter, used creating more informative exceptions
     * @param capacity      the maximum number of objects that can be in the part of the system that this object is
     *                      being used to monitor before backpressure is applied
     * @param sleepDuration when a method needs to block, the duration to sleep while blocking
     */
    public BackpressureObjectCounter(@NonNull final String name, final long capacity, @NonNull final Duration sleepDuration) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
        this.sleepNanos = sleepDuration.toNanos();
        waitUntilEmptyBlocker = new EmptyBlocker(count, sleepNanos);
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
