// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import static com.swirlds.base.units.DataUnit.UNIT_BYTES;
import static com.swirlds.base.units.DataUnit.UNIT_MEGABYTES;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.util.Objects.requireNonNull;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.pces.config.PcesConfig;
import org.hiero.consensus.pces.config.PcesFileWriterType;

/**
 * This class provides the common functionality for writing preconsensus events to disk.
 */
public class CommonPcesWriter {

    private static final Logger logger = LogManager.getLogger(CommonPcesWriter.class);

    /**
     * Keeps track of the event stream files on disk.
     */
    private final PcesFileManager fileManager;

    /**
     * The current file that is being written to. Volatile so the shutdown hook thread
     * sees the latest value written by the handle thread.
     */
    private volatile PcesMutableFile currentMutableFile;

    /**
     * The current minimum ancient indicator required to be considered non-ancient. Only read and written on the handle
     * thread. Based on the birth round of an event.
     */
    private long nonAncientBoundary = 0;

    /**
     * The desired file size, in megabytes. Is not a hard limit, it's possible that we may exceed this value by a small
     * amount (we never stop in the middle of writing an event). It's also possible that we may create files that are
     * smaller than this limit.
     */
    private final int preferredFileSizeMegabytes;

    /**
     * When creating a new file, make sure that it has at least this much capacity between the upper bound and lower
     * bound for events after the first event written to the file.
     */
    private final int minimumSpan;

    /**
     * The minimum birth round that we are required to keep around. Based on the birth round of an event.
     */
    private long minimumBirthRoundToStore;

    /**
     * A running average of the span utilization in each file. Span utilization is defined as the difference between the
     * highest ancient indicator of all events in the file and the minimum legal ancient indicator for that file.
     * Higher utilization is always better, as it means that we have a lower un-utilized span. Un-utilized span is
     * defined as the difference between the highest legal ancient indicator in a file and the highest actual ancient
     * identifier of all events in the file. The reason why we want to minimize un-utilized span is to reduce the
     * overlap between files, which in turn makes it faster to search for events with particular ancient indicator. The
     * purpose of this running average is to intelligently choose upper bound for each new file to minimize un-utilized
     * span while still meeting file size requirements.
     */
    private final LongRunningAverage averageSpanUtilization;

    /**
     * The previous span. Set to a constant at bootstrap time.
     */
    private long previousSpan;

    /**
     * If true then use {@link #bootstrapSpanOverlapFactor} to compute the upper bound new files. If false then use
     * {@link #spanOverlapFactor} to compute the upper bound for new files. Bootstrap mode is used until we create the
     * first file that exceeds the preferred file size.
     */
    private boolean bootstrapMode = true;

    /**
     * During bootstrap mode, multiply this value by the running average when deciding the upper bound for a new file
     * (i.e. the difference between the maximum and the minimum legal ancient indicator).
     */
    private final double bootstrapSpanOverlapFactor;

    /**
     * When not in boostrap mode, multiply this value by the running average when deciding the span for a new file (i.e.
     * the difference between the maximum and the minimum legal ancient indicator).
     */
    private final double spanOverlapFactor;

    /**
     * If true then all added events are new and need to be written to the stream. If false then all added events are
     * already durable and do not need to be written to the stream.
     */
    private boolean streamingNewEvents = false;

    /**
     * The type of writer to use
     */
    private final PcesFileWriterType pcesFileWriterType;

    /**
     * Constructor
     *
     * @param configuration   the configuration to use
     * @param fileManager     manages all PCES files currently on disk
     */
    public CommonPcesWriter(@NonNull final Configuration configuration, @NonNull final PcesFileManager fileManager) {
        this.fileManager = requireNonNull(fileManager, "fileManager is required");
        final PcesConfig pcesConfig = configuration.getConfigData(PcesConfig.class);
        previousSpan = pcesConfig.bootstrapSpan();
        bootstrapSpanOverlapFactor = pcesConfig.bootstrapSpanOverlapFactor();
        spanOverlapFactor = pcesConfig.spanOverlapFactor();
        minimumSpan = pcesConfig.minimumSpan();
        preferredFileSizeMegabytes = pcesConfig.preferredFileSizeMegabytes();
        // performance of FILE_CHANNEL is 150x slower on MacOS, but marginally better on Linux; it is so bad on Mac
        // that basic tests cannot pass in some cases, so we need to make it system dependent, at same time allowing
        // override if needed
        if (System.getProperty("os.name").toLowerCase().contains("mac")) {
            pcesFileWriterType = pcesConfig.macPcesFileWriterType();
        } else {
            pcesFileWriterType = pcesConfig.pcesFileWriterType();
        }
        averageSpanUtilization = new LongRunningAverage(pcesConfig.spanUtilizationRunningAverageLength());
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (currentMutableFile != null) {
                try {
                    currentMutableFile.sync();
                    currentMutableFile.close();
                    logger.info("Shutdown hook: synced and closed current PCES file");
                } catch (final IOException e) {
                    logger.error(EXCEPTION.getMarker(), "Shutdown hook: failed to sync/close PCES file", e);
                }
            }
        }, "pces-shutdown-sync"));
    }

    public void beginStreamingNewEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean registerDiscontinuity(@NonNull final Long newOriginRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateNonAncientEventBoundary(@NonNull final EventWindow nonAncientBoundary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinimumBirthRoundToStore(@NonNull final Long minimumBirthRoundToStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Close the output file.
     * <p>
     * Should only be called if {@link #currentMutableFile} is not null.
     */
    private void closeFile() {
        try {
            previousSpan = currentMutableFile.getUtilizedSpan();
            if (!bootstrapMode) {
                averageSpanUtilization.add(previousSpan);
            }
            currentMutableFile.close();
            fileManager.finishedWritingFile(currentMutableFile);
            currentMutableFile = null;
            // Not strictly required here, but not a bad place to ensure we delete
            // files incrementally (as opposed to deleting a bunch of files all at once).
            pruneOldFiles();
        } catch (final IOException e) {
            throw new UncheckedIOException("unable to prune files", e);
        }
    }

    /**
     * Delete old files from the disk.
     */
    private void pruneOldFiles() {
        if (!streamingNewEvents) {
            // Don't attempt to prune files until we are done replaying the event stream (at start up).
            // Files are being iterated on a different thread, and it isn't thread safe to prune files
            // while they are being iterated.
            return;
        }
        try {
            fileManager.pruneOldFiles(minimumBirthRoundToStore);
        } catch (final IOException e) {
            throw new UncheckedIOException("unable to prune old files", e);
        }
    }

    public boolean prepareOutputStream(@NonNull final PlatformEvent eventToWrite) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculate the span for a new file that is about to be created.
     *
     * @param minimumLowerBound            the minimum lower bound that is legal to use for the new file
     * @param nextAncientIdentifierToWrite the ancient indicator of the next event that will be written
     */
    private long computeNewFileSpan(final long minimumLowerBound, final long nextAncientIdentifierToWrite) {
        final long basisSpan = (bootstrapMode || averageSpanUtilization.isEmpty()) ? previousSpan : averageSpanUtilization.getAverage();
        final double overlapFactor = bootstrapMode ? bootstrapSpanOverlapFactor : spanOverlapFactor;
        final long desiredSpan = (long) (basisSpan * overlapFactor);
        final long minimumSpan = (nextAncientIdentifierToWrite + this.minimumSpan) - minimumLowerBound;
        return Math.max(desiredSpan, minimumSpan);
    }

    public boolean isStreamingNewEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNonAncientBoundary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PcesMutableFile getCurrentMutableFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeCurrentMutableFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void syncCurrentFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
