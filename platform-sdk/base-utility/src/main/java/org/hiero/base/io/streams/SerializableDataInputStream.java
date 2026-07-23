// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.io.streams;

import static com.hedera.pbj.runtime.Codec.DEFAULT_MAX_DEPTH;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_CLASS_ID;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_LIST_ARRAY_LENGTH;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_VERSION;
import static org.hiero.base.io.streams.SerializableStreamConstants.SERIALIZATION_PROTOCOL_VERSION;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.swirlds.base.function.CheckedFunction;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import org.hiero.base.ValueReference;
import org.hiero.base.constructable.ConstructableRegistry;
import org.hiero.base.io.SelfSerializable;
import org.hiero.base.io.SerializableDet;
import org.hiero.base.io.exceptions.ClassNotFoundException;
import org.hiero.base.io.exceptions.InvalidVersionException;

/**
 * A drop-in replacement for {@link DataInputStream}, which handles SerializableDet classes specially. It is designed
 * for use with the SerializableDet interface, and its use is described there.
 */
public class SerializableDataInputStream extends AugmentedDataInputStream {

    private static final int MAX_PBJ_RECORD_SIZE = 33554432;

    private static final Set<Integer> SUPPORTED_PROTOCOL_VERSIONS = Set.of(SERIALIZATION_PROTOCOL_VERSION);

    /**
     * A stream used to read PBJ objects
     */
    private final ReadableSequentialData readableSequentialData;

    /**
     * Creates a stream capable of deserializing serializable objects.
     *
     * @param in the specified input stream
     */
    public SerializableDataInputStream(@NonNull final InputStream in) {
        super(in);
        readableSequentialData = new ReadableStreamingData(in);
    }

