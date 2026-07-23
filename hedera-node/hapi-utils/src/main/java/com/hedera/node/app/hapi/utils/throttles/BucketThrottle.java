// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.throttles;

import static com.hedera.node.app.hapi.utils.CommonUtils.productWouldOverflow;
import java.math.BigInteger;

/**
 * This is TPS/MTPS leaky-bucket logic for HAPI op buckets.
 * A throttle that enforces a transaction rate with resolution of 1/1000th of a transaction.
 * Throttling decisions are made based on the capacity remaining in a {@link DiscreteLeakyBucket}
 * that leaks a fixed number of units per nanosecond. (One unit of capacity in the bucket is
 * one-billionth of the capacity needed to perform one-thousandth of a transaction.)
 *
 * <p>This class is <b>not</b> thread-safe.
 *
 * <p>The {@link BucketThrottle#allow(int, long)} method answers the question of whether some
 * positive integer number of transactions can be accepted a given number of nanoseconds after the
 * last call to this method.
 *
 * <p>The throttle's behavior is controlled by two parameters,
 *
 * <ol>
 *   <li>The <i>allowed transaction rate</i>, in units of either transactions-per-second (tps) or
 *       milli-transactions-per-second (mtps).
 *   <li>The <i>burst period</i>; that is, the maximum period for which the allowed transaction rate
 *       can be sustained in a sudden burst; units are seconds or milliseconds.
 * </ol>
 * <p>
 * The purpose of the mtps unit is to allow the user to create a {@code BucketThrottle} with allowed
 * transaction rate below 1 tps. However, if the user tries to construct a {@code BucketThrottle}
 * for which the allowed transaction rate multiplied by the burst period still does not amount to a
 * full transaction, the constructor throws an {@code IllegalArgumentException}---the resulting
 * instance could only ever return {@code false} from {@link BucketThrottle#allow(int, long)}.
 */
public class BucketThrottle {

    private static final int DEFAULT_BURST_PERIOD = 1;

    static final long MS_PER_SEC = 1_000L;

    static final long MTPS_PER_TPS = 1_000L;

    public static final long NTPS_PER_MTPS = 1_000_000L;

    static final long CAPACITY_UNITS_PER_TXN = 1_000_000_000_000L;

    public static final long CAPACITY_UNITS_PER_NANO_TXN = 1_000L;

    public static long capacityUnitsPerTxn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long capacityUnitsPerMs(final long mtps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final long mtps;

    private final DiscreteLeakyBucket bucket;

    private long lastAllowedUnits = 0L;

    static BucketThrottle withTps(final int tps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BucketThrottle withMtps(final long mtps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BucketThrottle withTpsAndBurstPeriod(final int tps, final int burstPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BucketThrottle withTpsAndBurstPeriodMs(final int tps, final long burstPeriodMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BucketThrottle withMtpsAndBurstPeriod(final long mtps, final int burstPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BucketThrottle withMtpsAndBurstPeriodMs(final long mtps, final long burstPeriodMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BucketThrottle(final long mtps, final long burstPeriodMs) {
        this.mtps = mtps;
        validateCapacityForRequested(mtps, burstPeriodMs);
        final long capacity = (mtps * NTPS_PER_MTPS * CAPACITY_UNITS_PER_NANO_TXN) / 1_000 * burstPeriodMs;
        bucket = DiscreteLeakyBucket.ofFixedCapacity(capacity);
        if (bucket.brimfulCapacity() < CAPACITY_UNITS_PER_TXN) {
            throw new IllegalArgumentException("A throttle with " + mtps + " MTPS and " + burstPeriodMs + "ms burst period can never allow a transaction");
        }
    }

    private void validateCapacityForRequested(final long requestedMtps, final long burstPeriodMs) {
        if (productWouldOverflow(requestedMtps, NTPS_PER_MTPS * CAPACITY_UNITS_PER_NANO_TXN)) {
            throw new IllegalArgumentException("Base bucket capacity calculation outside numeric range");
        }
        final var unscaledCapacity = requestedMtps * NTPS_PER_MTPS * CAPACITY_UNITS_PER_NANO_TXN / 1_000;
        if (productWouldOverflow(unscaledCapacity, burstPeriodMs)) {
            throw new IllegalArgumentException("Scaled bucket capacity calculation outside numeric range");
        }
    }

    boolean allow(final int numReqs, final long elapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void leakCapacity(final long capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void leakFor(final long elapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean allowInstantaneous(final int numReqs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void leakInstantaneous(final int numReqs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    double percentUsed(final long givenElapsedNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double instantaneousPercentUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int instantaneousBps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long effectiveLeak(final long elapsedNanos) {
        return productWouldOverflow(elapsedNanos, mtps) ? bucket.brimfulCapacity() : elapsedNanos * mtps;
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

    public long mtps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
