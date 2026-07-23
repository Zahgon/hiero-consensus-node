// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import static com.swirlds.metrics.api.Metric.ValueType.MAX;
import static com.swirlds.metrics.api.Metric.ValueType.MIN;
import static com.swirlds.metrics.api.Metric.ValueType.STD_DEV;
import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.MetricConfig;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import com.swirlds.metrics.impl.AbstractMetric;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.hiero.consensus.metrics.StatEntry;
import org.hiero.consensus.metrics.statistics.StatsBuffered;

/**
 * Platform-implementation of {@link StatEntry}
 */
@SuppressWarnings("removal")
public class PlatformStatEntry extends AbstractMetric implements StatEntry {

    @NonNull
    private final DataType dataType;

    /**
     * the statistics object (if it implements StatsBuffered), else null
     */
    @Nullable
    private final StatsBuffered buffered;

    /**
     * a lambda that resets the statistic, using the given half life
     */
    @Nullable
    private final Consumer<Double> reset;

    /**
     * a lambda that returns the statistic string
     */
    @NonNull
    private final Supplier<Object> statsStringSupplier;

    /**
     * a lambda that returns the statistic string and resets it at the same time
     */
    @NonNull
    private final Supplier<Object> resetStatsStringSupplier;

    /**
     * the half life of the statistic, in seconds
     */
    private final double halfLife;

    @SuppressWarnings("unchecked")
    public PlatformStatEntry(@NonNull final StatEntry.Config<?> config) {
        super(config);
        this.dataType = MetricConfig.mapDataType(config.getType());
        this.buffered = config.getBuffered();
        this.reset = config.getReset();
        this.statsStringSupplier = (Supplier<Object>) config.getStatsStringSupplier();
        this.resetStatsStringSupplier = (Supplier<Object>) config.getResetStatsStringSupplier();
        halfLife = config.getHalfLife();
        if (config.getInit() != null) {
            config.getInit().apply(halfLife);
        }
    }

    @NonNull
    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public StatsBuffered getBuffered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Consumer<Double> getReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Supplier<Object> getStatsStringSupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Supplier<Object> getResetStatsStringSupplier() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
