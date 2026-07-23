// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.throttle;

import static com.swirlds.base.units.UnitConstants.SECONDS_TO_NANOSECONDS;
import static org.hiero.base.CompareTo.isGreaterThanOrEqualTo;
import com.swirlds.base.time.Time;
import java.time.Duration;
import java.time.Instant;

/**
 * <p>
 * A simple utility designed to limit the frequency of an event, e.g. making sure a particular log message isn't written
 * too often.
 * </p>
 *
 * <p>
 * This object is not thread safe. This object was designed for simplicity and ease of use. This object may not be
 * suitable for code pathways with extremely high performance requirements.
 * </p>
 */
public class RateLimiter {

    /**
     * The minimum amount of time that must pass before this operation may happen another time.
     */
    private final Duration minimumPeriod;

    /**
     * The time when this rate limiter last allowed an operation to happen.
     */
    private Instant lastOperation = Instant.EPOCH;

    /**
     * The number of requests that have been denied since the last successful operation.
     */
    private long deniedRequests;

    /**
     * Provides a view of the current time.
     */
    private final Time time;

    /**
     * Create a new rate limiter.
     *
     * @param time          provides the current time
     * @param minimumPeriod the minimum time that must pass between operations
     */
    public RateLimiter(final Time time, final Duration minimumPeriod) {
        this.time = time;
        this.minimumPeriod = minimumPeriod;
    }

    /**
     * Create a new rate limiter.
     *
     * @param time         provides the current time
     * @param maxFrequency the maximum frequency of the operation, in hz
     */
    public RateLimiter(final Time time, final double maxFrequency) {
        this(time, Duration.ofNanos((long) (1.0 / maxFrequency * SECONDS_TO_NANOSECONDS)));
    }

    public boolean requestAndTrigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean request() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trigger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDeniedRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
