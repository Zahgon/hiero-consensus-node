// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.impl.producers.formats.v6;

import static com.hedera.hapi.streams.schema.SidecarFileSchema.SIDECAR_RECORDS;
import static com.hedera.node.app.records.impl.producers.BlockRecordFormat.TAG_TYPE_BITS;
import static com.hedera.node.app.records.impl.producers.BlockRecordFormat.WIRE_TYPE_DELIMITED;
import com.hedera.hapi.streams.SidecarType;
import com.hedera.hapi.streams.TransactionSidecarRecord;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.EnumSet;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.hiero.base.crypto.HashingOutputStream;

/**
 * An incremental sidecar file writer that writes a single {@link TransactionSidecarRecord} at a time. It also maintains
 * a hash as it is going that can be fetched at the end after closing. A single {@link SidecarWriterV6} represents one
 * sidecar file and has a life-span of writing a single file.
 */
final class SidecarWriterV6 implements AutoCloseable {

    /**
     * The maximum size of a sidecar file in bytes
     */
    private final int maxSideCarSizeInBytes;

    /**
     * The HashingOutputStream does not propagate close() to its delegate,
     * so we need to manually call close() on the stream it wraps.
     */
    private final OutputStream hashingDelegateStream;

    /**
     * HashingOutputStream for hashing the file contents
     */
    private final HashingOutputStream hashingOutputStream;

    /**
     * WritableStreamingData we are data writing to, that goes into the file
     */
    private final WritableStreamingData outputStream;

    /**
     * Set of the types of sidecar records that are in this file
     */
    private final EnumSet<SidecarType> sidecarTypes = EnumSet.noneOf(SidecarType.class);

    /**
     * The hash of the file contents, computed in close
     */
    private Bytes hash = null;

    /**
     * The number of uncompressed bytes written to this file
     */
    private long bytesWritten;

    private final int id;

    /**
     * Creates a new incremental sidecar file writer on a new file.
     *
     * @param file path to the file to write
     * @param maxSideCarSizeInBytes the maximum size of a sidecar file in bytes before compression
     * @throws IOException If there was a problem creating the file
     */
    SidecarWriterV6(@NonNull final Path file, final int maxSideCarSizeInBytes, final int id) throws IOException {
        this.id = id;
        this.maxSideCarSizeInBytes = maxSideCarSizeInBytes;
        // create parent directories if needed
        Files.createDirectories(file.getParent());
        // create digest for hashing the file contents
        MessageDigest wholeFileDigest;
        try {
            wholeFileDigest = MessageDigest.getInstance("SHA-384");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        // create streams
        final var fout = Files.newOutputStream(file);
        GZIPOutputStream gout = new GZIPOutputStream(fout);
        hashingDelegateStream = gout;
        hashingOutputStream = new HashingOutputStream(wholeFileDigest, gout);
        BufferedOutputStream bout = new BufferedOutputStream(hashingOutputStream);
        outputStream = new WritableStreamingData(bout);
    }

    public int id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean writeTransactionSidecarRecord(@NonNull final TransactionSidecarRecord.SidecarRecordsOneOfType sidecarType, @NonNull final Bytes transactionSidecarRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Bytes fileHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<SidecarType> types() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
