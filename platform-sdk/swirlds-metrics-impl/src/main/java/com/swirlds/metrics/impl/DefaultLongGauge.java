// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.impl;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.snapshot.Snapshot.SnapshotEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Platform-implementation of {@link LongGauge}
 */
public class DefaultLongGauge extends AbstractMetric implements LongGauge {

    private final AtomicLong value;

    public DefaultLongGauge(@NonNull final Config config) {
        super(config);
        this.value = new AtomicLong(config.getInitialValue());
    }

    @NonNull
    @Override
    public List<SnapshotEntry> takeSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final long newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final long change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
