// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.DoubleSupplier;
import java.util.function.LongSupplier;
import org.hiero.metrics.core.DoubleMeasurementSnapshot;
import org.hiero.metrics.core.LabelValues;
import org.hiero.metrics.core.LongMeasurementSnapshot;
import org.hiero.metrics.core.MeasurementSnapshot;
import org.hiero.metrics.core.Metric;
import org.hiero.metrics.core.MetricKey;
import org.hiero.metrics.core.MetricType;

/**
 * A metric of type {@link MetricType#GAUGE}, which doesn't hold measurements providing methods to update the values,
 * but instead holds observable value suppliers per unique combination of dynamic labels.
 * <p>
 * Value suppliers are provided per dynamic label values during metric construction using
 * {@link Builder#observe(LongSupplier, String...)}, {@link Builder#observe(DoubleSupplier, String...)}
 * or could be added later after metric creation using {@link #observe(LongSupplier, String...)}
 * or {@link #observe(DoubleSupplier, String...)}.
 */
public final class ObservableGauge extends Metric {

    private final Set<LabelValues> labelValuesSet = ConcurrentHashMap.newKeySet();

    private ObservableGauge(ObservableGauge.Builder builder) {
        super(builder);
        final int size = builder.valuesSuppliers.size();
        for (int i = 0; i < size; i++) {
            observeInternal(builder.valuesSuppliers.get(i), builder.labelNamesAndValues.get(i));
        }
    }

    @NonNull
    public static MetricKey<ObservableGauge> key(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull MetricKey<ObservableGauge> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Builder builder(@NonNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ObservableGauge observe(@NonNull LongSupplier valueSupplier, @NonNull String... labelNamesAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ObservableGauge observe(@NonNull DoubleSupplier valueSupplier, @NonNull String... labelNamesAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void observeInternal(@NonNull Object valueSupplier, @NonNull String... labelNamesAndValues) {
        Objects.requireNonNull(valueSupplier, "value supplier must not be null");
        LabelValues labelValues = createLabelValues(labelNamesAndValues);
        if (!labelValuesSet.add(labelValues)) {
            throw new IllegalArgumentException("A measurement with the same label values already exists: " + labelValues);
        }
        addMeasurementSnapshot(createSnapshot(valueSupplier, labelValues));
    }

    @Override
    protected void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MeasurementSnapshot createSnapshot(Object valuesSupplier, LabelValues dynamicLabelValues) {
        if (valuesSupplier instanceof LongSupplier castedSupplier) {
            return new LongMeasurementSnapshot(dynamicLabelValues, castedSupplier);
        } else if (valuesSupplier instanceof DoubleSupplier castedSupplier) {
            return new DoubleMeasurementSnapshot(dynamicLabelValues, castedSupplier);
        } else {
            throw new IllegalArgumentException("Unsupported value supplier type: " + valuesSupplier.getClass().getName());
        }
    }

    /**
     * A builder for {@link ObservableGauge}.
     */
    public static final class Builder extends Metric.Builder<Builder, ObservableGauge> {

        private final List<String[]> labelNamesAndValues = new ArrayList<>();

        private final List<Object> valuesSuppliers = new ArrayList<>();

        private Builder(MetricKey<ObservableGauge> key) {
            super(MetricType.GAUGE, key);
        }

        @NonNull
        public Builder observe(@NonNull LongSupplier valueSupplier, @NonNull String... labelNamesAndValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder observe(@NonNull DoubleSupplier valueSupplier, @NonNull String... labelNamesAndValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void observeInternal(@NonNull Object valueSupplier, @NonNull String... labelNamesAndValues) {
            Objects.requireNonNull(valueSupplier, "value supplier must not be null");
            Objects.requireNonNull(labelNamesAndValues, "Label names and values must not be null");
            // dynamic labels names validation will happen during metric construction due to builder usage pattern
            valuesSuppliers.add(valueSupplier);
            this.labelNamesAndValues.add(labelNamesAndValues);
        }

        @NonNull
        @Override
        protected ObservableGauge buildMetric() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
