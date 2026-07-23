// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.io.streams;

import static org.hiero.base.io.streams.SerializableStreamConstants.BOOLEAN_BYTES;
import static org.hiero.base.io.streams.SerializableStreamConstants.CLASS_ID_BYTES;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_CLASS_ID;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_LIST_ARRAY_LENGTH;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_VERSION;
import static org.hiero.base.io.streams.SerializableStreamConstants.SERIALIZATION_PROTOCOL_VERSION;
import static org.hiero.base.io.streams.SerializableStreamConstants.VERSION_BYTES;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.hiero.base.io.FunctionalSerialize;
import org.hiero.base.io.SelfSerializable;
import org.hiero.base.io.SerializableDet;
import org.hiero.base.io.SerializableWithKnownLength;

/**
 * A drop-in replacement for {@link DataOutputStream}, which handles SerializableDet classes specially.
 * It is designed for use with the SerializableDet interface, and its use is described there.
 */
public class SerializableDataOutputStream extends AugmentedDataOutputStream {

    /**
     * A stream used to write PBJ objects
     */
    private final WritableSequentialData writableSequentialData;

    /**
     * Creates a new data output stream to write data to the specified
     * underlying output stream. The counter <code>written</code> is
     * set to zero.
     *
     * @param out the underlying output stream, to be saved for later use.
     * @see java.io.FilterOutputStream#out
     */
    public SerializableDataOutputStream(@NonNull final OutputStream out) {
        super(out);
        writableSequentialData = new WritableStreamingData(out);
    }

    public void writeProtocolVersion() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeSerializable(@Nullable final SelfSerializable serializable, final boolean writeClassId, @NonNull final FunctionalSerialize serializeMethod) throws IOException {
        if (serializable == null) {
            if (writeClassId) {
                writeLong(NULL_CLASS_ID);
            } else {
                writeInt(NULL_VERSION);
            }
            return;
        }
        writeClassIdVersion(serializable, writeClassId);
        serializeMethod.serialize(this);
    }

    public void writeSerializable(@NonNull final SelfSerializable serializable, final boolean writeClassId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends SelfSerializable> void writeSerializableIterableWithSize(@NonNull final Iterator<T> iterator, final int size, final boolean writeClassId, final boolean allSameClass) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends SelfSerializable> void writeSerializableList(@Nullable final List<T> list, final boolean writeClassId, final boolean allSameClass) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends SelfSerializable> void writeSerializableArray(@Nullable final T[] array, final boolean writeClassId, final boolean allSameClass) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends SerializableWithKnownLength> int getSerializedLength(@Nullable final T[] array, final boolean writeClassId, final boolean allSameClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends SerializableWithKnownLength> int getInstanceSerializedLength(@Nullable final T data, final boolean writeVersion, final boolean writeClassId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void writeClassIdVersion(@NonNull final SerializableDet serializable, final boolean writeClassId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> long writePbjRecord(@NonNull final T record, @NonNull final Codec<T> codec) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
