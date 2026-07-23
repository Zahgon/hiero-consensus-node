// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.api;

import static com.swirlds.metrics.api.FloatFormats.FORMAT_11_3;
import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleSupplier;

/**
 * A {@code DoubleAccumulator} accumulates a {@code double}-value.
 * <p>
 * It is reset in regular intervals. The exact timing depends on the implementation.
 * <p>
 * A {@code DoubleAccumulator} is reset to the {@link #getInitialValue() initialValue}. If no {@code initialValue} was
 * specified, the {@code DoubleAccumulator} is reset to {@code 0.0}.
 */
public interface DoubleAccumulator extends Metric {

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
    default Double get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current value
     *
     * @return the current value
     */
    double get();

    /**
     * Returns the {@code initialValue} of the {@code DoubleAccumulator}
     *
     * @return the initial value
     */
    double getInitialValue();

    /**
     * Atomically updates the current value with the results of applying the {@code accumulator}-function of this
     * {@code DoubleAccumulator} to the current and given value.
     * <p>
     * The function is applied with the current value as its first argument, and the provided {@code other} as the
     * second argument.
     *
     * @param other the second parameter
     */
    void update(final double other);

    /**
     * Configuration of a {@link DoubleAccumulator}
     */
    final class Config extends MetricConfig<DoubleAccumulator, DoubleAccumulator.Config> {

        @NonNull
        private final DoubleBinaryOperator accumulator;

        @Nullable
        private final DoubleSupplier initializer;

        private final double initialValue;

        /**
         * Constructor of {@code DoubleAccumulator.Config}
         * <p>
         * By default, the {@link #getAccumulator() accumulator} is set to {@code Double::max}, the
         * {@link #getInitialValue() initialValue} is set to {@code 0.0}, and {@link #getFormat() format} is set to
         * {@link FloatFormats#FORMAT_11_3}.
         *
         * @param category the kind of metric (metrics are grouped or filtered by this)
         * @param name     a short name for the metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name) {
            super(category, name, FORMAT_11_3);
            this.accumulator = Double::max;
            this.initializer = null;
            this.initialValue = 0.0;
        }

        /**
         * Constructor of {@code DoubleAccumulator.Config}
         * <p>
         * By default, the {@link #getAccumulator() accumulator} is set to {@code Double::max}, the
         * {@link #getInitialValue() initialValue} is set to {@code 0.0}, and {@link #getFormat() format} is set to
         * {@link FloatFormats#FORMAT_11_3}.
         *
         * @param category    the kind of metric (metrics are grouped or filtered by this)
         * @param name        a short name for the metric
         * @param description metric description
         * @param unit        metric unit
         * @param accumulator accumulator for metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, @NonNull final DoubleBinaryOperator accumulator, @Nullable final DoubleSupplier initializer, final double initialValue) {
            super(category, name, description, unit, format);
            this.accumulator = Objects.requireNonNull(accumulator, "accumulator must not be null");
            this.initializer = initializer;
            this.initialValue = initialValue;
        }

        @NonNull
        @Override
        public DoubleAccumulator.Config withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public DoubleAccumulator.Config withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DoubleAccumulator.Config withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public DoubleBinaryOperator getAccumulator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public DoubleSupplier getInitializer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public DoubleAccumulator.Config withAccumulator(@NonNull final DoubleBinaryOperator accumulator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getInitialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public DoubleAccumulator.Config withInitialValue(final double initialValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public DoubleAccumulator.Config withInitializer(@NonNull final DoubleSupplier initializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<DoubleAccumulator> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public DoubleAccumulator create(@NonNull final MetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
