// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.api.snapshot;

import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.Metric.ValueType;
import java.util.List;
import java.util.Objects;

/**
 * An instance of {@code Snapshot} contains the data of a single snapshot of a {@link Metric}.
 */
public record Snapshot(Metric metric, List<SnapshotEntry> entries) {

    public static Snapshot of(final SnapshotableMetric metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * As single entry within a {@code Snapshot}
     *
     * @param valueType the {@link ValueType} of this entry
     * @param value     the actual value
     */
    public record SnapshotEntry(ValueType valueType, Object value) {
    }
}
