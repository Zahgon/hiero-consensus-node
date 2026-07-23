// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.utilities;

import java.nio.ByteBuffer;
import org.hiero.base.crypto.DigestType;
import org.hiero.base.crypto.Hash;

/**
 * Some helpers for dealing with hashes.
 */
public final class HashTools {

    private static final int CURRENT_SERIALIZATION_VERSION = 1;

    public static final DigestType DEFAULT_DIGEST = DigestType.SHA_384;

    public static final int HASH_SIZE_BYTES = DEFAULT_DIGEST.digestLength();

    public static int getSerializationVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteBuffer hashToByteBuffer(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void hashToByteBuffer(final Hash hash, final ByteBuffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Hash byteBufferToHash(final ByteBuffer buffer, final int serializationVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HashTools() {
        throw new UnsupportedOperationException("Utility Class");
    }
}
