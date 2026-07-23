// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.datasource;

import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoParserTools;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.virtualmap.internal.cache.VirtualNodeCache;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

/**
 * Virtual leaf record bytes.
 *
 * <p>Key hash code is used only when a virtual leaf is stored to data source, to properly map
 * the key to HDHM bucket. When a leaf is loaded back from data source to virtual map,
 * hash code is always set to 0. It can be restored from the key, once the key is deserialized
 * from key bytes, but there should be actually no need to restore the hash code.
 *
 * <p>Protobuf schema:
 *
 * <pre>
 * message StateItem {
 *
 *     // Virtual node path
 *     optional fixed64 path = 1;
 *
 *     // Virtual key
 *     bytes key = 2;
 *
 *     // Virtual value
 *     bytes value = 3;
 * }
 * </pre>
 */
public class VirtualLeafBytes<V> {

    public static final FieldDefinition FIELD_LEAFRECORD_PATH = new FieldDefinition("path", FieldType.FIXED64, false, true, false, 1);

    public static final FieldDefinition FIELD_LEAFRECORD_KEY = new FieldDefinition("key", FieldType.BYTES, false, true, false, 2);

    public static final FieldDefinition FIELD_LEAFRECORD_VALUE = new FieldDefinition("value", FieldType.BYTES, false, true, false, 3);

    // Leaf path
    private final long path;

    // Indicate if this leaf record has been potentially moved since it was loaded from disk.
    // In some cases this field may be set to true even when the path is the same as in the
    // data source, for example, when a leaf was moved to a different path and then moved
    // again to the original path. If a record is created from scratch, not loaded, the
    // field is true. This field may be checked during data flushes to skip key to path
    // updates, when they are not needed
    private final boolean moved;

    // Leaf key
    private final Bytes keyBytes;

    // Leaf value
    private V value;

    private Codec<V> valueCodec;

    private Bytes valueBytes;

    public VirtualLeafBytes(final long path, @NonNull final Bytes keyBytes, @Nullable final V value, @Nullable Codec<V> valueCodec) {
        this(path, true, keyBytes, value, valueCodec, null);
    }

    public VirtualLeafBytes(final long path, final boolean moved, @NonNull final Bytes keyBytes, @Nullable final V value, @Nullable Codec<V> valueCodec) {
        this(path, moved, keyBytes, value, valueCodec, null);
    }

    public VirtualLeafBytes(final long path, @NonNull final Bytes keyBytes, @Nullable Bytes valueBytes) {
        this(path, true, keyBytes, null, null, valueBytes);
    }

    public VirtualLeafBytes(final long path, final boolean moved, @NonNull final Bytes keyBytes, @Nullable Bytes valueBytes) {
        this(path, moved, keyBytes, null, null, valueBytes);
    }

    private VirtualLeafBytes(final long path, final boolean moved, @NonNull final Bytes keyBytes, @Nullable final V value, @Nullable final Codec<V> valueCodec, @Nullable final Bytes valueBytes) {
        this.path = path;
        this.moved = moved;
        this.keyBytes = Objects.requireNonNull(keyBytes);
        this.value = value;
        this.valueCodec = valueCodec;
        this.valueBytes = valueBytes;
        if ((value != null) && (valueCodec == null)) {
            throw new IllegalArgumentException("Null codec for non-null value");
        }
    }

    public long path() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNewOrMoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes keyBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V value(final Codec<V> valueCodec, final int maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes valueBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualLeafBytes<V> withPath(final long newPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualLeafBytes<V> withValue(final V newValue, final Codec<V> newValueCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualLeafBytes<V> withValueBytes(final Bytes newValueBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> VirtualLeafBytes<V> parseFrom(final ReadableSequentialData in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeToForHashing(final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeKey(final WritableSequentialData out) {
        final Bytes kb = keyBytes();
        // ProtoWriterTools.writeDelimited() is not used to avoid using kb::writeTo method handle
        ProtoWriterTools.writeTag(out, FIELD_LEAFRECORD_KEY);
        out.writeVarInt(Math.toIntExact(kb.length()), false);
        kb.writeTo(out);
    }

    private void writeValue(final WritableSequentialData out) {
        // Use valueBytes instead of valueBytes() to avoid allocating a byte array
        final Bytes vb = valueBytes;
        if (vb != null) {
            // ProtoWriterTools.writeDelimited() is not used to avoid using vb::writeTo method handle
            ProtoWriterTools.writeTag(out, FIELD_LEAFRECORD_VALUE);
            out.writeVarInt(Math.toIntExact(vb.length()), false);
            vb.writeTo(out);
        } else if (value != null) {
            assert valueCodec != null;
            try {
                // ProtoWriterTools.writeDelimited() is not used to avoid using vb::writeTo method handle
                ProtoWriterTools.writeTag(out, FIELD_LEAFRECORD_VALUE);
                out.writeVarInt(valueCodec.measureRecord(value), false);
                valueCodec.write(value, out);
            } catch (final IOException z) {
                throw new UncheckedIOException("Cannot serialize leaf value", z);
            }
        }
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
