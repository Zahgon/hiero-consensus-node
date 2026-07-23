// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.merkle;

import static com.hedera.pbj.runtime.ProtoConstants.WIRE_TYPE_DELIMITED;
import static com.hedera.pbj.runtime.ProtoParserTools.TAG_FIELD_OFFSET;
import static com.hedera.pbj.runtime.ProtoWriterTools.sizeOfVarInt32;
import static com.swirlds.state.merkle.StateKeyUtils.kvKey;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.binary.QueueState;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

/**
 * Utility class for working with states.
 */
public final class StateUtils {

    // This has to match virtual_map_state.proto
    public static final int STATE_VALUE_QUEUE_STATE = 8001;

    /**
     * Cache for pre-computed virtual map keys for singleton states.
     */
    private static final Bytes[] VIRTUAL_MAP_KEY_CACHE = new Bytes[65536];

    /**
     * Prevent instantiation
     */
    private StateUtils() {
    }

    public static Bytes getStateKeyForSingleton(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes getStateKeyForQueue(final int stateId, final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K> Bytes getStateKeyForKv(final int stateId, final K key, final Codec<K> keyCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StateValue<V> getStateValueForSingleton(final int stateId, final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StateValue<V> getStateValueForQueue(final int stateId, final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StateValue<QueueState> getStateValueForQueueState(final QueueState queueState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> StateValue<V> getStateValueForKv(final int stateId, final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Bytes wrapValue(final int stateId, @NonNull final Bytes rawValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Bytes unwrap(@NonNull final Bytes stateValueBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
