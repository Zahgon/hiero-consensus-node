// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import static com.swirlds.metrics.api.Metric.DataType.INT;
import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.hiero.consensus.metrics.StatEntry;
import org.hiero.consensus.metrics.statistics.StatsBuffered;

/**
 * A no-op implementation of a stat entry.
 */
public class NoOpStatEntry extends AbstractNoOpMetric implements StatEntry {

    public NoOpStatEntry(@NonNull final MetricConfig<?, ?> config) {
        super(config);
    }

    @NonNull
    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public StatsBuffered getBuffered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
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
}
