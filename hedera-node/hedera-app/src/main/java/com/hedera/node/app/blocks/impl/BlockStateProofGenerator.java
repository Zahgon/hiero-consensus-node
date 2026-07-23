// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl;

import com.hedera.hapi.block.stream.MerklePath;
import com.hedera.hapi.block.stream.SiblingNode;
import com.hedera.hapi.block.stream.StateProof;
import com.hedera.hapi.block.stream.TssSignedBlockProof;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.binary.SiblingHash;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.stream.Streams;
import org.hiero.base.crypto.Hash;

/**
 * Generator for state proofs used in indirect block proofs.
 * This class encapsulates the logic for constructing merkle paths needed to prove
 * blocks that precede the latest signed block.
 */
public class BlockStateProofGenerator {

    /**
     * The unsigned block sibling count includes the pending/unsigned block's timestamp
     */
    public static final int UNSIGNED_BLOCK_SIBLING_COUNT = BlockStreamManagerImpl.NUM_SIBLINGS_PER_BLOCK + 1;

    /**
     * The signed block sibling count doesn't include the signed block's timestamp
     */
    public static final int SIGNED_BLOCK_SIBLING_COUNT = BlockStreamManagerImpl.NUM_SIBLINGS_PER_BLOCK;

    /**
     * Each block's state proof consists of exactly three Merkle paths: the timestamp of the signed block,
     * previous block's hash + sibling hashes forming the path to the right sibling of the timestamp of the
     * signed block, and a trivial final parent path for the signed block's root
     */
    public static final int EXPECTED_MERKLE_PATH_COUNT = 3;

    /**
     * Index to the Merkle path containing hashes from the previous block's root to the right sibling of the
     * block's timestamp
     */
    public static final int BLOCK_CONTENTS_PATH_INDEX = 1;

    /**
     * Index to the final Merkle path representing the root hash of the signed block
     */
    public static final int FINAL_MERKLE_PATH_INDEX = 2;

    /**
     * Index indicating the end of the merkle path chain
     */
    public static final int FINAL_NEXT_PATH_INDEX = -1;

    public static StateProof generateStateProof(@NonNull final PendingBlock currentPendingBlock, final long latestSignedBlockNumber, final Bytes latestSignedBlockSignature, final Timestamp latestSignedBlockTimestamp, @NonNull final Stream<PendingBlock> remainingPendingBlocks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
