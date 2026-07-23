// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static java.util.Objects.requireNonNull;
import com.swirlds.base.time.Time;
import com.swirlds.base.units.UnitConstants;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.pces.config.PcesConfig;

/**
 * <p>
 * This object tracks a group of event files.
 * </p>
 *
 * <p>
 * This object is not thread safe.
 * </p>
 */
public class PcesFileManager {

    private static final Logger logger = LogManager.getLogger(PcesFileManager.class);

    /**
     * This constant can be used when the caller wants all events, regardless of the lower bound.
     */
    public static final long NO_LOWER_BOUND = -1;

    /**
     * Provides the wall clock time.
     */
    private final Time time;

    private final PcesMetrics metrics;

    /**
     * The root directory where event files are stored.
     */
    private final Path databaseDirectory;

    /**
     * The current origin round.
     */
    private long currentOrigin;

    /**
     * The minimum amount of time that must pass before a file becomes eligible for deletion.
     */
    private final Duration minimumRetentionPeriod;

    /**
     * The size of all tracked files, in bytes.
     */
    private long totalFileByteCount = 0;

    private final PcesFileTracker files;

    /**
     * Constructor
     *
     * @param files             the files to track
     * @param databaseDirectory the directory where new files will be created
     * @param startingRound     the round number of the initial state of the system
     * @throws IOException if there is an error reading the files
     */
    public PcesFileManager(@NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final PcesFileTracker files, @NonNull final Path databaseDirectory, final long startingRound) throws IOException {
        if (startingRound < 0) {
            throw new IllegalArgumentException("starting round must be non-negative");
        }
        final PcesConfig preconsensusEventStreamConfig = configuration.getConfigData(PcesConfig.class);
        this.time = requireNonNull(time);
        this.files = requireNonNull(files);
        this.metrics = new PcesMetrics(metrics);
        this.minimumRetentionPeriod = preconsensusEventStreamConfig.minimumRetentionPeriod();
        this.databaseDirectory = requireNonNull(databaseDirectory);
        this.currentOrigin = PcesUtilities.getInitialOrigin(files, startingRound);
        initializeMetrics();
    }

    /**
     * Initialize metrics given the files currently on disk.
     */
    private void initializeMetrics() throws IOException {
        totalFileByteCount = files.getTotalFileByteCount();
        if (files.getFileCount() > 0) {
            metrics.getPreconsensusEventFileOldestIdentifier().set(files.getFirstFile().getLowerBound());
            metrics.getPreconsensusEventFileYoungestIdentifier().set(files.getLastFile().getUpperBound());
            final Duration age = Duration.between(files.getFirstFile().getTimestamp(), time.now());
            metrics.getPreconsensusEventFileOldestSeconds().set(age.toSeconds());
        } else {
            metrics.getPreconsensusEventFileOldestIdentifier().set(NO_LOWER_BOUND);
            metrics.getPreconsensusEventFileYoungestIdentifier().set(NO_LOWER_BOUND);
            metrics.getPreconsensusEventFileOldestSeconds().set(0);
        }
        updateFileSizeMetrics();
    }

    /**
     * Get the sequence number that should be allocated next.
     *
     * @return the sequence number that should be allocated next
     */
    private long getNextSequenceNumber() {
        if (files.getFileCount() == 0) {
            return 0;
        }
        return files.getLastFile().getSequenceNumber() + 1;
    }

    public void registerDiscontinuity(final long newOriginRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PcesFile getNextFileDescriptor(final long lowerBound, final long upperBound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finishedWritingFile(@NonNull final PcesMutableFile file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pruneOldFiles(final long lowerBoundToKeep) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update metrics with the latest data on file size.
     */
    private void updateFileSizeMetrics() {
        metrics.getPreconsensusEventFileCount().set(files.getFileCount());
        metrics.getPreconsensusEventFileTotalSizeGB().set(totalFileByteCount * UnitConstants.BYTES_TO_GIBIBYTES);
        if (files.getFileCount() > 0) {
            metrics.getPreconsensusEventFileAverageSizeMB().set(((double) totalFileByteCount) / files.getFileCount() * UnitConstants.BYTES_TO_MEBIBYTES);
        }
    }
}
