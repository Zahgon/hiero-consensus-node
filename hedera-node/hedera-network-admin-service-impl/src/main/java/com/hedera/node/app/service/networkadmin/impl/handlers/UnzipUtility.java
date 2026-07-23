// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.networkadmin.impl.handlers;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class to unzip a zip file.
 */
public final class UnzipUtility {

    private static final Logger log = LogManager.getLogger(UnzipUtility.class);

    private static final int BUFFER_SIZE = 4096;

    /**
     * Hard limits to reduce Zip Slip / zip-bomb risk during extraction.
     */
    private static final int MAX_ENTRIES = 10_000;

    // 10 GiB
    private static final long MAX_TOTAL_EXTRACTED_BYTES = 10L * 1024L * 1024L * 1024L;

    private static final int MAX_DEPTH = 20;

    private static final int MAX_NAME_LENGTH = 4096;

    // 2 GiB
    private static final long MAX_ENTRY_BYTES = 2L * 1024L * 1024L * 1024L;

    private UnzipUtility() {
    }

    public static void unzip(@NonNull final byte[] bytes, @NonNull final Path dstDir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void extractSingleFile(@NonNull ZipInputStream inputStream, @NonNull Path filePath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long extractSingleFileWithLimits(@NonNull final ZipInputStream inputStream, @NonNull final Path filePath, final long maxEntryBytes, final long remainingTotalBytes) throws IOException {
        long written = 0L;
        try (var bos = new BufferedOutputStream(new FileOutputStream(filePath.toFile()))) {
            final var bytesIn = new byte[BUFFER_SIZE];
            int read;
            while ((read = inputStream.read(bytesIn)) != -1) {
                if (written + read > maxEntryBytes) {
                    throw new IOException("Zip entry exceeds max allowed size (" + maxEntryBytes + " bytes): " + filePath);
                }
                if (written + read > remainingTotalBytes) {
                    throw new IOException("Zip archive exceeds max allowed extracted size (" + MAX_TOTAL_EXTRACTED_BYTES + " bytes): " + filePath);
                }
                bos.write(bytesIn, 0, read);
                written += read;
            }
        } catch (IOException e) {
            // Best-effort cleanup of partially written output
            try {
                final var f = filePath.toFile();
                if (f.exists() && !f.delete()) {
                    log.warn("Unable to delete partially extracted file {}", filePath);
                }
            } catch (Exception ignored) {
                // ignore cleanup failures
            }
            throw e;
        }
        return written;
    }

    private static void validateEntryName(final String name) throws IOException {
        if (name == null || name.isEmpty()) {
            throw new IOException("Zip entry has an empty name");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IOException("Zip entry name is too long (>" + MAX_NAME_LENGTH + " chars)");
        }
        // Reject null bytes and control characters (including newlines, tabs, DEL).
        for (int i = 0; i < name.length(); i++) {
            final char c = name.charAt(i);
            if (c == 0 || Character.isISOControl(c)) {
                throw new IOException("Zip entry name contains a control character");
            }
        }
        // Reject absolute paths and Windows drive-letter paths.
        if (name.startsWith("/") || name.startsWith("\\") || name.matches("^[A-Za-z]:[\\\\/].*")) {
            throw new IOException("Zip entry name is an absolute path");
        }
        // Reject backslashes to avoid platform-specific traversal quirks.
        if (name.indexOf('\\') != -1) {
            throw new IOException("Zip entry name contains invalid path separator");
        }
        // Reject obvious traversal attempts early (Zip Slip is also blocked via canonical-path check).
        if (name.equals("..") || name.startsWith("../") || name.contains("/../") || name.endsWith("/..")) {
            throw new IOException("Zip entry name contains path traversal");
        }
    }

    private static int normalizedRelativePathDepth(final String entryName) throws IOException {
        final var normalized = Path.of(entryName).normalize();
        if (normalized.isAbsolute()) {
            // Should already be handled by validateEntryName(), but keep this as defense-in-depth.
            throw new IOException("Zip entry name is an absolute path");
        }
        return normalized.getNameCount();
    }
}
