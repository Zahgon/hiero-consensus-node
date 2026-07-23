// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.io;

import java.io.IOException;
import java.util.Objects;
import org.hiero.base.FastCopyable;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;

/**
 * A long that is serializable.
 */
public class SerializableLong implements Comparable<SerializableLong>, FastCopyable, SelfSerializable {

    public static final long CLASS_ID = 0x70deca6058a40bc6L;

    private static class ClassVersion {

        public static final int ORIGINAL = 1;
    }

    private long value;

    /**
     * Create a new SerializableLong and set its value.
     *
     * @param value
     * 		the value for this object
     */
    public SerializableLong(final long value) {
        this.value = value;
    }

    /**
     * Create a new SerializableLong with a value of 0.
     */
    public SerializableLong() {
    }

    @SuppressWarnings("unchecked")
    @Override
    public SerializableLong copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(final SerializableLong that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAndIncrement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getAndDecrement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void serialize(SerializableDataOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deserialize(SerializableDataInputStream in, int version) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getClassId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
