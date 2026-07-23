// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.impl;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Platform-implementation of {@link IntegerGauge}
 */
public class DefaultIntegerGauge extends AbstractMetric implements IntegerGauge {

    private final AtomicInteger value;

    public DefaultIntegerGauge(@NonNull final Config config) {
        super(config);
        this.value = new AtomicInteger(config.getInitialValue());
    }

    @NonNull
    @Override
    public List<SnapshotEntry> takeSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final int newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final int change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
