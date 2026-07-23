// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import static org.hiero.consensus.metrics.platform.MetricsEvent.Type.ADDED;
import static org.hiero.consensus.metrics.platform.MetricsEvent.Type.REMOVED;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.MetricConfig;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.hiero.consensus.metrics.PlatformMetrics;
import org.hiero.consensus.metrics.PlatformMetricsFactory;
import org.hiero.consensus.metrics.config.MetricsConfig;
import org.hiero.consensus.model.node.NodeId;

/**
 * Default implementation of the {@link Metrics} interface.
 * FUTURE: Follow our naming patterns and rename to PlatformMetricsImpl
 */
public class DefaultPlatformMetrics implements PlatformMetrics {

    /**
     * Threshold for the number of similar {@link Exception} that are thrown by regular metrics-tasks
     */
    public static final int EXCEPTION_RATE_THRESHOLD = 10;

    // A reference to the NodeId of the current node
    @Nullable
    private final NodeId selfId;

    // The MetricKeyRegistry ensures that no two conflicting metrics with the same key exist
    @NonNull
    private final MetricKeyRegistry metricKeyRegistry;

    // A map of metric-keys to metrics
    @NonNull
    private final NavigableMap<String, Metric> metricMap = new ConcurrentSkipListMap<>();

    // A read-only view of all registered metrics
    @NonNull
    private final Collection<Metric> metricsView = Collections.unmodifiableCollection(metricMap.values());

    // A map of all global metrics in the system (only used if this instance maintains platform metrics
    @NonNull
    private final Map<String, String> globalMetricKeys = new ConcurrentHashMap<>();

    // Factory that creates specific implementation of Metric
    @NonNull
    private final PlatformMetricsFactory factory;

    // Helper-class that implements the Observer-pattern for MetricsEvents
    @NonNull
    private final MetricsEventBus<MetricsEvent> eventBus;

    // Helper class that maintains a list of all metrics, which need to be updated in regular intervals
    @Nullable
    private final MetricsUpdateService updateService;

    /**
     * Constructor of {@code DefaultMetrics}
     *
     * @param selfId            the {@link NodeId} of the platform, {@code null} if these are the global metrics
     * @param metricKeyRegistry the {@link MetricKeyRegistry} that ensures no conflicting metrics are registered
     * @param executor          the {@link ScheduledExecutorService} that will be used by this {@code DefaultMetrics}
     * @param factory           the {@link PlatformMetricsFactory} that will be used to create new instances of
     *                          {@link Metric}
     * @param metricsConfig     the {@link MetricsConfig} for metrics configuration
     * @throws NullPointerException if any of the following parameters are {@code null}.
     *                              <ul>
     *                                <li>{@code metricKeyRegistry}</li>
     *                                <li>{@code executor}</li>
     *                                <li>{@code factory}</li>
     *                                <li>{@code metricsConfig}</li>
     *                              </ul>
     */
    public DefaultPlatformMetrics(@Nullable final NodeId selfId, @NonNull final MetricKeyRegistry metricKeyRegistry, @NonNull final ScheduledExecutorService executor, @NonNull final PlatformMetricsFactory factory, @NonNull final MetricsConfig metricsConfig) {
        this.selfId = selfId;
        this.metricKeyRegistry = Objects.requireNonNull(metricKeyRegistry, "metricsKeyRegistry must not be null");
        this.factory = Objects.requireNonNull(factory, "factory must not be null");
        Objects.requireNonNull(executor, "executor must not be null");
        this.eventBus = new MetricsEventBus<>(executor);
        Objects.requireNonNull(metricsConfig, "metricsConfig must not be null");
        this.updateService = metricsConfig.metricsUpdatePeriodMillis() <= 0 ? null : new MetricsUpdateService(executor, metricsConfig.metricsUpdatePeriodMillis(), TimeUnit.MILLISECONDS);
    }

    @Override
    public NodeId getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Metric getMetric(@NonNull final String category, @NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Collection<Metric> findMetricsByCategory(@NonNull final String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Collection<Metric> getAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Runnable subscribe(@NonNull final Consumer<? super MetricsEvent> subscriber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T extends Metric> T getOrCreate(@NonNull final MetricConfig<T, ?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(@NonNull final String category, @NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(@NonNull final Metric metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(@NonNull final MetricConfig<?, ?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void throwIfGlobal(final String metricKey) {
        if (globalMetricKeys.containsKey(metricKey)) {
            throw new IllegalArgumentException(String.format("Not possible to remove the global Metric (%s) from a non-global Metrics", metricKey));
        }
    }

    @Override
    public void addUpdater(@NonNull final Runnable updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeUpdater(@NonNull final Runnable updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shutdown() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String calculateMetricKey(@NonNull final String category, @NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String calculateMetricKey(@NonNull final Metric metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String calculateMetricKey(@NonNull final MetricConfig<?, ?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void handleGlobalMetrics(@NonNull final MetricsEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
