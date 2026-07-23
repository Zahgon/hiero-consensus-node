// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.exports;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.zip.GZIPInputStream;

/**
 * Minimal utility denoting the compression algorithm used throughout the project and utility
 * methods for reading the compressed files.
 */
public class FileCompressionUtils {

    /**
     * Maximum allowed decompressed payload size when inflating a GZIP file into memory.
     *
     * <p>Note: Since this utility returns a {@code byte[]}, the effective in-memory limit cannot
     * exceed {@link Integer#MAX_VALUE}. Any configured limit above that is still enforced as
     * {@code Integer.MAX_VALUE - 8} to avoid integer/array overflow issues.
     */
    // 10 GiB
    private static final long MAX_DECOMPRESSED_BYTES = 10L * 1024L * 1024L * 1024L;

    private static final long MAX_IN_MEMORY_BYTES = Math.min(MAX_DECOMPRESSED_BYTES, (long) Integer.MAX_VALUE - 8L);

    private FileCompressionUtils() {
    }

    public static byte[] readUncompressedFileBytes(final Path authorizedDir, final String fileLoc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void validateGzipHeader(final BufferedInputStream bufferedInputStream, final String fileLoc) throws IOException {
        // GZIP header: ID1=0x1f, ID2=0x8b, CM=0x08 (deflate)
        bufferedInputStream.mark(3);
        final int id1 = bufferedInputStream.read();
        final int id2 = bufferedInputStream.read();
        final int cm = bufferedInputStream.read();
        bufferedInputStream.reset();
        if (id1 == -1 || id2 == -1 || cm == -1) {
            throw new IOException("File is empty or too short to be a valid GZIP file: " + fileLoc);
        }
        if (id1 != 0x1f || id2 != 0x8b || cm != 0x08) {
            throw new IOException("Invalid GZIP header for file " + fileLoc);
        }
    }
}
