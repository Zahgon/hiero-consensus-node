// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.merkle;

import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.IntegerAccumulator;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.LongAccumulator;
import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.Metrics;
import java.util.Objects;

/**
 * Encapsulates statistics for a virtual map.
 */
public class VirtualMapStatistics {

    public static final String STAT_CATEGORY = "virtual_map";

    /**
     * Metric name prefix for all virtual map metric names
     */
    private static final String VMAP_PREFIX = "vmap_";

    /**
     * Prefix for all metrics related to virtual map queries
     */
    private static final String QUERIES_PREFIX = "queries_";

    /**
     * Prefix for all lifecycle related metric names
     */
    private static final String LIFECYCLE_PREFIX = "lifecycle_";

    /**
     * Virtual Map name
     */
    private final String label;

    /**
     * Virtual map entities - total number
     */
    private LongGauge size;

    /**
     * Virtual map entities - adds / s
     */
    private LongAccumulator addedEntities;

    /**
     * Virtual map entities - updates / s
     */
    private LongAccumulator updatedEntities;

    /**
     * Virtual map entities - deletes / s
     */
    private LongAccumulator removedEntities;

    /**
     * Virtual map entities - reads / s
     */
    private LongAccumulator readEntities;

    /**
     * Estimated virtual node cache size, bytes
     */
    private LongGauge nodeCacheSizeB;

    /**
     * Number of virtual root copies in the pipeline
     */
    private IntegerGauge pipelineSize;

    /**
     * Flush backpressure duration, ms
     */
    private IntegerAccumulator flushBackpressureMs;

    /**
     * Family size backpressure duration, ms
     */
    private IntegerAccumulator familySizeBackpressureMs;

    /**
     * The average time to merge virtual map copy to the next copy, ms
     */
    private LongAccumulator mergeDurationMs;

    /**
     * The average time to flush virtual map copy to disk (to data source), ms
     */
    private LongAccumulator flushDurationMs;

    /**
     * The number of virtual root node copy flushes to data source
     */
    private Counter flushCount;

    /**
     * The average time to hash virtual map copy, ms
     */
    private LongAccumulator hashDurationMs;

    private static LongAccumulator buildLongAccumulator(final Metrics metrics, final String name, final String description) {
        return metrics.getOrCreate(new LongAccumulator.Config(STAT_CATEGORY, name).withInitialValue(0).withAccumulator(Long::sum).withDescription(description));
    }

    private static IntegerAccumulator buildIntegerAccumulator(final Metrics metrics, final String name, final String description) {
        return metrics.getOrCreate(new IntegerAccumulator.Config(STAT_CATEGORY, name).withInitialValue(0).withAccumulator(Integer::sum).withDescription(description));
    }

    /**
     * Create a new statistics instance for a virtual map family.
     *
     * @param label
     * 		the label for the virtual map
     * @throws NullPointerException in case {@code label} parameter is {@code null}
     */
    public VirtualMapStatistics(final String label) {
        Objects.requireNonNull(label, "label must not be null");
        // "." may not appear in metric names
        this.label = label.replace('.', '_');
    }

    public void registerMetrics(final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize(final long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countAddedEntities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countUpdatedEntities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countRemovedEntities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countReadEntities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeCacheSize(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPipelineSize(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordFlushBackpressureMs(final int backpressureMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordFamilySizeBackpressureMs(final int backpressureMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordMerge(final long mergeDurationMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordFlush(final long flushDurationMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordHash(final long hashDurationMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
