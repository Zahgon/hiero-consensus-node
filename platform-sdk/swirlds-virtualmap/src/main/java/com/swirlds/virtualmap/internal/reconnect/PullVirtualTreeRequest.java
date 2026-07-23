// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.reconnect;

import static com.hedera.pbj.runtime.ProtoParserTools.readBytes;
import static com.hedera.pbj.runtime.ProtoParserTools.readFixed64;
import static com.hedera.pbj.runtime.ProtoParserTools.readInt32;
import static com.hedera.pbj.runtime.ProtoWriterTools.sizeOfDelimited;
import static com.hedera.pbj.runtime.ProtoWriterTools.sizeOfTag;
import static com.hedera.pbj.runtime.ProtoWriterTools.writeBytes;
import static com.hedera.pbj.runtime.ProtoWriterTools.writeLong;
import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoParserTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.virtualmap.internal.Path;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.Hash;

/**
 * Used during the synchronization protocol to send data needed to reconstruct a single virtual node.
 *
 * <p>On the learner side, a request is created with a path and a hash in the old learner
 * tree (if exists), then sent to the teacher. On the teacher side, requests are deserialized
 * from the stream, and for every request a response is sent back to the learner.
 *
 * <p>Protobuf schema:
 *
 * <pre>
 * message PullVirtualTreeRequest {
 *     fixed64 path = 1;
 *     bytes hash = 2;
 * }
 * </pre>
 */
public record PullVirtualTreeRequest(// Virtual node path. If the path is Path.INVALID_PATH, it indicates that the learner will
// not send any more node requests to the teacher
long path, // Virtual node hash. If a node with the given path does not exist on the learner (path is
// outside of range), NULL_HASH is used. If the path is Path.INVALID_PATH, the hash is null
Hash hash) {

    static final FieldDefinition FIELD_PULLREQUEST_PATH = new FieldDefinition("path", FieldType.FIXED64, false, 1);

    static final FieldDefinition FIELD_PULLREQUEST_HASH = new FieldDefinition("hash", FieldType.BYTES, false, 2);

    /**
     * This constructor is used by the learner to send requests to the teacher.
     *
     * @param path the virtual node path
     * @param hash the virtual node hash, or null for the terminating request
     */
    public PullVirtualTreeRequest(final long path, @Nullable final Hash hash) {
        // Null hash for the terminating requests, non-null otherwise
        assert path == Path.INVALID_PATH || (path >= 0 && hash != null);
        assert hash == null || hash.getDigestType() == DigestType.SHA_384;
        this.path = path;
        this.hash = hash;
    }

    public int getSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(@NonNull final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static PullVirtualTreeRequest parseFrom(@NonNull final ReadableSequentialData in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
