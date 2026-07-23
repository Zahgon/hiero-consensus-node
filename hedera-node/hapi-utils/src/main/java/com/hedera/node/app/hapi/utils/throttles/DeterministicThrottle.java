// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.throttles;

import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.throttles.ThrottleUsageSnapshot;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Objects;

/**
 * A throttle with milli-TPS resolution that exists in a deterministic timeline.
 * This wraps BucketThrottle with consensus-time progression + snapshots
 */
public class DeterministicThrottle implements CongestibleThrottle {

    private static final long NANOS_PER_SECOND = 1_000_000_000L;

    @Nullable
    private final String name;

    @Nullable
    private Instant lastDecisionTime;

    private final BucketThrottle delegate;

    public static DeterministicThrottle withTps(final int tps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withTpsNamed(final int tps, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withMtps(final long mtps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withMtpsNamed(final long mtps, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withTpsAndBurstPeriod(final int tps, final int burstPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withTpsAndBurstPeriodNamed(final int tps, final int burstPeriod, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withMtpsAndBurstPeriod(final long mtps, final int burstPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withMtpsAndBurstPeriodNamed(final long mtps, final int burstPeriod, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withTpsAndBurstPeriodMs(final int tps, final long burstPeriodMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withTpsAndBurstPeriodMsNamed(final int tps, final long burstPeriodMs, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withMtpsAndBurstPeriodMs(final long mtps, final long burstPeriodMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DeterministicThrottle withMtpsAndBurstPeriodMsNamed(final long mtps, final long burstPeriodMs, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DeterministicThrottle(final BucketThrottle delegate, @Nullable final String name) {
        this.name = name;
        this.delegate = delegate;
        lastDecisionTime = null;
    }

    public static long capacityRequiredFor(final int nTransactions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long clampedCapacityRequiredFor(final int nTransactions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allowInstantaneous(final int numReqs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakInstantaneous(final int numReqs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allow(final int numReqs, @NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakCapacity(final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reclaimLastAllowedUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetLastAllowedUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long mtps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long used() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long capacityFree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThrottleUsageSnapshot usageSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double percentUsed(final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double instantaneousPercentUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int instantaneousBps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUsageTo(@NonNull final ThrottleUsageSnapshot usageSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* NOTE: The Object methods below are only overridden to improve readability of unit tests; instances
    of this class are not used in hash-based collections */
    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BucketThrottle delegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant lastDecisionTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long nanosBetween(@Nullable final Instant start, @NonNull final Instant end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leakUntil(final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
