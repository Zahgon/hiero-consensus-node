// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * A snapshot of a {@link Metric} at a point in time, containing its {@link MeasurementSnapshot}s.
 */
public final class MetricSnapshot implements MetricInfo, Iterable<MeasurementSnapshot> {

    private final Metric metric;

    private final ConcurrentLinkedQueue<MeasurementSnapshot> measurementSnapshots;

    public MetricSnapshot(Metric metric) {
        this.metric = metric;
        this.measurementSnapshots = new ConcurrentLinkedQueue<>();
    }

    void addMeasurementSnapshot(MeasurementSnapshot measurementSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public MetricType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String unit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String description() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<Label> staticLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<String> dynamicLabelNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Iterator<MeasurementSnapshot> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
