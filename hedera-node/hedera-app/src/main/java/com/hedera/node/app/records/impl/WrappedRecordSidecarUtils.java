// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.impl;

import static com.hedera.hapi.streams.schema.SidecarFileSchema.SIDECAR_RECORDS;
import static com.hedera.node.app.records.impl.producers.BlockRecordFormat.TAG_TYPE_BITS;
import static com.hedera.node.app.records.impl.producers.BlockRecordFormat.WIRE_TYPE_DELIMITED;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.streams.HashAlgorithm;
import com.hedera.hapi.streams.HashObject;
import com.hedera.hapi.streams.SidecarFile;
import com.hedera.hapi.streams.SidecarMetadata;
import com.hedera.hapi.streams.SidecarType;
import com.hedera.hapi.streams.TransactionSidecarRecord;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.HashingOutputStream;

/**
 * Utilities that must match v6 sidecar writer semantics.
 */
public final class WrappedRecordSidecarUtils {

    private WrappedRecordSidecarUtils() {
    }

    public record SidecarBundles(List<SidecarFile> sidecarFiles, List<SidecarMetadata> sidecarMetadata) {
    }

    public static SidecarBundles buildSidecarBundles(@NonNull final List<TransactionSidecarRecord> records, final int maxSideCarSizeInBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void emitSidecarBundle(final List<SidecarFile> sidecarFiles, final List<SidecarMetadata> sidecarMetadata, final int id, final List<TransactionSidecarRecord> currentFileRecords, final Set<SidecarType> currentTypes) {
        final var file = new SidecarFile(new ArrayList<>(currentFileRecords));
        final Bytes fileHash = sidecarFileHashAsWrittenByV6(currentFileRecords);
        sidecarFiles.add(file);
        sidecarMetadata.add(new SidecarMetadata(new HashObject(HashAlgorithm.SHA_384, (int) fileHash.length(), fileHash), id, List.copyOf(currentTypes)));
    }

    static Bytes sidecarFileHashAsWrittenByV6(@NonNull final List<TransactionSidecarRecord> records) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
