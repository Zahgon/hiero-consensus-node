// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.file;

import static java.nio.file.Files.exists;
import static org.hiero.base.file.FileUtils.rethrowIO;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Organizes file creation within a specified root directory in the following structure:
 * <pre>
 * root
 * └── TMP
 * </pre>
 * The name of the directories can be provided by configuration
 * <p>
 * If the root directory already exists, it is used. Otherwise, it is created. The 'TMP' directory is always recreated.
 * <p>
 * All {@link Path}s provided by this class are handled within the same filesystem as indicated by the
 * {@code rootLocation} parameter.
 * </p>
 * <p>
 * Note: Two different instances of {@link FileSystemManager} created on the same root location can create paths
 * using the same name.
 * </p>
 */
public class FileSystemManager {

    private static final Path DEFAULT_TMP_DIR = Path.of("tmp");

    protected final Path rootPath;

    protected final Path tempPath;

    private final AtomicLong tmpFileNameIndex = new AtomicLong(0);

    /**
     * Creates a new instance with the current directory as root location and default directory name for temporary files.
     *
     * @throws UncheckedIOException if the dir structure to rootLocation cannot be created
     */
    public FileSystemManager() {
        this(Path.of("."));
    }

    /**
     * Creates a new instance with the specified root location and default directory name for temporary files.
     *
     * @param rootLocation the location to be used as root path. It should not exist.
     * @throws UncheckedIOException if the dir structure to rootLocation cannot be created
     */
    public FileSystemManager(@NonNull final Path rootLocation) {
        this(rootLocation, DEFAULT_TMP_DIR);
    }

    /**
     * Creates a new instance with the specified root location and directory name for temporary files.
     *
     * @param rootLocation the root path
     * @param tmpDirName   the name of the tmp file directory
     * @throws UncheckedIOException if the dir structure to rootLocation cannot be created
     */
    public FileSystemManager(@NonNull final Path rootLocation, @NonNull final Path tmpDirName) {
        this.rootPath = rootLocation.normalize();
        if (!exists(rootPath)) {
            rethrowIO(() -> Files.createDirectories(rootPath));
        }
        this.tempPath = rootPath.resolve(tmpDirName);
        if (exists(tempPath)) {
            rethrowIO(() -> FileUtils.deleteDirectory(tempPath));
        }
        rethrowIO(() -> Files.createDirectory(tempPath));
    }

    @NonNull
    public Path getTempPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Path resolve(@NonNull final String relativePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Path resolve(@NonNull final Path relativePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Path resolveNewTemp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Path resolveNewTemp(@Nullable final String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks that the specified {@code path} reference is "below" {@code parent} and is not {@code parent} itself.
     * throws IllegalArgumentException if this condition is not true.
     *
     * @param parent the path to check against.
     * @param path   the path to check if is
     * @return {@code path} if it represents a valid path inside {@code parent}
     * @throws IllegalArgumentException if the reference is "above" {@code parent} or is {@code parent} itself
     */
    @NonNull
    private static Path requireValidSubPathOf(@NonNull final Path parent, @NonNull final Path path) {
        final Path relativePath = parent.relativize(path);
        // Check if path is not parent itself and if is contained in parent
        if (relativePath.startsWith("") || relativePath.startsWith("..")) {
            throw new IllegalArgumentException("Requested path is cannot be converted to valid relative path inside of:" + parent);
        }
        return path;
    }
}
