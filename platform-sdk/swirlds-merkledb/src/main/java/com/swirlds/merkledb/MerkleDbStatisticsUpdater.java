// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb;

import static com.swirlds.base.units.UnitConstants.BYTES_TO_MEBIBYTES;
import com.swirlds.merkledb.collections.OffHeapUser;
import com.swirlds.merkledb.config.MerkleDbConfig;
import com.swirlds.merkledb.files.DataFileReader;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.LongSummaryStatistics;
import java.util.function.IntConsumer;
import org.hiero.consensus.metrics.FunctionGauge;

/**
 * This class is responsible for updating statistics for a MerkleDb instance.
 */
public class MerkleDbStatisticsUpdater {

    private static final FunctionGauge.Config<Long> COUNT_OF_OPEN_DATABASES_CONFIG = new FunctionGauge.Config<>(MerkleDbStatistics.STAT_CATEGORY, "merkledb_count", Long.class, MerkleDbDataSource::getCountOfOpenDatabases).withDescription("the number of MerkleDb instances that have been created but not" + " released").withFormat("%d");

    private final MerkleDbStatistics statistics;

    public MerkleDbStatisticsUpdater(@NonNull final MerkleDbConfig config, @NonNull final String tableName) {
        statistics = new MerkleDbStatistics(config, tableName);
    }

    public void registerMetrics(final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setFlushLeafKeysStoreFileSize(final DataFileReader newLeafKeysFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setFlushLeavesStoreFileSize(final DataFileReader newLeafKeysFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setFlushHashesStoreFileSize(final DataFileReader newHashesFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int updateHashesStoreFileStats(final MerkleDbDataSource dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates leaves store file stats: file count and total size in Mb.
     *
     * @return leaves store file size, Mb
     */
    private int updateLeavesStoreFileStats(final MerkleDbDataSource dataSource) {
        final LongSummaryStatistics leafDataFileSizeStats = dataSource.getKeyValueStore().getFilesSizeStatistics();
        statistics.setLeavesStoreFileCount((int) leafDataFileSizeStats.getCount());
        final int fileSizeInMb = (int) (leafDataFileSizeStats.getSum() * BYTES_TO_MEBIBYTES);
        statistics.setLeavesStoreFileSizeMb(fileSizeInMb);
        return fileSizeInMb;
    }

    /**
     * Updates leaf keys store file stats: file count and total size in Mb. No-op if keys are
     * longs and stored in a LongList rather than in a store on disk.
     *
     * @return leaf keys store file size, Mb
     */
    private int updateLeafKeysStoreFileStats(final MerkleDbDataSource dataSource) {
        if (dataSource.getKeyToPath() != null) {
            final LongSummaryStatistics leafKeyFileSizeStats = dataSource.getKeyToPath().getFilesSizeStatistics();
            statistics.setLeafKeysStoreFileCount((int) leafKeyFileSizeStats.getCount());
            final int fileSizeInMb = (int) (leafKeyFileSizeStats.getSum() * BYTES_TO_MEBIBYTES);
            statistics.setLeafKeysStoreFileSizeMb(fileSizeInMb);
            return fileSizeInMb;
        }
        return 0;
    }

    void updateStoreFileStats(final MerkleDbDataSource dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void updateOffHeapStats(final MerkleDbDataSource dataSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countLeafReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countLeafKeyReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countHashReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countFlushLeavesWritten() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countFlushLeafKeysWritten() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countFlushLeavesDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void countFlushHashesWritten() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int updateOffHeapStat(final OffHeapUser offHeapUser, final IntConsumer updateFunction) {
        final int usage = (int) (offHeapUser.getOffHeapConsumption() * BYTES_TO_MEBIBYTES);
        updateFunction.accept(usage);
        return usage;
    }

    void setLeafKeysStoreCompactionTimeMs(Integer compactionLevel, Long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLeafKeysStoreCompactionSavedSpaceMb(Integer compactionLevel, Double savedSpace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLeafKeysStoreFileSizeByLevelMb(Integer compactionLevel, Double savedSpace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setHashesStoreCompactionTimeMs(Integer compactionLevel, Long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setHashesStoreCompactionSavedSpaceMb(Integer compactionLevel, Double savedSpace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setHashesStoreFileSizeByLevelMb(Integer compactionLevel, Double savedSpace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLeavesStoreCompactionTimeMs(Integer compactionType, Long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLeavesStoreCompactionSavedSpaceMb(Integer compactionType, Double savedSpace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLeavesStoreFileSizeByLevelMb(Integer compactionType, Double savedSpace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