    public int readProtocolVersion() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> T readSerializable(@Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> T readSerializable() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> T readSerializable(final boolean readClassId, @NonNull final Supplier<T> serializableConstructor, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> T readSerializable(final boolean readClassId, @NonNull final Supplier<T> serializableConstructor) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validateVersion(@NonNull final SerializableDet object, final int version) throws InvalidVersionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void recordClassId(final long classId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void recordClass(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Same as {@link #readSerializable(boolean, Supplier)} except that the constructor takes a class ID
     */
    @Nullable
    private <T extends SelfSerializable> T readSerializable(final boolean readClassId, @NonNull final CheckedFunction<Long, T, IOException> serializableConstructor, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        final Long classId;
        if (readClassId) {
            classId = readLong();
            if (permissibleClassIds != null && !permissibleClassIds.contains(classId)) {
                throw new IOException("Class ID " + classId + " is not in the set of permissible class IDs: " + permissibleClassIds);
            }
            recordClassId(classId);
            if (classId == NULL_CLASS_ID) {
                return null;
            }
        } else {
            classId = null;
        }
        final int version = readInt();
        if (version == NULL_VERSION) {
            return null;
        }
        final T serializable = serializableConstructor.apply(classId);
        recordClass(serializable);
        validateVersion(serializable, version);
        serializable.deserialize(this, version);
        return serializable;
    }

    public <T extends SelfSerializable> void readSerializableIterableWithSize(final int maxSize, @NonNull final Consumer<T> callback, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends SelfSerializable> void readSerializableIterableWithSize(final int maxSize, @NonNull final Consumer<T> callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends SelfSerializable> void readSerializableIterableWithSize(final int maxSize, final boolean readClassId, @NonNull final Supplier<T> serializableConstructor, @NonNull final Consumer<T> callback, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends SelfSerializable> void readSerializableIterableWithSize(final int maxSize, final boolean readClassId, @NonNull final Supplier<T> serializableConstructor, @NonNull final Consumer<T> callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a sequence of serializable objects and pass them to a callback method.
     *
     * @param size                    the number of objects to read
     * @param readClassId             if true then the class ID needs to be read
     * @param serializableConstructor a method that takes a class ID and provides a constructor
     * @param callback                the callback method where each object is passed when it is deserialized
     * @param permissibleClassIds     a set of class IDs that are allowed to be read, will throw an IOException if asked
     *                                to deserialize a class not in this set, all class IDs are permitted if null.
     *                                Ignored if readClassId is false.
     * @param <T>                     the type of the objects being deserialized
     */
    private <T extends SelfSerializable> void readSerializableIterableWithSizeInternal(final int size, final boolean readClassId, @NonNull final CheckedFunction<Long, T, IOException> serializableConstructor, @NonNull final Consumer<T> callback, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        if (serializableConstructor == null) {
            throw new IllegalArgumentException("serializableConstructor is null");
        }
        // return if size is zero while deserializing similar to serializing
        if (size == 0) {
            return;
        }
        final boolean allSameClass = readBoolean();
        final ValueReference<Long> classId = new ValueReference<>();
        final ValueReference<Integer> version = new ValueReference<>();
        for (int i = 0; i < size; i++) {
            final T next = readNextSerializableIteration(allSameClass, readClassId, classId, version, serializableConstructor, permissibleClassIds);
            callback.accept(next);
        }
    }

    @Nullable
    protected <T extends SelfSerializable> T readNextSerializableIteration(final boolean allSameClass, final boolean readClassId, @NonNull final ValueReference<Long> classId, @NonNull final ValueReference<Integer> version, @NonNull final CheckedFunction<Long, T, IOException> serializableConstructor, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> List<T> readSerializableList(final int maxListSize, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> List<T> readSerializableList(final int maxListSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> List<T> readSerializableList(final int maxListSize, final boolean readClassId, @NonNull final Supplier<T> serializableConstructor, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> List<T> readSerializableList(final int maxListSize, final boolean readClassId, @NonNull final Supplier<T> serializableConstructor) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a list of serializable objects from the stream
     *
     * @param maxListSize             maximal number of object to read
     * @param readClassId             set to true if the class ID was written to the stream
     * @param serializableConstructor a method that takes a class ID and returns a constructor
     * @param permissibleClassIds     a set of class IDs that are allowed to be read, will throw an IOException if asked
     *                                to deserialize a class not in this set, all class IDs are permitted if null.
     *                                Ignored if readClassId is false.
     * @param <T>                     the implementation of {@link SelfSerializable} used
     * @return A list of the instances of the class previously written
     * @throws IOException thrown if any IO problems occur
     */
    @Nullable
    private <T extends SelfSerializable> List<T> readSerializableList(final int maxListSize, final boolean readClassId, @NonNull final CheckedFunction<Long, T, IOException> serializableConstructor, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        final int length = readInt();
        if (length == NULL_LIST_ARRAY_LENGTH) {
            return null;
        }
        checkLengthLimit(length, maxListSize);
        // ArrayList is used by default, we can add support for different list types in the future
        final List<T> list = new ArrayList<>(length);
        if (length == 0) {
            return list;
        }
        readSerializableIterableWithSizeInternal(length, readClassId, serializableConstructor, list::add, permissibleClassIds);
        return list;
    }

    @Nullable
    public <T extends SelfSerializable> T[] readSerializableArray(@NonNull final IntFunction<T[]> arrayConstructor, final int maxListSize, final boolean readClassId, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> T[] readSerializableArray(@NonNull final IntFunction<T[]> arrayConstructor, final int maxListSize, final boolean readClassId, @NonNull final Supplier<T> serializableConstructor, @Nullable final Set<Long> permissibleClassIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public <T extends SelfSerializable> T[] readSerializableArray(@NonNull final IntFunction<T[]> arrayConstructor, final int maxListSize, final boolean readClassId, @NonNull final Supplier<T> serializableConstructor) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Looks up a constructor given a class ID.
     *
     * @param classId a requested class ID
     * @param <T>     the type of the class
     * @return a constructor for the class
     * @throws ClassNotFoundException if the class ID is not registered
     */
    @NonNull
    private static <T extends SelfSerializable> T registryConstructor(final long classId) throws IOException {
        final T rc = ConstructableRegistry.getInstance().createObject(classId);
        if (rc == null) {
            throw new ClassNotFoundException(classId);
        }
        return rc;
    }

    @NonNull
    public <T> T readPbjRecord(@NonNull final Codec<T> codec) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
