// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.atomic;

import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiFunction;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;
import java.util.function.ToDoubleBiFunction;
import org.hiero.base.utility.ByteUtils;

/**
 * Holds two integers that can be updated atomically
 */
public class AtomicIntPair {

    private static final int RESET_VALUE = 0;

    private final AtomicLong container;

    private final LongBinaryOperator operator;

    /**
     * Uses default accumulator method {@link Integer#sum(int, int)}
     */
    public AtomicIntPair() {
        this(Integer::sum, Integer::sum);
    }

    /**
     * @param leftAccumulator  the method that will be used to calculate the new value for the left integer when
     *                         {@link #accumulate(int, int)} is called
     * @param rightAccumulator the method that will be used to calculate the new value for the right integer when
     *                         {@link #accumulate(int, int)} is called
     */
    public AtomicIntPair(final IntBinaryOperator leftAccumulator, final IntBinaryOperator rightAccumulator) {
        operator = (current, supplied) -> {
            final int left = leftAccumulator.applyAsInt(ByteUtils.extractLeftInt(current), ByteUtils.extractLeftInt(supplied));
            final int right = rightAccumulator.applyAsInt(ByteUtils.extractRightInt(current), ByteUtils.extractRightInt(supplied));
            return ByteUtils.combineInts(left, right);
        };
        this.container = new AtomicLong(RESET_VALUE);
    }

    public void accumulate(final int leftValue, final int rightValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double computeDouble(final ToDoubleBiFunction<Integer, Integer> compute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double computeDoubleAndReset(final ToDoubleBiFunction<Integer, Integer> compute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double computeDoubleAndSet(final ToDoubleBiFunction<Integer, Integer> compute, final int left, final int right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(final int left, final int right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T compute(final BiFunction<Integer, Integer, T> compute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T computeAndReset(final BiFunction<Integer, Integer, T> compute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T computeAndSet(final BiFunction<Integer, Integer, T> compute, final int left, final int right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
