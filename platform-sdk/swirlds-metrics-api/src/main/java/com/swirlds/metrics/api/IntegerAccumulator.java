// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.api;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.IntBinaryOperator;
import java.util.function.IntSupplier;

/**
 * An {@code IntegerAccumulator} accumulates an {@code int}-value.
 * <p>
 * It is reset in regular intervals. The exact timing depends on the implementation.
 * <p>
 * An {@code IntegerAccumulator} is reset to the {@link #getInitialValue() initialValue}.
 * If no {@code initialValue} was specified, the {@code IntegerAccumulator} is reset to {@code 0}.
 */
public interface IntegerAccumulator extends Metric {

    @NonNull
    @Override
    default MetricType getMetricType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default EnumSet<ValueType> getValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default Integer get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current value
     *
     * @return the current value
     */
    int get();

    /**
     * Returns the {@code initialValue} of the {@code IntegerAccumulator}
     *
     * @return the initial value
     */
    int getInitialValue();

    /**
     * Atomically updates the current value with the results of applying the {@code accumulator}-function of this
     * {@code IntegerAccumulator} to the current and given value.
     * <p>
     * The function is applied with the current value as its first argument, and the provided {@code other} as the
     * second argument.
     *
     * @param other
     * 		the second parameter
     */
    void update(final int other);

    /**
     * Configuration of an {@link IntegerAccumulator}
     */
    final class Config extends MetricConfig<IntegerAccumulator, IntegerAccumulator.Config> {

        @NonNull
        private final IntBinaryOperator accumulator;

        @Nullable
        private final IntSupplier initializer;

        private final int initialValue;

        /**
         * Constructor of {@code IntegerGauge.Config}
         *
         * By default, the {@link #getAccumulator() accumulator} is set to {@code Integer::max},
         * the {@link #getInitialValue() initialValue} is set to {@code 0},
         * and {@link #getFormat() format} is set to {@code "%d"}.
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name) {
            super(category, name, "%d");
            this.accumulator = Integer::max;
            this.initializer = null;
            this.initialValue = 0;
        }

        /**
         * Constructor of {@code IntegerGauge.Config}
         *
         * By default, the {@link #getAccumulator() accumulator} is set to {@code Integer::max},
         * the {@link #getInitialValue() initialValue} is set to {@code 0},
         * and {@link #getFormat() format} is set to {@code "%d"}.
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @param description metric description
         * @param unit        metric unit
         * @param accumulator accumulator for metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, @NonNull final IntBinaryOperator accumulator, final IntSupplier initializer, final int initialValue) {
            super(category, name, description, unit, format);
            this.accumulator = Objects.requireNonNull(accumulator, "accumulator must not be null");
            this.initializer = initializer;
            this.initialValue = initialValue;
        }

        @NonNull
        @Override
        public IntegerAccumulator.Config withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public IntegerAccumulator.Config withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerAccumulator.Config withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntBinaryOperator getAccumulator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerAccumulator.Config withAccumulator(@NonNull final IntBinaryOperator accumulator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public IntSupplier getInitializer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IntegerAccumulator.Config withInitializer(final IntSupplier initializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getInitialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerAccumulator.Config withInitialValue(final int initialValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<IntegerAccumulator> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public IntegerAccumulator create(@NonNull final MetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
