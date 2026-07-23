// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.throttles;

/**
 * A bucket of discrete capacity. This is the raw “used vs capacity” container.
 * It simultaneously keeps track of two limits:
 *  - the nominal capacity ("soft limit"): can be used for checking if the bucket is full or
 *    calculating the amount to leak. No error is thrown when the nominal capacity is exceeded.
 *  - the brimful capacity ("hard limit"): the actual capacity of the bucket. Throws an error
 *    if this was to be exceeded.
 * Some common use cases are:
 *  - setting both nominal and brimful capacity to the same value to get a bucket with a single hard limit
 *  - setting nominal capacity to the desired limit and brimful capacity to Long.MAX_VALUE and then using
 *      the `nominalCapacityFree()` method to decide whether some action is allowed or not
 */
public class DiscreteLeakyBucket {

    private long used;

    private final long nominalCapacity;

    private final long brimfulCapacity;

    public static DiscreteLeakyBucket ofFixedCapacity(long capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DiscreteLeakyBucket ofNominalAndBrimfulCapacity(long nominalCapacity, long brimfulCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DiscreteLeakyBucket(long nominalCapacity, long brimfulCapacity) {
        assertArgument(nominalCapacity >= 0, "nominalCapacity must be >= 0");
        assertArgument(brimfulCapacity >= 0, "brimfulCapacity must be >= 0");
        assertArgument(brimfulCapacity >= nominalCapacity, "brimfulCapacity must be >= nominalCapacity");
        used = 0L;
        this.nominalCapacity = nominalCapacity;
        this.brimfulCapacity = brimfulCapacity;
    }

    public long nominalCapacityFree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long brimfulCapacityFree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long capacityUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long nominalCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long brimfulCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void useCapacity(long units) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void assertValidNewUsed(long units, long newUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void leak(long units) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetUsed(long newUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void assertArgument(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
