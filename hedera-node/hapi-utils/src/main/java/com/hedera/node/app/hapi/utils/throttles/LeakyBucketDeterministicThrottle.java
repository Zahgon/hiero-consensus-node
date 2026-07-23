// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.throttles;

import static com.hedera.node.app.hapi.utils.throttles.DeterministicThrottle.nanosBetween;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.throttles.ThrottleUsageSnapshot;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;

/**
 * Main class responsible for throttling transactions by gasLimit. Keeps track of the instance the
 * last decision was made and calculates the time elapsed since then.
 * Uses a {@link LeakyBucketThrottle} under the hood. This is similar to {@link DeterministicThrottle},
 * but for scalar limits like gas/bytes:
 */
public class LeakyBucketDeterministicThrottle implements CongestibleThrottle {

    private final String throttleName;

    private final LeakyBucketThrottle delegate;

    private Instant lastDecisionTime;

    /**
     * Creates a new instance of the throttle with capacity - the total amount of gas allowed per
     * sec.
     *
     * @param capacity - the total amount of gas allowed per sec.
     */
    public LeakyBucketDeterministicThrottle(final long capacity, final String name, final int burstSeconds) {
        this.throttleName = name;
        this.delegate = new LeakyBucketThrottle(capacity, burstSeconds);
    }

    public boolean allow(@NonNull final Instant now, final long throttleLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakUntil(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long instantaneousFreeToUsedRatio() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double percentUsed(final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long capacityFree(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double instantaneousPercentUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("java:S125")
    public long mtps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long used() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakUnusedGasPreviouslyReserved(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    LeakyBucketThrottle delegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThrottleUsageSnapshot usageSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUsageTo(@NonNull final ThrottleUsageSnapshot usageSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reclaimLastAllowedUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetLastAllowedUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
