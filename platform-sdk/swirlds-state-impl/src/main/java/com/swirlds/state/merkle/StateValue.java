// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.merkle;

import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoParserTools;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.util.Objects;

/**
 * A record to store state values. These records are used by readable and writable
 * state classes to read from / write to the underlying store (virtual map).
 *
 * <p>This class is very similar, but more generic than a class with the same name
 * generated from HAPI sources, com.hedera.hapi.platform.state.StateValue. The
 * generated class is not used in the current module to avoid a compile-time
 * dependency on HAPI.
 *
 * <p>At the bytes level, these two classes must be bit to bit identical. It means,
 * bytes for a state value record serialized using {@link StateValueCodec} must be
 * identical to bytes created using HAPI StateValue and its codec. These bytes are
 * a protobuf OneOf field with ID that corresponds to the state ID, field value is
 * the domain value message. See StateValue.value OneOf definition in
 * virtual_map_state.proto for details.
 *
 * <p>This record can be used to create state values with state IDs different from
 * what are used in Hedera. Value types may also be different, not just Hedera types,
 * which is very helpful for testing.
 *
 * @param stateId state ID
 * @param value domain value object
 * @param <V> domain value type
 */
public record StateValue<V>(int stateId, @NonNull V value) {

    public static int extractStateIdFromStateValueOneOf(@NonNull final Bytes stateValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * PBJ codec to handle state value records.
     *
     * <p>This codec is similar to StateValueProtoCodec generated from HAPI sources, but
     * it doesn't check Hedera state IDs and value types, they can be arbitrary, not just
     * what is defined in virtual_map_state.proto.
     *
     * @param <V> domain value type
     */
    public static final class StateValueCodec<V> implements Codec<StateValue<V>> {

        private final int stateId;

        private final Codec<V> valueCodec;

        public StateValueCodec(final int stateId, @NonNull Codec<V> valueCodec) {
            this.stateId = stateId;
            this.valueCodec = Objects.requireNonNull(valueCodec);
        }

        @Override
        public StateValue<V> getDefaultInstance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int measureRecord(@NonNull final StateValue<V> value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(@NonNull final StateValue<V> value, @NonNull final WritableSequentialData out) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public StateValue<V> parse(@NonNull final ReadableSequentialData in, final boolean strictMode, final boolean parseUnknownFields, final int maxDepth, final int maxSize) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean fastEquals(@NonNull StateValue<V> value, @NonNull ReadableSequentialData in) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int measure(@NonNull final ReadableSequentialData in) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
