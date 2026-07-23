// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.utilities;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;

public final class MerkleDbFileUtils {

    private MerkleDbFileUtils() {
    }

    public static int completelyRead(final ReadableByteChannel fileChannel, final ByteBuffer dstBuffer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteBuffer readFromFileChannel(final FileChannel fileChannel, final int bytesToRead) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int completelyRead(final FileChannel fileChannel, final ByteBuffer dstBuffer, final long startPosition) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int completelyWrite(@NonNull final WritableByteChannel fileChannel, @NonNull final ByteBuffer srcBuffer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int completelyWrite(final FileChannel fileChannel, final ByteBuffer srcBuffer, final long startPosition) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long completelyTransferFrom(final FileChannel dstChannel, final ReadableByteChannel srcChannel, final long dstPosition, final long maxBytesToTransfer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
