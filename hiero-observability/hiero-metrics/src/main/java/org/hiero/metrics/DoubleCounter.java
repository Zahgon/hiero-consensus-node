// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.function.DoubleSupplier;
import org.hiero.metrics.core.DoubleMeasurementSnapshot;
import org.hiero.metrics.core.LabelValues;
import org.hiero.metrics.core.MeasurementSnapshot;
import org.hiero.metrics.core.MetricKey;
import org.hiero.metrics.core.MetricType;
import org.hiero.metrics.core.MetricUtils;
import org.hiero.metrics.core.SettableMetric;

/**
 * A metric of type {@link MetricType#COUNTER} that holds {@link Measurement} per label set,
 * containing non-decreasing {@code double} value.
 */
public final class DoubleCounter extends SettableMetric<DoubleSupplier, DoubleCounter.Measurement> {

    private DoubleCounter(Builder builder) {
        super(builder);
    }

    @NonNull
    public static MetricKey<DoubleCounter> key(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull MetricKey<DoubleCounter> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull String name) {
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
     * Builder for {@link DoubleCounter}.
     * <p>
     * Default initial value is {@code 0.0}, that can be changed via {@link #setDefaultInitValue(double)}.
     */
    public static final class Builder extends SettableMetric.Builder<DoubleSupplier, Builder, DoubleCounter> {

        private Builder(@NonNull MetricKey<DoubleCounter> key) {
            super(MetricType.COUNTER, key, MetricUtils.DOUBLE_ZERO_INIT);
        }

        @NonNull
        public Builder setDefaultInitValue(double defaultInitValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected DoubleCounter buildMetric() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The measurement data holding a non-decreasing {@code double} value.
     * Operations are thread-safe and atomic.
     */
    public static final class Measurement {

        private final DoubleSupplier initializer;

        private final DoubleAdder container = new DoubleAdder();

        private Measurement(@NonNull DoubleSupplier initializer) {
            this.initializer = Objects.requireNonNull(initializer, "initializer must not be null");
            increment(initializer.getAsDouble());
        }

        public void increment(double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void increment() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
