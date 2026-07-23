// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.throttles;

import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import static com.swirlds.base.units.UnitConstants.SECONDS_TO_NANOSECONDS;

/**
 * Responsible for throttling transaction by given limit units. Uses a {@link DiscreteLeakyBucket} under the
 * hood. Calculates the amount of capacity that should be leaked from the bucket based on the amount of
 * elapsed nanoseconds since the last time {@link LeakyBucketThrottle#allow(long, long)} was
 * called.
 * This class also alternatively handles burst capabilities where multiple seconds can share capacity.
 */
public class LeakyBucketThrottle {

    private static final long TIME_TO_EMPTY = SECONDS_TO_NANOSECONDS;

    public static final int DEFAULT_BURST_SECONDS = 1;

    private final DiscreteLeakyBucket bucket;

    private long lastAllowedUnits = 0L;

    private final int burstSeconds;

    /**
     * Creates an instance of the throttle with the specified capacity.
     *
     * @param capacity - the capacity for the throttle
     */
    public LeakyBucketThrottle(final long capacity) {
        this(capacity, DEFAULT_BURST_SECONDS);
    }

    public LeakyBucketThrottle(final long capacity, final int burstSeconds) {
        validateCapacityForRequested(capacity, burstSeconds);
        this.burstSeconds = burstSeconds;
        this.bucket = DiscreteLeakyBucket.ofFixedCapacity(capacity * burstSeconds);
    }

    private void validateCapacityForRequested(final long capacity, final int burstSeconds) {
        if (productWouldOverflow(capacity, burstSeconds)) {
            throw new IllegalArgumentException("Base bucket capacity calculation outside numeric range");
        }
    }

    public boolean allow(final long txLimit, final long elapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void leakFor(final long elapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long capacityFree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double percentUsed(final long givenElapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long capacityFree(final long givenElapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long capacityUsed(final long givenElapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double instantaneousPercentUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long freeToUsedRatio() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void resetLastAllowedUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reclaimLastAllowedUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DiscreteLeakyBucket bucket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long effectiveLeak(final long elapsedNanos) {
        if (elapsedNanos >= TIME_TO_EMPTY) {
            return bucket.brimfulCapacity();
        } else {
            return productWouldOverflow(elapsedNanos, bucket.brimfulCapacity()) ? Long.MAX_VALUE / TIME_TO_EMPTY : elapsedNanos * bucket.brimfulCapacity() / burstSeconds / TIME_TO_EMPTY;
        }
    }
}
