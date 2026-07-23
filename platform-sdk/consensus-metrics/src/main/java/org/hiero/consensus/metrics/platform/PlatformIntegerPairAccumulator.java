// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.MetricConfig;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import com.swirlds.metrics.impl.AbstractMetric;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.IntSupplier;
import org.hiero.base.concurrent.atomic.AtomicIntPair;
import org.hiero.consensus.metrics.IntegerPairAccumulator;

/**
 * Platform-implementation of {@link IntegerPairAccumulator}
 */
public class PlatformIntegerPairAccumulator<T> extends AbstractMetric implements IntegerPairAccumulator<T> {

    private final DataType dataType;

    private final AtomicIntPair container;

    private final BiFunction<Integer, Integer, T> resultFunction;

    private final IntSupplier leftInitializer;

    private final IntSupplier rightInitializer;

    /**
     * Constructs a new PlatformIntegerPairAccumulator with the given configuration.
     * @param config the configuration for this integer pair accumulator
     */
    public PlatformIntegerPairAccumulator(@NonNull final Config<T> config) {
        super(config);
        this.dataType = MetricConfig.mapDataType(config.getType());
        this.container = new AtomicIntPair(config.getLeftAccumulator(), config.getRightAccumulator());
        this.resultFunction = config.getResultFunction();
        this.leftInitializer = config.getLeftInitializer();
        this.rightInitializer = config.getRightInitializer();
        this.container.set(leftInitializer.getAsInt(), rightInitializer.getAsInt());
    }

    @NonNull
    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<SnapshotEntry> takeSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final int leftValue, final int rightValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
