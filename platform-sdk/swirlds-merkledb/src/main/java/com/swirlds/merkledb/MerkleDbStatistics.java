// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb;

import com.swirlds.merkledb.config.MerkleDbConfig;
import com.swirlds.metrics.api.DoubleAccumulator;
import com.swirlds.metrics.api.FloatFormats;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.LongAccumulator;
import com.swirlds.metrics.api.Metrics;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Encapsulates statistics for an instance of a {@link MerkleDbDataSource}.
 */
public class MerkleDbStatistics {

    public static final String STAT_CATEGORY = "merkle_db";

    /**
     * Prefix for all data source related metrics
     */
    private static final String DS_PREFIX = "ds_";

    /**
     * Prefix for all files related metrics
     */
    private static final String FILES_PREFIX = "files_";

    /**
     * Prefix for all metrics related to store read queries
     */
    private static final String READS_PREFIX = "reads_";

    /**
     * Prefix for all metrics related to data flushing
     */
    private static final String FLUSHES_PREFIX = "flushes_";

    /**
     * Prefix for compaction related metrics
     */
    private static final String COMPACTIONS_PREFIX = "compactions_";

    private static final String LEVEL_PREFIX = "level_";

    /**
     * Prefix for all off-heap related metrics
     */
    private static final String OFFHEAP_PREFIX = "offheap_";

    private final MerkleDbConfig dbConfig;

    private final String label;

    /**
     * Hashes - reads / s
     */
    private LongAccumulator hashReads;

    /**
     * Leaves - reads / s
     */
    private LongAccumulator leafReads;

    /**
     * Leaf keys - reads / s
     */
    private LongAccumulator leafKeyReads;

    /**
     * Hashes store - file count
     */
    private IntegerGauge hashesStoreFileCount;

    /**
     * Hashes store - total file size in Mb
     */
    private IntegerGauge hashesStoreFileSizeMb;

    /**
     * Leaves store - file count
     */
    private IntegerGauge leavesStoreFileCount;

    /**
     * Leaves store - total file size in Mb
     */
    private IntegerGauge leavesStoreFileSizeMb;

    /**
     * Leaf keys store - file count
     */
    private IntegerGauge leafKeysStoreFileCount;

    /**
     * Leaf keys store - total file size in Mb
     */
    private IntegerGauge leafKeysStoreFileSizeMb;

    /**
     * Total file size in Mb
     */
    // Should all file sizes be doubles?
    private IntegerGauge totalFileSizeMb;

    private LongAccumulator flushHashesWritten;

    private DoubleAccumulator flushHashesStoreFileSizeMb;

    private LongAccumulator flushLeavesWritten;

    private LongAccumulator flushLeavesDeleted;

    private DoubleAccumulator flushLeavesStoreFileSizeMb;

    private LongAccumulator flushLeafKeysWritten;

    private DoubleAccumulator flushLeafKeysStoreFileSizeMb;

    /**
     * Hashes store compactions - time in ms
     */
    private final List<LongAccumulator> hashesStoreCompactionTimeMsList;

    /**
     * Hashes store compactions - saved space in Mb
     */
    private final List<DoubleAccumulator> hashesStoreCompactionSavedSpaceMbList;

    /**
     * Hashes store - cumulative file size by compaction level in Mb
     */
    private final List<DoubleAccumulator> hashesStoreFileSizeByLevelMbList;

    /**
     * Leaves store compactions - time in ms
     */
    private final List<LongAccumulator> leavesStoreCompactionTimeMsList;

    /**
     * Leaves store compactions - saved space in Mb
     */
    private final List<DoubleAccumulator> leavesStoreCompactionSavedSpaceMbList;

    /**
     * Leaves store - cumulative file size by compaction level in Mb
     */
    private final List<DoubleAccumulator> leavesStoreFileSizeByLevelMbList;

    /**
     * Leaf keys store compactions - time in ms
     */
    private final List<LongAccumulator> leafKeysStoreCompactionTimeMsList;

    /**
     * Leaf keys store compactions - saved space in Mb
     */
    private final List<DoubleAccumulator> leafKeysStoreCompactionSavedSpaceMbList;

    /**
     * Leaf keys store - cumulative file size by compaction level in Mb
     */
    private final List<DoubleAccumulator> leafKeysStoreFileSizeByLevelMbList;

