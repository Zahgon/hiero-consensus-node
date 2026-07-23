// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;
import org.hiero.metrics.core.LabelValues;
import org.hiero.metrics.core.LongMeasurementSnapshot;
import org.hiero.metrics.core.MeasurementSnapshot;
import org.hiero.metrics.core.MetricKey;
import org.hiero.metrics.core.MetricType;
import org.hiero.metrics.core.MetricUtils;
import org.hiero.metrics.core.SettableMetric;

/**
 * A metric of type {@link MetricType#GAUGE} that holds {@link Measurement} per label set, containing latest set {@code long} value.
 */
public final class LongGauge extends SettableMetric<LongSupplier, LongGauge.Measurement> {

    private LongGauge(Builder builder) {
        super(builder);
    }

    @NonNull
    public static MetricKey<LongGauge> key(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull MetricKey<LongGauge> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull String name) {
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
     * A builder for a {@link LongGauge}.
     * <p>
     * Default initial value is {@code 0L}, that can be changed via {@link #setDefaultInitValue(long)}.
     */
    public static final class Builder extends SettableMetric.Builder<LongSupplier, Builder, LongGauge> {

        private Builder(@NonNull MetricKey<LongGauge> key) {
            super(MetricType.GAUGE, key, MetricUtils.LONG_ZERO_INIT);
        }

        @NonNull
        public Builder setDefaultInitValue(long defaultInitValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected LongGauge buildMetric() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A measurement holding the latest set {@code long} value.
     * Operations are thread-safe and atomic.
     */
    public static final class Measurement {

        private final LongSupplier initializer;

        private final AtomicLong container;

        private Measurement(@NonNull LongSupplier initializer) {
            this.initializer = Objects.requireNonNull(initializer, "initializer must not be null");
            container = new AtomicLong(initializer.getAsLong());
        }

        public void set(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
