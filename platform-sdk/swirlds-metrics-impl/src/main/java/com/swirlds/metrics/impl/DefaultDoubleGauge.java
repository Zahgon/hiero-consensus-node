// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.impl;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.DoubleGauge;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;

/**
 * Platform-implementation of {@link DoubleGauge}
 */
public class DefaultDoubleGauge extends AbstractMetric implements DoubleGauge {

    private final AtomicDouble value;

    public DefaultDoubleGauge(@NonNull final Config config) {
        super(config);
        value = new AtomicDouble(config.getInitialValue());
    }

    @NonNull
    @Override
    public List<SnapshotEntry> takeSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final double newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final double change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
