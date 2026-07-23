// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.datasource;

import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoParserTools;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import org.hiero.base.crypto.Hash;

/**
 * A record that contains a path and a hash. It serves for both node types, internal and leaf.
 *
 * <p>Protobuf schema:
 *
 * <pre>
 * message HashRecord {
 *
 *     // Virtual node path
 *     optional fixed64 path = 1;
 *
 *     // Hash. Always DigestType.SHA_384 for now
 *     bytes hash = 2;
 * }
 * </pre>
 *
 * @param path the path of the node
 * @param hash the hash of the node
 */
@Deprecated
public record VirtualHashRecord(long path, Hash hash) {

    public static final FieldDefinition FIELD_HASHRECORD_PATH = new FieldDefinition("path", FieldType.FIXED64, false, true, false, 1);

    public static final FieldDefinition FIELD_HASHRECORD_HASH = new FieldDefinition("hash", FieldType.BYTES, false, true, false, 2);

    public VirtualHashRecord(long path) {
        this(path, null);
    }

    public static VirtualHashRecord parseFrom(final ReadableSequentialData in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
