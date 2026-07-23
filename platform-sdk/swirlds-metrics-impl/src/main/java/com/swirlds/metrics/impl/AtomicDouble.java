// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.impl;

import static java.lang.Double.doubleToRawLongBits;
import static java.lang.Double.longBitsToDouble;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;

/**
 * A (partial) implementation of an {@code AtomicDouble}, which allows atomic updates and
 * CAS-operations on a {@code double} value.
 * <p>
 * This implementation is inspired by the {@code AtomicDouble} implementations in JSR 166 extra and Guava.
 * <p>
 * Note: In CAS-operations, this class does not compare the {@code double}-values directly, but the
 * bits one gets by calling {@link Double#doubleToRawLongBits(double)}.
 */
public class AtomicDouble {

    private volatile long bits;

    private static final AtomicLongFieldUpdater<AtomicDouble> updater = AtomicLongFieldUpdater.newUpdater(AtomicDouble.class, "bits");

    /**
     * Creates a new {@code AtomicLong} with the given initial value.
     *
     * @param initialValue
     * 		the initial value
     */
    public AtomicDouble(double initialValue) {
        bits = doubleToRawLongBits(initialValue);
    }

    /**
     * Creates a new {@code AtomicDouble} with initial value {@code 0.0}.
     */
    public AtomicDouble() {
    }

    public final double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void set(double newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double getAndSet(double newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean compareAndSet(double expectedValue, double newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double addAndGet(final double delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double accumulateAndGet(final double updateValue, @NonNull final DoubleBinaryOperator accumulatorFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double updateAndGet(@NonNull final DoubleUnaryOperator updateFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
