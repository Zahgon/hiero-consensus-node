// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import static java.lang.System.Logger.Level.DEBUG;
import static java.lang.System.Logger.Level.INFO;
import static java.lang.System.Logger.Level.WARNING;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A thread-safe registry for {@link Metric} instances, that allows registering new metrics by their builders
 * and retrieving existing metrics by their {@link MetricKey}.
 * <p>
 * The registry may have global labels that are applied to all metrics registered in it.
 * New registry can be created via {@link #builder()} using builder pattern.
 * <p>
 * Metric registry can optionally be associated with a {@link MetricsExporter} to export
 * the metrics snapshots to an external system. It can be set during the registry creation via the builder:
 * {@link Builder#setMetricsExporter(MetricsExporter)} or {@link Builder#discoverMetricsExporter(Configuration)}.
 * It implements {@link Closeable} to allow closing associated {@link MetricsExporter}, if present.
 */
public final class MetricRegistry implements Closeable {

    /**
     * Configuration property to disable metrics exporter discovery.
     */
    private static final String PROPERTY_EXPORT_DISCOVERY_DISABLED = "hiero.metrics.export.discovery.diasbled";

    private static final System.Logger logger = System.getLogger(MetricRegistry.class.getName());

    private final List<Label> globalLabels;

    private final MetricsExporter exporter;

    private final Map<String, Metric> metrics = new ConcurrentHashMap<>();

    private final Collection<Metric> metricsView = Collections.unmodifiableCollection(metrics.values());

    @Nullable
    private final MetricRegistrySnapshot snapshot;

    private MetricRegistry(@NonNull List<Label> globalLabels, @Nullable MetricsExporter exporter) {
        this.globalLabels = List.copyOf(globalLabels);
        this.exporter = exporter;
        if (exporter != null) {
            snapshot = new MetricRegistrySnapshot();
            exporter.setSnapshotSupplier(snapshot::update);
            logger.log(INFO, "Created metric registry. globalLabels={0}, exporter={1}", this.globalLabels, exporter.getClass());
        } else {
            snapshot = null;
            logger.log(INFO, "Created metric registry without exporter. globalLabels={0}", this.globalLabels);
        }
    }

    public boolean hasMetricsExporter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<Label> globalLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Collection<Metric> metrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <M extends Metric, B extends Metric.Builder<?, M>> M register(@NonNull final B builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsMetric(@NonNull MetricKey<?> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public <M extends Metric> M getMetric(@NonNull MetricKey<M> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for constructing {@link MetricRegistry} instances.
     */
    public static final class Builder {

        private final List<Label> globalLabels = new ArrayList<>();

        private final Set<String> globalLabelNames = new HashSet<>();

        private boolean discoverMetricProviders = false;

        private MetricsExporter metricsExporter;

        private Configuration configuration;

        @NonNull
        public Builder addGlobalLabel(@NonNull Label label) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder setMetricsExporter(@NonNull MetricsExporter metricsExporter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder discoverMetricProviders() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder discoverMetricsExporter(@NonNull Configuration configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public MetricRegistry build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
