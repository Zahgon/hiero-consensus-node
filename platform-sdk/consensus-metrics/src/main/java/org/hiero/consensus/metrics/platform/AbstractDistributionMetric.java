// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import com.swirlds.metrics.api.MetricConfig;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import com.swirlds.metrics.impl.AbstractMetric;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.metrics.statistics.StatsBuffered;

/**
 * Represents a metric computed over a distribution function
 */
public abstract class AbstractDistributionMetric extends AbstractMetric {

    /**
     * Half-life of the metric
     */
    protected final double halfLife;

    /**
     * Constructs a new {@code AbstractStatsMetric} with the specified configuration and half-life.
     *
     * @param config   the metric configuration
     * @param halfLife the half-life of the metric
     */
    protected AbstractDistributionMetric(@NonNull final MetricConfig<?, ?> config, final double halfLife) {
        super(config);
        this.halfLife = halfLife;
    }

    /**
     * Returns the {@link StatsBuffered} instance that holds the statistics for this metric.
     *
     * @return the {@link StatsBuffered} instance
     */
    @NonNull
    public abstract StatsBuffered getStatsBuffered();

    /**
     * Returns the mean value of this {@code Metric}.
     *
     * @return the current value
     */
    public abstract double get();

    public double getHalfLife() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Double get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<SnapshotEntry> takeSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
