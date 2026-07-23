// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.impl;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.DoubleAccumulator;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleSupplier;

/**
 * Platform-implementation of {@link DoubleAccumulator}
 */
public class DefaultDoubleAccumulator extends AbstractMetric implements DoubleAccumulator {

    @NonNull
    private final AtomicDouble container;

    @NonNull
    private final DoubleBinaryOperator accumulator;

    @NonNull
    private final DoubleSupplier initializer;

    public DefaultDoubleAccumulator(@NonNull final Config config) {
        super(config);
        final double initialValue = config.getInitialValue();
        final DoubleSupplier configInitializer = config.getInitializer();
        this.accumulator = config.getAccumulator();
        this.initializer = configInitializer != null ? configInitializer : () -> initialValue;
        this.container = new AtomicDouble(this.initializer.getAsDouble());
    }

    @Override
    public double getInitialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<SnapshotEntry> takeSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final double other) {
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
