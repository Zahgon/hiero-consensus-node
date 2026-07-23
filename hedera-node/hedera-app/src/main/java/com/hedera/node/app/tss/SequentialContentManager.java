// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.tss;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Manages content scoped to points in an integer sequence; for example, scoped to hinTS construction ids.
 * <p>
 * Stores the content created for sequence value {@code n} in a subdirectory with that number as name.
 *
 * @param <T> the type of content
 */
public class SequentialContentManager<T> {

    private static final Logger log = LogManager.getLogger(SequentialContentManager.class);

    private static final Pattern SEQ_NO_DIR_PATTERN = Pattern.compile("\\d+");

    private final Path path;

    private final String contentDesc;

    private final String contentFileName;

    private final Supplier<T> contentSupplier;

    private final ContentReader<T> contentReader;

    private final ContentWriter<T> contentWriter;

    @FunctionalInterface
    public interface ContentReader<R> {

        @NonNull
        R readContent(@NonNull Path p) throws IOException;
    }

    @FunctionalInterface
    public interface ContentWriter<R> {

        void writeContent(@NonNull R content, @NonNull Path p) throws IOException;
    }

    public SequentialContentManager(@NonNull final Path path, @NonNull final String contentDesc, @NonNull final String contentFileName, @NonNull final Supplier<T> contentSupplier, @NonNull final ContentReader<T> contentReader, @NonNull final ContentWriter<T> contentWriter) {
        this.path = requireNonNull(path);
        this.contentDesc = contentDesc;
        this.contentFileName = requireNonNull(contentFileName);
        this.contentReader = requireNonNull(contentReader);
        this.contentWriter = requireNonNull(contentWriter);
        this.contentSupplier = requireNonNull(contentSupplier);
    }

    public T getOrCreateContent(final long seqNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T createContentFor(final long seqNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void purgeContentBefore(final long seqNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the content in the subdirectory named by the largest integer not greater than the given
     * {@code seqNo}. If such a subdirectory contains a corrupt or missing content file, returns an
     * empty optional.
     *
     * @param seqNo the sequence number
     * @return the content in the best subdirectory, or empty if none exists
     */
    private Optional<T> findLatestContentFor(final long seqNo) {
        if (!Files.isDirectory(path)) {
            return Optional.empty();
        }
        try (final var contents = Files.list(path)) {
            final var content = contents.filter(Files::isDirectory).filter(this::isContentDir).map(this::sequenceNumberOf).filter(id -> id <= seqNo).max(Long::compareTo).map(this::pathFor).flatMap(this::tryToReadContent);
            content.ifPresent(ignore -> log.info("Loaded existing {} for #{}", contentDesc, seqNo));
            return content;
        } catch (IOException e) {
            log.warn("Failed to list directories in {}", path, e);
            return Optional.empty();
        }
    }

    /**
     * Returns the sequence number of the given content directory.
     */
    private long sequenceNumberOf(final Path dir) {
        return Long.parseLong(dir.getFileName().toString());
    }

    /**
     * Returns true if the given directory is a content directory.
     */
    private boolean isContentDir(final Path dir) {
        return SEQ_NO_DIR_PATTERN.matcher(dir.getFileName().toString()).matches();
    }

    /**
     * Returns the path to the content file for the given sequence number.
     * @param seqNo the sequence number
     * @return the path to the content file
     */
    private Path pathFor(final long seqNo) {
        return path.resolve(String.valueOf(seqNo)).resolve(contentFileName);
    }

    /**
     * Writes new content to the given file path, returning the written content.
     *
     * @param p the path to write the new content
     * @return the content
     * @throws IllegalArgumentException if the content cannot be written
     */
    private T writeNewContentAt(@NonNull final Path p) {
        final var newContent = contentSupplier.get();
        try {
            contentWriter.writeContent(newContent, p);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return newContent;
    }

    /**
     * Tries to read the content from the given file path.
     *
     * @param p the file path from which to read
     * @return the content, if found
     */
    private Optional<T> tryToReadContent(@NonNull final Path p) {
        if (!Files.exists(p)) {
            return Optional.empty();
        }
        try {
            return Optional.of(contentReader.readContent(p));
        } catch (Exception e) {
            log.warn("Unable to read content from {}", p.toAbsolutePath(), e);
            return Optional.empty();
        }
    }

    /**
     * Asserts that no content exists for the given sequence number.
     * @param seqNo the sequence number
     * @throws IllegalArgumentException if content already exists
     */
    private void assertNoExtantContentFor(final long seqNo) {
        final var p = pathFor(seqNo);
        try {
            contentReader.readContent(p);
            throw new IllegalArgumentException("Content already exists for #" + seqNo + " at " + p.toAbsolutePath());
        } catch (Exception ignore) {
        }
    }

    static void rm(@NonNull final Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
