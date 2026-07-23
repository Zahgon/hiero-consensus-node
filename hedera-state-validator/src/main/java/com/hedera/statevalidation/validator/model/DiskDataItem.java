// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator.model;

import com.hedera.pbj.runtime.io.buffer.Bytes;

/**
 * Immutable data item read from a MerkleDB data file for validation processing.
 *
 * @param type the MerkleDB data type
 * @param bytes the serialized data content
 * @param location the packed data location (file index + byte offset)
 */
public record DiskDataItem(Type type, Bytes bytes, long location) {

    /**
     * MerkleDB data file types used in the validation pipeline.
     */
    public enum Type {

        /**
         * Path to Key/Value - contains {@code VirtualLeafBytes}
         */
        P2KV,
        /**
         * Chunk ID to Chunk - contains {@code VirtualHashChunk}
         */
        ID2C,
        /**
         * Key to Path - contains HDHM {@code Bucket} entries
         */
        K2P,
        /**
         * Sentinel value signaling processor threads to terminate
         */
        TERMINATOR
    }

    public static DiskDataItem poisonPill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPoisonPill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
