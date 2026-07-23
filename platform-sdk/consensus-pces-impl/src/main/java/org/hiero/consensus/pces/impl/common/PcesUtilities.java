// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.common;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.io.IOIterator;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.pces.config.PcesConfig;
import org.hiero.consensus.pces.config.PcesFileWriterType;

/**
 * Utilities for preconsensus events.
 */
public final class PcesUtilities {

    private static final Logger logger = LogManager.getLogger(PcesUtilities.class);

    private PcesUtilities() {
    }

    @NonNull
    public static PcesFileWriter createWriter(@NonNull final PcesFileWriterType writerType, @NonNull final Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static PcesFile compactPreconsensusEventFile(@NonNull final PcesFile originalFile, final long previousUpperBound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static PcesFile parseFile(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void compactPreconsensusEventFiles(@NonNull final Path rootPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fileSanityChecks(final boolean permitGaps, final long previousSequenceNumber, final long previousLowerBound, final long previousUpperBound, final long previousOrigin, @NonNull final Instant previousTimestamp, @NonNull final PcesFile descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Path getDatabaseDirectory(@NonNull final Configuration configuration, @NonNull final FileSystemManager fileSystemManager, @NonNull final NodeId selfId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getInitialOrigin(@NonNull final PcesFileTracker files, final long startingRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
