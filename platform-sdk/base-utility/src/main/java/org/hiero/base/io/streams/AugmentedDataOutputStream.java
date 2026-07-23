// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.io.streams;

import static org.hiero.base.io.streams.SerializableStreamConstants.DEFAULT_CHECKSUM;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_INSTANT_EPOCH_SECOND;
import static org.hiero.base.io.streams.SerializableStreamConstants.NULL_LIST_ARRAY_LENGTH;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.Instant;
import java.util.List;
import org.hiero.base.utility.CommonUtils;

/**
 * This data output stream provides additional functionality for serializing various basic data structures.
 */
public class AugmentedDataOutputStream extends DataOutputStream {

    public AugmentedDataOutputStream(@NonNull final OutputStream out) {
        super(out);
    }

    public void writeByteArray(@Nullable final byte[] data, final boolean writeChecksum) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeByteArray(@Nullable final byte[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeIntArray(@Nullable final int[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeIntList(@Nullable final List<Integer> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLongArray(@Nullable final long[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLongList(@Nullable final List<Long> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBooleanList(@Nullable final List<Boolean> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloatArray(@Nullable final float[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloatList(@Nullable final List<Float> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDoubleArray(@Nullable final double[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDoubleList(@Nullable final List<Double> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStringArray(@Nullable final String[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStringList(@Nullable final List<String> data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeNormalisedString(@Nullable final String s) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInstant(@Nullable final Instant instant) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getArraySerializedLength(@Nullable final long[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getArraySerializedLength(@Nullable final int[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getArraySerializedLength(@Nullable final byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getArraySerializedLength(@Nullable final byte[] data, final boolean writeChecksum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
