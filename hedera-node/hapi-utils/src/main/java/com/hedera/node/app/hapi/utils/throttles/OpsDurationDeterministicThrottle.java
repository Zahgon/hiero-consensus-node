// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.throttles;

import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import static com.hedera.node.app.hapi.utils.throttles.DeterministicThrottle.nanosBetween;
import static com.swirlds.base.units.UnitConstants.SECONDS_TO_NANOSECONDS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.throttles.ThrottleUsageSnapshot;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;

/**
 * Main class responsible for throttling the transactions by "ops duration".
 * Keeps track of the instance the last decision was made and calculates the time elapsed since then.
 * It uses a {@link DiscreteLeakyBucket} underneath of a specified nominal capacity and a brimful capacity of Long.MAX_VALUE.
 */
public class OpsDurationDeterministicThrottle implements CongestibleThrottle {

    private final String throttleName;

    private final long capacityFreedPerSecond;

    private final DiscreteLeakyBucket bucket;

    private Instant lastDecisionTime;

    public OpsDurationDeterministicThrottle(final String name, final long nominalCapacity, final long capacityFreedPerSecond) {
        this.throttleName = name;
        this.capacityFreedPerSecond = capacityFreedPerSecond;
        this.bucket = DiscreteLeakyBucket.ofNominalAndBrimfulCapacity(nominalCapacity, Long.MAX_VALUE);
    }

    public void useCapacity(@NonNull final Instant now, final long unitsToConsume) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long capacityFree(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long capacityUsed(final long givenElapsedNanos) {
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

    public ThrottleUsageSnapshot usageSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUsageTo(@NonNull final ThrottleUsageSnapshot usageSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long effectiveLeak(final long elapsedNanos) {
        return productWouldOverflow(elapsedNanos, capacityFreedPerSecond) ? Long.MAX_VALUE / SECONDS_TO_NANOSECONDS : elapsedNanos * capacityFreedPerSecond / SECONDS_TO_NANOSECONDS;
    }
}
