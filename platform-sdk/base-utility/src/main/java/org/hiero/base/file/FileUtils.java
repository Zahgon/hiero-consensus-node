// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.file;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STATE_TO_DISK;
import static java.nio.file.Files.exists;
import static java.nio.file.StandardCopyOption.ATOMIC_MOVE;
import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.io.IOConsumer;
import org.hiero.base.io.IORunnable;
import org.hiero.base.io.IOSupplier;
import org.hiero.base.io.streams.SerializableDataOutputStream;

/**
 * Utility methods for file operations.
 */
public final class FileUtils {

    private static final Logger logger = LogManager.getLogger(FileUtils.class);

    private FileUtils() {
    }

    public static void rethrowIO(@NonNull final IORunnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static <T> T rethrowIO(@NonNull final IOSupplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Path getAbsolutePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Path getAbsolutePath(@NonNull final String pathDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Path getAbsolutePath(@NonNull final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void delete(@NonNull final Path pathToDelete) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDirectory(@NonNull final Path directoryToBeDeleted) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDirectoryAndLog(@NonNull final Path directoryToBeDeleted) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void hardLinkTree(@NonNull final Path source, @NonNull final Path destination) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void throwIfFileExists(@Nullable final Path... files) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void executeAndRename(@NonNull final Path directory, @NonNull final Path tmpDirectory, @NonNull final IOConsumer<Path> operation) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeAndFlush(@NonNull final Path file, @NonNull final IOConsumer<SerializableDataOutputStream> writeMethod) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static List<Path> findFiles(@NonNull final Path dir, @NonNull final String suffix) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteFiles(@NonNull final Path dir, @NonNull final String suffix) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void moveDirectory(@NonNull final Path source, @NonNull final Path target) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyDirectory(@NonNull final Path source, @NonNull final Path target) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void rename(@NonNull final Path source, @NonNull final String newName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path searchFileUpwards(@NonNull final String filename, final int maxTries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
