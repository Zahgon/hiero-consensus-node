// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.io.streams;

import static org.hiero.base.io.streams.SerializableStreamConstants.DEFAULT_CHECKSUM;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_INSTANT_EPOCH_SECOND;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_LIST_ARRAY_LENGTH;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.hiero.base.io.exceptions.BadIOException;
import org.hiero.base.utility.CommonUtils;

/**
 * This data input stream provides additional functionality for deserializing various basic data structures.
 */
public class AugmentedDataInputStream extends InputStream implements DataInput {

    private final DataInputStream baseStream;

    /**
     * Create an input stream capable of deserializing a variety of useful objects.
     *
     * @param in the base input stream
     */
    public AugmentedDataInputStream(@NonNull final InputStream in) {
        baseStream = new DataInputStream(in);
    }

    @Override
    public int available() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(@NonNull final byte[] b, final int off, final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(final long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public byte[] readAllBytes() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public byte[] readNBytes(final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readNBytes(@NonNull final byte[] b, final int off, final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void skipNBytes(final long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readFully(@NonNull final byte[] b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readFully(@NonNull final byte[] b, final int off, final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int skipBytes(final int n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean readBoolean() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte readByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readUnsignedByte() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short readShort() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readUnsignedShort() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char readChar() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readInt() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readLong() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float readFloat() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double readDouble() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String readUTF() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Deprecated
    @Nullable
    public String readLine() throws IOException {
        return baseStream.readLine();
    }

    @Nullable
    public byte[] readByteArray(final int maxLength, final boolean readChecksum) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public byte[] readByteArray(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public int[] readIntArray(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Integer> readIntList(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public long[] readLongArray(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Long> readLongList(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Boolean> readBooleanList(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public float[] readFloatArray(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Float> readFloatList(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public double[] readDoubleArray(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Double> readDoubleList(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String[] readStringArray(final int maxLength, final int maxStringLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<String> readStringList(final int maxLength, final int maxStringLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant readInstant() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String readNormalisedString(final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkLengthLimit(final int length, final int maxLength) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
