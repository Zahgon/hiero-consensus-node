// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * A snapshot of all metrics in a {@link MetricRegistry} at a specific point in time, allowing iteration over {@link MetricSnapshot}s.
 */
public final class MetricRegistrySnapshot implements Iterable<MetricSnapshot> {

    private final ConcurrentLinkedQueue<MetricSnapshot> snapshots = new ConcurrentLinkedQueue<>();

    @NonNull
    @Override
    public Iterator<MetricSnapshot> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    synchronized MetricRegistrySnapshot update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addMetricSnapshot(MetricSnapshot metricSnapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
