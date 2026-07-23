// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.DoubleAccumulator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleSupplier;
import org.hiero.metrics.core.DoubleMeasurementSnapshot;
import org.hiero.metrics.core.LabelValues;
import org.hiero.metrics.core.MeasurementSnapshot;
import org.hiero.metrics.core.MetricKey;
import org.hiero.metrics.core.MetricType;
import org.hiero.metrics.core.MetricUtils;
import org.hiero.metrics.core.SettableMetric;

/**
 * A metric of type {@link MetricType#GAUGE} that holds {@link Measurement} per label set,
 * accumulating {@code double} value using an operator (e.g. min, max).
 */
public final class DoubleAccumulatorGauge extends SettableMetric<DoubleSupplier, DoubleAccumulatorGauge.Measurement> {

    private final DoubleBinaryOperator operator;

    private final boolean resetOnExport;

    private DoubleAccumulatorGauge(Builder builder) {
        super(builder);
        this.operator = builder.operator;
        this.resetOnExport = builder.resetOnExport;
    }

    @NonNull
    public static MetricKey<DoubleAccumulatorGauge> key(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull MetricKey<DoubleAccumulatorGauge> key, @NonNull DoubleBinaryOperator operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder minBuilder(@NonNull MetricKey<DoubleAccumulatorGauge> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder maxBuilder(@NonNull MetricKey<DoubleAccumulatorGauge> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Measurement createMeasurement(@NonNull DoubleSupplier initializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MeasurementSnapshot createMeasurementSnapshot(@NonNull Measurement measurement, @NonNull LabelValues labelValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reset(Measurement measurement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link DoubleAccumulatorGauge}.
     * <p>
     * Default initial value is {@code 0.0}, that can be changed via {@link #setDefaultInitValue(double)}.
     */
    public static final class Builder extends SettableMetric.Builder<DoubleSupplier, Builder, DoubleAccumulatorGauge> {

        private final DoubleBinaryOperator operator;

        private boolean resetOnExport = false;

        private Builder(@NonNull MetricKey<DoubleAccumulatorGauge> key, @NonNull DoubleBinaryOperator operator) {
            super(MetricType.GAUGE, key, MetricUtils.DOUBLE_ZERO_INIT);
            this.operator = Objects.requireNonNull(operator, "operator must not be null");
        }

        @NonNull
        public Builder resetOnExport() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder setDefaultInitValue(double initValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected DoubleAccumulatorGauge buildMetric() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A measurement that accumulates {@code double} values using a specified operator.
     * Operations are thread-safe and atomic.
     */
    public static final class Measurement {

        private final DoubleAccumulator accumulator;

        private Measurement(@NonNull DoubleBinaryOperator operator, @NonNull DoubleSupplier initializer) {
            Objects.requireNonNull(operator, "operator must not be null");
            Objects.requireNonNull(initializer, "initializer must not be null");
            accumulator = new DoubleAccumulator(operator, initializer.getAsDouble());
        }

        public void accumulate(double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        double getAndReset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
