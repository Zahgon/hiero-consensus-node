// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.api;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.EnumSet;
import java.util.Objects;

/**
 * A {@code DoubleGauge} stores a single {@code double} value.
 * <p>
 * Only the current value is stored, no history or distribution is kept. Special values ({@link Double#NaN},
 * {@link Double#POSITIVE_INFINITY}, {@link Double#NEGATIVE_INFINITY}) are supported.
 */
public interface DoubleGauge extends Metric {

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

    @Override
    @NonNull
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
     * Set the current value
     * <p>
     * {@link Double#NaN}, {@link Double#POSITIVE_INFINITY}, {@link Double#NEGATIVE_INFINITY} are supported.
     *
     * @param newValue the new value
     */
    void set(final double newValue);

    /**
     * Modify the current value by adding passed parameter. Supports negative values which will result in subtraction.
     *
     * @param change
     * 		value change
     */
    void add(final double change);

    /**
     * Configuration of a {@link DoubleGauge}
     */
    final class Config extends MetricConfig<DoubleGauge, Config> {

        private final double initialValue;

        /**
         * Constructor of {@code DoubleGauge.Config}
         * <p>
         * The {@link #getInitialValue() initialValue} is by default set to {@code 0.0}
         * <p>
         * The initial value is set to {@code 0.0}.
         *
         * @param category the kind of metric (metrics are grouped or filtered by this)
         * @param name     a short name for the metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name) {
            super(category, name, FloatFormats.FORMAT_11_3);
            this.initialValue = 0.0;
        }

        /**
         * Constructor of {@code DoubleGauge.Config}
         *
         * @param category     the kind of metric (metrics are grouped or filtered by this)
         * @param name         a short name for the metric
         * @param description  metric description
         * @param unit         metric unit
         * @param format       format for metric
         * @param initialValue initialValue for metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, final double initialValue) {
            super(category, name, description, unit, format);
            this.initialValue = initialValue;
        }

        @NonNull
        @Override
        public DoubleGauge.Config withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public DoubleGauge.Config withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public DoubleGauge.Config withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getInitialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public DoubleGauge.Config withInitialValue(final double initialValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<DoubleGauge> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public DoubleGauge create(final MetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
