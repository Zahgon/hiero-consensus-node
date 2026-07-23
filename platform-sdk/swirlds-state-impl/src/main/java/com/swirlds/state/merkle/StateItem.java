// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.merkle;

import static com.hedera.pbj.runtime.ProtoWriterTools.sizeOfTag;
import static com.hedera.pbj.runtime.ProtoWriterTools.sizeOfVarInt32;
import static com.hedera.pbj.runtime.ProtoWriterTools.writeDelimited;
import static java.lang.StrictMath.toIntExact;
import static java.util.Objects.requireNonNull;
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
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;

/**
 * A record to store state items.
 *
 * <p>This class is very similar to a class with the same name
 * generated from HAPI sources, com.hedera.hapi.platform.state.StateItem. The
 * generated class is not used in the current module to avoid a compile-time
 * dependency on HAPI.
 *
 * <p>At the bytes level, these two classes must be bit to bit identical. It means,
 * bytes for a state value record serialized using {@link StateItem.StateItemCodec} must be
 * identical to bytes created using HAPI StateItem and its codec. See StateValue definition in
 * virtual_map_state.proto for details.
 *
 * @param key key bytes
 * @param value state value object wrapping a domain value object
 */
public record StateItem(@NonNull Bytes key, @NonNull Bytes value) {

    public static final Codec<StateItem> CODEC = new StateItemCodec();

    public StateItem {
        requireNonNull(key, "Null key");
        requireNonNull(value, "Null value");
    }

    /**
     * Protobuf Codec for StateItem model object. Generated based on protobuf schema.
     */
    public static final class StateItemCodec implements Codec<StateItem> {

        static final FieldDefinition FIELD_KEY = new FieldDefinition("keyBytes", FieldType.BYTES, false, 2);

        static final FieldDefinition FIELD_VALUE = new FieldDefinition("valueBytes", FieldType.BYTES, false, 3);

        @NonNull
        public StateItem parse(@NonNull final ReadableSequentialData input, final boolean strictMode, final boolean parseUnknownFields, final int maxDepth, final int maxSize) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static int extractFieldNum(ReadableSequentialData input) throws ParseException {
            final int tag = input.readVarInt(false);
            final int wireType = tag & ProtoConstants.TAG_WIRE_TYPE_MASK;
            if (wireType != ProtoConstants.WIRE_TYPE_DELIMITED.ordinal()) {
                throw new ParseException("StateItem key wire type mismatch: expected=" + ProtoConstants.WIRE_TYPE_DELIMITED.ordinal() + ", actual=" + wireType);
            }
            return tag >> ProtoParserTools.TAG_FIELD_OFFSET;
        }

        private static Bytes readBytes(ReadableSequentialData input, FieldDefinition fieldDefinition) throws ParseException {
            final ProtoConstants wireType = ProtoWriterTools.wireType(fieldDefinition);
            if (wireType != ProtoConstants.WIRE_TYPE_DELIMITED) {
                throw new ParseException("StateItem key wire type mismatch: expected=" + ProtoConstants.WIRE_TYPE_DELIMITED.ordinal() + ", actual=" + wireType);
            }
            Bytes keyBytes;
            final int keySize = input.readVarInt(false);
            if (keySize == 0) {
                keyBytes = Bytes.EMPTY;
            } else {
                keyBytes = input.readBytes(keySize);
            }
            return keyBytes;
        }

        public void write(@NonNull StateItem data, @NonNull final WritableSequentialData out) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int measure(@NonNull final ReadableSequentialData input) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int measureRecord(StateItem item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean fastEquals(@NonNull StateItem item, @NonNull ReadableSequentialData input) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public StateItem getDefaultInstance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
