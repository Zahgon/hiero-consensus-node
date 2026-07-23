// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files;

import static com.swirlds.base.units.UnitConstants.BYTES_TO_MEBIBYTES;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.MERKLE_DB;
import static com.swirlds.merkledb.files.DataFileCommon.formatSizeBytes;
import static com.swirlds.merkledb.files.DataFileCommon.getSizeOfFiles;
import static com.swirlds.merkledb.files.DataFileCommon.getSizeOfFilesByPath;
import static com.swirlds.merkledb.files.DataFileCommon.logCompactStats;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.swirlds.base.units.UnitConstants;
import com.swirlds.merkledb.KeyRange;
import com.swirlds.merkledb.collections.CASableLongIndex;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * This class is responsible for performing compaction of data files in a {@link DataFileCollection}.
 * Compaction runs in the background and can be paused and resumed with {@link #pauseCompaction()}
 * and {@link #resumeCompaction()} to prevent compaction from interfering with snapshots.
 *
 * <p>Each instance is used for a single compaction run (one level of one store). The
 * {@code MerkleDbCompactionCoordinator} creates a fresh instance per task
 * because each instance carries its own {@link #snapshotCompactionLock}, writer, and reader state.
 */
public class DataFileCompactor {

    private static final Logger logger = LogManager.getLogger(DataFileCompactor.class);

    /**
     * This is the compaction level that non-compacted files have.
     */
    public static final int INITIAL_COMPACTION_LEVEL = 0;

    /**
     * Name of the file store to compact. This is used for logging and metrics.
     */
    private final String storeName;

    /**
     * The data file collection to compact.
     */
    private final DataFileCollection dataFileCollection;

    /**
     * Index to update during compaction.
     */
    private final CASableLongIndex index;

    /**
     * A function that will be called to report the duration of the compaction.
     */
    @Nullable
    private final BiConsumer<Integer, Long> reportDurationMetricFunction;

    /**
     * A function that will be called to report the amount of space saved by the compaction.
     */
    @Nullable
    private final BiConsumer<Integer, Double> reportSavedSpaceMetricFunction;

    /**
     * A function that will be called to report the amount of space used by the compaction level.
     */
    @Nullable
    private final BiConsumer<Integer, Double> reportFileSizeByLevelMetricFunction;

    /**
     * A function that updates statistics of total usage of disk space and off-heap space.
     */
    @Nullable
    private final Runnable updateTotalStatsFunction;

    /**
     * A lock used for synchronization between snapshots and compactions. While a compaction is in
     * progress, it runs on its own without any synchronization. However, a few critical sections
     * are protected with this lock: to create a new compaction writer/reader when compaction is
     * started, to copy data items to the current writer and update the corresponding index item,
     * and to close the compaction writer. This mechanism allows snapshots to effectively put
     * compaction on hold, which is critical as snapshots should be as fast as possible, while
     * compactions are just background processes.
     */
    private final Lock snapshotCompactionLock = new ReentrantLock();

    /**
     * Start time of the current compaction, or null if compaction isn't running
     */
    private final AtomicReference<Instant> currentCompactionStartTime = new AtomicReference<>();

    /**
     * Current data file writer during compaction, or null if compaction isn't running. The writer
     * is created at compaction start. If compaction is interrupted by a snapshot, the writer is
     * closed before the snapshot, and then a new writer / new file is created after the snapshot is
     * taken.
     */
    private final AtomicReference<DataFileWriter> currentWriter = new AtomicReference<>();

    /**
     * Current data file reader for the compaction writer above.
     */
    private final AtomicReference<DataFileReader> currentReader = new AtomicReference<>();

    /**
     * The list of new files created during compaction. Usually, all files to process are compacted
     * to a single new file, but if compaction is interrupted by a snapshot, there may be more than
     * one file created.
     */
    private final List<Path> newCompactedFiles = new ArrayList<>();

    /**
     * Indicates whether compaction is in progress at the time when {@link #pauseCompaction()}
     * is called. This flag is then checked in {@link #resumeCompaction()} to start a new
     * compacted file or not. This field is synchronized using {@link #snapshotCompactionLock}.
     */
    private boolean compactionWasInProgress = false;

    /**
     * This variable keeps track of the compaction level that was in progress at the time when
     * it was suspended. Once the compaction is resumed, this level is used to start a new
     * compacted file, and then it's reset to 0. This field is synchronized using
     * {@link #snapshotCompactionLock}.
     */
    private int compactionLevelInProgress = 0;

    /**
     * A flag used to interrupt this compaction task rather than using {@link Thread#interrupt()}.
     * This flag is set in {@link #interruptCompaction()} and checked periodically in the main
     * compaction loop.
     */
    private volatile boolean interruptFlag = false;

    /**
     * @param dataFileCollection                 data file collection to compact
     * @param index                              index to update during compaction
     * @param reportDurationMetricFunction       function to report how long compaction took, in ms
     * @param reportSavedSpaceMetricFunction     function to report how much space was compacted, in Mb
     * @param reportFileSizeByLevelMetricFunction function to report space used by level, in Mb
     * @param updateTotalStatsFunction           updates statistics of total disk and off-heap usage
     */
    public DataFileCompactor(final DataFileCollection dataFileCollection, CASableLongIndex index, @Nullable final BiConsumer<Integer, Long> reportDurationMetricFunction, @Nullable final BiConsumer<Integer, Double> reportSavedSpaceMetricFunction, @Nullable final BiConsumer<Integer, Double> reportFileSizeByLevelMetricFunction, @Nullable Runnable updateTotalStatsFunction) {
        this.storeName = dataFileCollection.getStoreName();
        this.dataFileCollection = dataFileCollection;
        this.index = index;
        this.reportDurationMetricFunction = reportDurationMetricFunction;
        this.reportSavedSpaceMetricFunction = reportSavedSpaceMetricFunction;
        this.reportFileSizeByLevelMetricFunction = reportFileSizeByLevelMetricFunction;
        this.updateTotalStatsFunction = updateTotalStatsFunction;
    }

    public DataFileCollection getDataFileCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean compactSingleLevel(final List<DataFileReader> filesToCompact, final int targetLevel) throws IOException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean filesToCompactBelongToCollection(List<DataFileReader> filesToCompact) {
        Set<DataFileReader> allFileReaders = new HashSet<>(dataFileCollection.getAllCompletedFiles());
        for (DataFileReader dataFileReader : filesToCompact) {
            if (!allFileReaders.contains(dataFileReader)) {
                return false;
            }
        }
        return true;
    }

    List<Path> compactFiles(@NonNull final CASableLongIndex index, @NonNull final List<? extends DataFileReader> filesToCompact, final int targetCompactionLevel) throws IOException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Opens a new file for writing during compaction. This method is called when compaction is
     * started. If compaction is interrupted and resumed by data source snapshot using {@link
     * #pauseCompaction()} and {@link #resumeCompaction()}, a new file is created for writing using
     * this method before compaction is resumed.
     * <p>
     * This method must be called under snapshot/compaction lock.
     *
     * @throws IOException If an I/O error occurs
     */
    private void startNewCompactionFile(int compactionLevel) throws IOException {
        final Instant startTime = currentCompactionStartTime.get();
        assert startTime != null;
        final DataFileWriter newFileWriter = dataFileCollection.newDataFile(startTime, compactionLevel);
        currentWriter.set(newFileWriter);
        final Path newFileCreated = newFileWriter.getPath();
        newCompactedFiles.add(newFileCreated);
        final DataFileMetadata newFileMetadata = newFileWriter.getMetadata();
        final DataFileReader newFileReader = dataFileCollection.addNewDataFileReader(newFileCreated, newFileMetadata);
        currentReader.set(newFileReader);
        logger.debug(MERKLE_DB.getMarker(), "[{}] New compaction file, newFile={}", storeName, newFileReader.getIndex());
    }

    /**
     * Closes the current compaction file. This method is called in the end of compaction process,
     * and also before a snapshot is taken to make sure the current file is fully written and safe
     * to include to snapshots.
     * <p>
     * This method must be called under snapshot/compaction lock.
     *
     * @throws IOException If an I/O error occurs
     */
    private void finishCurrentCompactionFile() throws IOException {
        final DataFileWriter writer = currentWriter.get();
        writer.close();
        currentWriter.set(null);
        final DataFileReader reader = currentReader.get();
        if (writer.getMetadata().getItemsCount() == 0) {
            // Nothing was written — discard the empty file
            logger.info(MERKLE_DB.getMarker(), "[{}] Discarding empty compaction file, fileNum={}", storeName, reader.getIndex());
            dataFileCollection.deleteFiles(List.of(reader));
            newCompactedFiles.remove(writer.getPath());
        } else {
            reader.updateMetadata(writer.getMetadata());
            reader.setFileCompleted();
            logger.info(MERKLE_DB.getMarker(), "[{}] Compaction file written, fileNum={}", storeName, reader.getIndex());
        }
        currentReader.set(null);
    }

    public void pauseCompaction() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resumeCompaction() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void interruptCompaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // A helper method to avoid using a lambda in compactFiles()
    public boolean notInterrupted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reportFileSizeByLevel(List<DataFileReader> allCompletedFiles) {
        if (reportFileSizeByLevelMetricFunction != null) {
            final Map<Integer, List<DataFileReader>> readersByLevel = allCompletedFiles.stream().collect(Collectors.groupingBy(r -> r.getMetadata().getCompactionLevel()));
            for (final Map.Entry<Integer, List<DataFileReader>> entry : readersByLevel.entrySet()) {
                reportFileSizeByLevelMetricFunction.accept(entry.getKey(), getSizeOfFiles(entry.getValue()) * BYTES_TO_MEBIBYTES);
            }
        }
    }
}
