// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl;

import static com.hedera.node.app.hapi.utils.CommonUtils.hashOfAll;
import static com.hedera.node.app.hapi.utils.CommonUtils.sha384HashOf;
import static com.hedera.node.app.hapi.utils.CommonUtils.sha384HashOfAll;
import static com.hedera.node.app.records.impl.BlockRecordInfoUtils.HASH_SIZE;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.MessageDigest;

/**
 * Utility methods for block implementation.
 */
public class BlockImplUtils {

    public static final byte[] LEAF_PREFIX = { 0x0 };

    public static final Bytes LEAF_PREFIX_BYTES = Bytes.wrap(LEAF_PREFIX);

    public static final byte[] SINGLE_CHILD_INTERNAL_NODE_PREFIX = { 0x1 };

    public static final byte[] INTERNAL_NODE_PREFIX = { 0x2 };

    public static final Bytes INTERNAL_NODE_PREFIX_BYTES = Bytes.wrap(INTERNAL_NODE_PREFIX);

    /**
     * Prevent instantiation
     */
    private BlockImplUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static Bytes appendHash(@NonNull final Bytes hash, @NonNull final Bytes hashes, final int maxHashes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes combine(@NonNull final Bytes leftHash, @NonNull final Bytes rightHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] combine(@NonNull final byte[] leftHash, @NonNull final byte[] rightHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] hashLeaf(@NonNull final byte[] leafData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes hashLeaf(@NonNull final Bytes leafData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes hashLeaf(@NonNull final MessageDigest digest, @NonNull final Bytes leafData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] hashLeaf(@NonNull final MessageDigest digest, @NonNull final byte[] leafData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes hashInternalNodeSingleChild(@NonNull final Bytes hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes hashInternalNode(@NonNull final Bytes leftHash, @NonNull final byte[] rightHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes hashInternalNode(@NonNull final Bytes leftHash, @NonNull final Bytes rightHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] hashInternalNode(@NonNull final byte[] leftHash, @NonNull final byte[] rightHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] hashInternalNode(@NonNull final MessageDigest digest, @NonNull final byte[] leftHash, @NonNull final byte[] rightHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
