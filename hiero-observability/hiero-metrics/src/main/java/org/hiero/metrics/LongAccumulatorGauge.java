// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.LongAccumulator;
import java.util.function.LongBinaryOperator;
import java.util.function.LongSupplier;
import org.hiero.metrics.core.LabelValues;
import org.hiero.metrics.core.LongMeasurementSnapshot;
import org.hiero.metrics.core.MeasurementSnapshot;
import org.hiero.metrics.core.MetricKey;
import org.hiero.metrics.core.MetricType;
import org.hiero.metrics.core.MetricUtils;
import org.hiero.metrics.core.SettableMetric;

/**
 * A metric of type {@link MetricType#GAUGE} that holds {@link Measurement} per label set,
 * accumulating {@code long} value using an operator (e.g. min, max).
 */
public final class LongAccumulatorGauge extends SettableMetric<LongSupplier, LongAccumulatorGauge.Measurement> {

    private final LongBinaryOperator operator;

    private final boolean resetOnExport;

    private LongAccumulatorGauge(Builder builder) {
        super(builder);
        operator = builder.operator;
        resetOnExport = builder.resetOnExport;
    }

    @NonNull
    public static MetricKey<LongAccumulatorGauge> key(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull MetricKey<LongAccumulatorGauge> key, @NonNull LongBinaryOperator operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder minBuilder(@NonNull MetricKey<LongAccumulatorGauge> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static Builder maxBuilder(@NonNull MetricKey<LongAccumulatorGauge> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Measurement createMeasurement(@NonNull LongSupplier initializer) {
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
     * Builder for {@link LongAccumulatorGauge}.
     * <p>
     * Default initial value is {@code 0.0}, that can be changed via {@link #setDefaultInitValue(long)}.
     */
    public static final class Builder extends SettableMetric.Builder<LongSupplier, Builder, LongAccumulatorGauge> {

        private final LongBinaryOperator operator;

        private boolean resetOnExport = false;

        private Builder(@NonNull MetricKey<LongAccumulatorGauge> key, @NonNull LongBinaryOperator operator) {
            super(MetricType.GAUGE, key, MetricUtils.LONG_ZERO_INIT);
            this.operator = Objects.requireNonNull(operator, "operator must not be null");
        }

        @NonNull
        public Builder resetOnExport() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder setDefaultInitValue(long defaultInitValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected LongAccumulatorGauge buildMetric() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The measurement data holding an accumulated {@code long} value.
     * Operations are thread-safe and atomic.
     */
    public static final class Measurement {

        private final LongAccumulator accumulator;

        private Measurement(@NonNull LongBinaryOperator operator, @NonNull LongSupplier initializer) {
            Objects.requireNonNull(operator, "operator must not be null");
            Objects.requireNonNull(initializer, "initializer must not be null");
            accumulator = new LongAccumulator(operator, initializer.getAsLong());
        }

        public void accumulate(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long getAndReset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
