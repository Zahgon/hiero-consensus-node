// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Abstract extension of {@link Metric}, that holds a set of measurements for each combination of dynamic label values
 * or a single measurement if no dynamic labels are defined.
 * <p>
 * Subclasses must implement the creation of measurements based on initializer
 * and measurement snapshots based on measurement with it's associated label values.
 * All measurements are created lazily, whenever new combination of dynamic label values are requested.
 * <p>
 * Clients should pay attention the dynamic label values cardinality, as high cardinality can lead to
 * higher costs for metrics backends. <b>Do not use</b> labels with values having unbounded cardinality,
 * such as IDs or timestamps.
 *
 * @param <I> The type of the measurement initializer.
 * @param <M> The type of the measurement associated with this metric.
 */
public abstract class SettableMetric<I, M> extends Metric {

    private final I defaultInitializer;

    private volatile M noLabelsMeasurement;

    private final Map<LabelValues, M> measurements;

    protected SettableMetric(SettableMetric.Builder<I, ?, ?> builder) {
        super(builder);
        defaultInitializer = builder.defaultInitializer;
        if (dynamicLabelNames().isEmpty()) {
            measurements = null;
        } else {
            measurements = new ConcurrentHashMap<>();
        }
    }

    @NonNull
    public final M getOrCreateNotLabeled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public final M getOrCreateLabeled(@NonNull String... namesAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public final M getOrCreateLabeled(@NonNull I initializer, @NonNull String... namesAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new measurement using the provided initializer.
     *
     * @param initializer object to use for measurement creation
     * @return the created measurement
     */
    protected abstract M createMeasurement(@NonNull I initializer);

    /**
     * Create a measurement snapshot for the given measurement and label values.
     *
     * @param measurement the measurement to create snapshot for
     * @param labelValues the label values associated with the measurement
     * @return the created measurement snapshot
     */
    protected abstract MeasurementSnapshot createMeasurementSnapshot(@NonNull M measurement, @NonNull LabelValues labelValues);

    /**
     * Reset the given measurement to its initial state.
     *
     * @param measurement the measurement to reset
     */
    protected abstract void reset(M measurement);

    @Override
    protected final void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private M createMeasurementAndSnapshot(LabelValues labelValues) {
        return createMeasurementAndSnapshot(labelValues, defaultInitializer);
    }

    private M createMeasurementAndSnapshot(LabelValues labelValues, @NonNull I initializer) {
        final M measurement = createMeasurement(initializer);
        addMeasurementSnapshot(createMeasurementSnapshot(measurement, labelValues));
        return measurement;
    }

    /**
     * Base abstract builder for {@link SettableMetric}.
     *
     * @param <I> the type of the initializer used to create new measurements per label set
     * @param <B> the type of the builder to return for method chaining
     * @param <M> the type of the metric to build
     */
    public abstract static class Builder<I, B extends SettableMetric.Builder<I, B, M>, M extends SettableMetric<I, ?>> extends Metric.Builder<B, M> {

        private I defaultInitializer;

        /**
         * Constructor for a settable metric builder.
         *
         * @param type               the metric type, must not be {@code null}
         * @param key                the metric key, must not be {@code null}
         * @param defaultInitializer the default initializer to use to create new measurements, must not be {@code null}
         */
        protected Builder(@NonNull MetricType type, @NonNull MetricKey<M> key, @NonNull I defaultInitializer) {
            super(type, key);
            setDefaultInitializer(defaultInitializer);
        }

        @NonNull
        public final B setDefaultInitializer(@NonNull I defaultInitializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
