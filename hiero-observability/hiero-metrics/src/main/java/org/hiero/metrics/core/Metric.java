// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Base class for all metric implementations.
 * <p>
 * It contains common to all metrics immutable metadata like name, type, unit, description, static and dynamic labels.
 * Static and dynamic labels are alphabetically sorted to ensure consistent ordering.
 * <p>
 * Constructor of this class requires a {@link Builder} instance to initialize common metric metadata.
 * Subclasses extending this class must provide their own builder extending {@link Builder}.
 * <p>
 * Additionally it stores a reusable {@link MetricSnapshot} instance for exporting measurements.
 * Measurements are not part of this abstract class, but subclasses, knowing their measurement and snapshot type,
 * must add measurement snapshots to metric snapshot by calling {@link #addMeasurementSnapshot(MeasurementSnapshot)}.
 */
public abstract class Metric implements MetricInfo {

    @NonNull
    private final MetricType type;

    @NonNull
    private final String name;

    @Nullable
    private final String unit;

    @Nullable
    private final String description;

    private final List<Label> staticLabels;

    private final List<String> dynamicLabelNames;

    @Nullable
    private final MetricSnapshot snapshot;

    protected Metric(Builder<?, ?> builder) {
        type = builder.type;
        name = builder.key.name();
        unit = builder.unit;
        description = builder.description;
        staticLabels = builder.staticLabels.values().stream().sorted().toList();
        dynamicLabelNames = builder.dynamicLabelNames.stream().sorted().toList();
        if (builder.snapshotable) {
            snapshot = new MetricSnapshot(this);
        } else {
            snapshot = null;
        }
    }

    @NonNull
    @Override
    public final MetricType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public final String unit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public final String description() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final List<Label> staticLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final List<String> dynamicLabelNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    final MetricSnapshot snapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resets all measurements associated with this metric to their initial state.
     * Subclasses must implement this method to reset their specific measurements.
     * <p>
     * This method is protected to avoid exposing it in the public API and only called when whole metric registry
     * is reset by calling {@link MetricRegistry#reset()}.
     */
    protected abstract void reset();

    protected final void addMeasurementSnapshot(@NonNull MeasurementSnapshot measurementSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final LabelValues createLabelValues(@NonNull String... namesAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Base builder class for constructing {@link Metric} instances.
     *
     * @param <B> the concrete builder type to return for method chaining
     * @param <M> the concrete metric type to build
     */
    public abstract static class Builder<B extends Metric.Builder<B, M>, M extends Metric> {

        private final MetricType type;

        private final MetricKey<M> key;

        private String description;

        private String unit;

        private boolean snapshotable = true;

        private final Map<String, Label> staticLabels = new HashMap<>();

        private final Set<String> dynamicLabelNames = new HashSet<>();

        /**
         * Constructor for a metric builder.
         *
         * @param type the metric type, must not be {@code null}
         * @param key  the metric key, must not be {@code null}
         * @throws NullPointerException if any of the parameters is {@code null}
         */
        protected Builder(@NonNull MetricType type, @NonNull MetricKey<M> key) {
            this.type = Objects.requireNonNull(type, "type must not be null");
            this.key = Objects.requireNonNull(key, "key must not be null");
        }

        @NonNull
        public MetricKey<M> key() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public final B setDescription(@Nullable String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public final B setUnit(@Nullable String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final B setUnit(@NonNull Unit unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public final B addDynamicLabelNames(@NonNull String... labelNames) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public final B addStaticLabels(@NonNull Label... labels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void doNotSnapshot() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public final M build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public final M register(@NonNull MetricRegistry registry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the metric instance. Subclasses must implement this method to create the specific metric type.
         *
         * @return the built metric instance, never {@code null}
         */
        @NonNull
        protected abstract M buildMetric();

        @NonNull
        @SuppressWarnings("unchecked")
        protected final B self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void validateLabelNameNoEqualMetricName(String labelName) {
            if (labelName.equals(key.name())) {
                throw new IllegalArgumentException("Label name must not be the same as metric name: " + labelName);
            }
        }
    }
}
