// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.snapshot;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.nio.file.Files.exists;
import static java.nio.file.Files.isDirectory;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.config.PathsConfig;
import org.hiero.consensus.model.node.NodeId;

/**
 * Utility methods for determining the path of signed states on disk.
 */
public class SignedStateFilePath {

    private static final Logger logger = LogManager.getLogger();

    private final FileSystemManager fileSystemManager;

    private final String mainClassName;

    private final NodeId selfId;

    private final String swirldName;

    /**
     * Create a new instance of this class.
     *
     * @param fileSystemManager the file system manager to use for writing signed states and associated data. The root
     *                          location of the file system manager must be set to the location where signed states
     *                          should be saved according to {@link PathsConfig#savedStateDir}.
     */
    public SignedStateFilePath(@NonNull final FileSystemManager fileSystemManager, @NonNull final String mainClassName, @NonNull final NodeId selfId, @NonNull final String swirldName) {
        this.fileSystemManager = fileSystemManager;
        this.mainClassName = mainClassName;
        this.selfId = selfId;
        this.swirldName = swirldName;
    }

    /**
     * <p>
     * Get the directory that contains saved states for a particular app.
     * </p>
     *
     * <pre>
     * e.g. data/saved/com.swirlds.foobar
     *      |--------| |----------------|
     *          |             |
     *          |         mainClassName
     *          |
     *       location where
     *       states are saved
     * </pre>
     *
     * @return the path of a directory, may not exist
     */
    @NonNull
    private Path getSignedStatesDirectoryForApp() {
        return fileSystemManager.resolve(mainClassName);
    }

    @NonNull
    public Path getSignedStatesDirectoryForSwirld() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Path getSignedStateDirectory(final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("resource")
    @NonNull
    public List<SavedStateInfo> getSavedStateFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<SavedStateInfo> getSavedStateFiles(final Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
