// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static org.hiero.consensus.pces.impl.common.PcesFileManager.NO_LOWER_BOUND;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.structures.RandomAccessDeque;

/**
 * Tracks preconsensus event files currently on disk.
 */
public class PcesFileTracker {

    private static final Logger logger = LogManager.getLogger(PcesFileTracker.class);

    /**
     * The initial size of the ring buffer used to track event files.
     */
    private static final int INITIAL_RING_BUFFER_SIZE = 1024;

    /**
     * Tracks all files currently on disk.
     */
    private final RandomAccessDeque<PcesFile> files = new RandomAccessDeque<>(INITIAL_RING_BUFFER_SIZE);

    /**
     * Constructor.
     */
    public PcesFileTracker() {
    }

    public PcesFile getFirstFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PcesFile getLastFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PcesFile removeFirstFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PcesFile removeLastFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFileCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalFileByteCount() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFile(@NonNull final PcesFile file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PcesFile getFile(final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFile(final int index, @NonNull final PcesFile file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PcesMultiFileIterator getEventIterator(final long lowerBound, final long startingRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Iterator<PcesFile> getFileIterator(final long lowerBound, final long originRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator<PcesFile> getFileIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFirstRelevantFileIndex(final long originRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
