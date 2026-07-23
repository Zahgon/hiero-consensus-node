// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.time;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Objects;

/**
 * A clock that is accurate to the nanosecond, as compared to the standard Java "Instant" clock, which is only
 * accurate to the nearest millisecond.
 */
public final class NanoClock extends Clock {

    private final Clock clock;

    private final long initialNanos;

    private final Instant initialInstant;

    /**
     * Creates a NanoClock for UTC time.
     */
    public NanoClock() {
        this(Clock.systemUTC());
    }

    /**
     * Creates a new NanoClock wrapping a {@code Clock} instance.
     *
     * @param clock clock to use as source for a new NanoClock instance
     * @throws NullPointerException if {@code clock} is {@code null}
     */
    public NanoClock(@NonNull final Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
        this.initialInstant = clock.instant();
        this.initialNanos = getSystemNanos();
    }

    @Override
    @NonNull
    public ZoneId getZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Instant instant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Clock withZone(@NonNull final ZoneId zone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long getSystemNanos() {
        return System.nanoTime();
    }
}