    /**
     * Off-heap usage in MB of hashes store index
     */
    private IntegerGauge offHeapHashesIndexMb;

    /**
     * Off-heap usage in MB of leaves store index
     */
    private IntegerGauge offHeapLeavesIndexMb;

    /**
     * Off-heap usage in MB of object keys store bucket index
     */
    private IntegerGauge offHeapObjectKeyBucketsIndexMb;

    /**
     * Off-heap usage in MB of hashes list in RAM
     */
    private IntegerGauge offHeapHashesListMb;

    /**
     * Total data source off-heap usage in MB
     */
    private IntegerGauge offHeapDataSourceMb;

    /**
     * Create a new statistics object for a MerkleDb instances.
     *
     * @param dbConfig MerkleDb config
     * @param label the label for the virtual map
     * @throws NullPointerException in case {@code label} parameter is {@code null}
     */
    public MerkleDbStatistics(final MerkleDbConfig dbConfig, final String label) {
        this.dbConfig = dbConfig;
        Objects.requireNonNull(label, "label must not be null");
        // If the label contains ".", they are replaced with "_", since metric names may not contain "."
        this.label = label.replace('.', '_');
        hashesStoreCompactionTimeMsList = new ArrayList<>();
        hashesStoreCompactionSavedSpaceMbList = new ArrayList<>();
        hashesStoreFileSizeByLevelMbList = new ArrayList<>();
        leavesStoreCompactionTimeMsList = new ArrayList<>();
        leavesStoreCompactionSavedSpaceMbList = new ArrayList<>();
        leavesStoreFileSizeByLevelMbList = new ArrayList<>();
        leafKeysStoreCompactionTimeMsList = new ArrayList<>();
        leafKeysStoreCompactionSavedSpaceMbList = new ArrayList<>();
        leafKeysStoreFileSizeByLevelMbList = new ArrayList<>();
    }

    private static IntegerGauge buildIntegerGauge(final Metrics metrics, final String name, final String description) {
        return metrics.getOrCreate(new IntegerGauge.Config(STAT_CATEGORY, name).withDescription(description));
    }

    private static LongAccumulator buildLongAccumulator(final Metrics metrics, final String name, final String description) {
        return metrics.getOrCreate(new LongAccumulator.Config(STAT_CATEGORY, name).withInitialValue(0).withAccumulator(Long::sum).withDescription(description));
    }

    private static DoubleAccumulator buildDoubleAccumulator(final Metrics metrics, final String name, final String description) {
        return metrics.getOrCreate(new DoubleAccumulator.Config(STAT_CATEGORY, name).withInitialValue(0.0).withAccumulator(Double::sum).withDescription(description).withFormat(FloatFormats.FORMAT_9_6));
    }

    public void registerMetrics(final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countHashReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countLeafReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countLeafKeyReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashesStoreFileCount(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashesStoreFileSizeMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeafKeysStoreFileCount(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeafKeysStoreFileSizeMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeavesStoreFileCount(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeavesStoreFileSizeMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotalFileSizeMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countFlushHashesWritten(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlushHashesStoreFileSizeMb(final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countFlushLeavesWritten(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countFlushLeavesDeleted(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlushLeavesStoreFileSizeMb(final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countFlushLeafKeysWritten(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlushLeafKeysStoreFileSizeMb(final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashesStoreCompactionTimeMs(final Integer compactionLevel, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashesStoreCompactionSavedSpaceMb(final int compactionLevel, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashesStoreFileSizeByLevelMb(final int compactionLevel, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeavesStoreCompactionTimeMs(final int compactionLevel, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeavesStoreCompactionSavedSpaceMb(final int compactionLevel, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeavesStoreFileSizeByLevelMb(final int compactionLevel, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeafKeysStoreCompactionTimeMs(final int compactionLevel, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeafKeysStoreCompactionSavedSpaceMb(final int compactionLevel, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeafKeysStoreFileSizeByLevelMb(final int compactionLevel, final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffHeapLeavesIndexMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffHeapHashesIndexMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffHeapObjectKeyBucketsIndexMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffHeapHashesListMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffHeapDataSourceMb(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
