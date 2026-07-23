// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.api;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.LongBinaryOperator;
import java.util.function.LongSupplier;

/**
 * An {@code LongAccumulator} accumulates a {@code long}-value.
 * <p>
 * It is reset in regular intervals. The exact timing depends on the implementation.
 * <p>
 * A {@code LongAccumulator} is reset to the {@link #getInitialValue() initialValue}.
 * If no {@code initialValue} was specified, the {@code LongAccumulator} is reset to {@code 0L}.
 */
public interface LongAccumulator extends Metric {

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
    default Long get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current value
     *
     * @return the current value
     */
    long get();

    /**
     * Returns the {@code initialValue} of the {@code LongAccumulator}
     *
     * @return the initial value
     */
    long getInitialValue();

    /**
     * Atomically updates the current value with the results of applying the {@code operator} of this
     * {@code LongAccumulator} to the current and given value.
     * <p>
     * The function is applied with the current value as its first argument, and the provided {@code other} as the
     * second argument.
     *
     * @param other
     * 		the update value
     */
    void update(final long other);

    /**
     * Configuration of a {@link LongAccumulator}
     */
    final class Config extends MetricConfig<LongAccumulator, LongAccumulator.Config> {

        @NonNull
        private final LongBinaryOperator accumulator;

        @Nullable
        private final LongSupplier initializer;

        private final long initialValue;

        /**
         * Constructor of {@code LongAccumulator.Config}
         *
         * By default, the {@link #getAccumulator() accumulator} is set to {@code Long::max},
         * the {@link #getInitialValue() initialValue} is set to {@code 0L},
         * and {@link #getFormat() format} is set to {@code "%d"}.
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @throws IllegalArgumentException
         * 		if one of the parameters is {@code null} or consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name) {
            super(category, name, "%d");
            this.accumulator = Long::max;
            this.initializer = null;
            this.initialValue = 0L;
        }

        /**
         * Constructor of {@code LongAccumulator.Config}
         *
         * By default, the {@link #getAccumulator() accumulator} is set to {@code Long::max},
         * the {@link #getInitialValue() initialValue} is set to {@code 0L},
         * and {@link #getFormat() format} is set to {@code "%d"}.
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @param description metric description
         * @param unit        metric unit
         * @param accumulator accumulator for metric
         * @param initializer initializer for metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, @NonNull final LongBinaryOperator accumulator, @Nullable final LongSupplier initializer, final long initialValue) {
            super(category, name, description, unit, format);
            this.accumulator = Objects.requireNonNull(accumulator, "accumulator must not be null");
            this.initializer = initializer;
            this.initialValue = initialValue;
        }

        @NonNull
        @Override
        public LongAccumulator.Config withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public LongAccumulator.Config withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public LongAccumulator.Config withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public LongBinaryOperator getAccumulator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public LongSupplier getInitializer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public LongAccumulator.Config withAccumulator(@NonNull final LongBinaryOperator accumulator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public LongAccumulator.Config withInitializer(@NonNull final LongSupplier initializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getInitialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public LongAccumulator.Config withInitialValue(final long initialValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<LongAccumulator> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public LongAccumulator create(@NonNull final MetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
