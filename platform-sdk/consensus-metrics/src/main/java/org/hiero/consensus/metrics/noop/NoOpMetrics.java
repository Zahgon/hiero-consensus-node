// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop;

import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.MetricConfig;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.hiero.consensus.metrics.PlatformMetrics;
import org.hiero.consensus.metrics.noop.internal.NoOpMetricsFactory;
import org.hiero.consensus.model.node.NodeId;

/**
 * A no-op {@link Metrics} implementation.
 *
 * @deprecated This class serves as a temporary workaround and may be removed at a future time without notice. External
 * parties are warned not to rely on this class.
 */
@Deprecated(forRemoval = true)
public class NoOpMetrics implements PlatformMetrics {

    private final Map<String, Map<String, Metric>> /* category */
    /* name */
    metrics = new HashMap<>();

    private static final NoOpMetricsFactory FACTORY = new NoOpMetricsFactory();

    @Override
    public NodeId getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isGlobalMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPlatformMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public synchronized Metric getMetric(@NonNull final String category, @NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public synchronized Collection<Metric> findMetricsByCategory(@NonNull final String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public synchronized Collection<Metric> getAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @SuppressWarnings("unchecked")
    @Override
    public synchronized <T extends Metric> T getOrCreate(@NonNull final MetricConfig<T, ?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void remove(@NonNull final String category, @NonNull final String name) {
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
}
