// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.LongSupplier;
import org.hiero.metrics.core.LabelValues;
import org.hiero.metrics.core.LongMeasurementSnapshot;
import org.hiero.metrics.core.MeasurementSnapshot;
import org.hiero.metrics.core.MetricKey;
import org.hiero.metrics.core.MetricType;
import org.hiero.metrics.core.MetricUtils;
import org.hiero.metrics.core.SettableMetric;

/**
 * A metric of type {@link MetricType#COUNTER} that holds {@link Measurement} per label set,
 * containing non-decreasing {@code long} value.
 */
public final class LongCounter extends SettableMetric<LongSupplier, LongCounter.Measurement> {

    private LongCounter(Builder builder) {
        super(builder);
    }

    @NonNull
    public static MetricKey<LongCounter> key(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull MetricKey<LongCounter> key) {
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
     * Builder for {@link LongCounter}.
     * <p>
     * Default initial value is {@code 0L}, that can be changed via {@link #setDefaultInitValue(long)}.
     */
    public static final class Builder extends SettableMetric.Builder<LongSupplier, Builder, LongCounter> {

        private Builder(@NonNull MetricKey<LongCounter> key) {
            super(MetricType.COUNTER, key, MetricUtils.LONG_ZERO_INIT);
        }

        @NonNull
        public Builder setDefaultInitValue(long defaultInitValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        protected LongCounter buildMetric() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A measurement holding a non-decreasing {@code long} value.
     * Operations are thread-safe and atomic.
     */
    public static final class Measurement {

        private final LongSupplier initializer;

        private final LongAdder container = new LongAdder();

        private Measurement(@NonNull LongSupplier initializer) {
            this.initializer = Objects.requireNonNull(initializer, "initializer must not be null");
            reset();
        }

        public void increment(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void increment() {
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
