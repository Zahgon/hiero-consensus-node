// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.quiescence;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import org.hiero.base.CompareTo;
import org.hiero.consensus.model.transaction.Transaction;

/**
 * Tracks all the information needed for quiescence for a specific block. This class is NOT thread-safe, it is expected
 * that all methods will be called from the same thread.
 */
public class QuiescenceBlockTracker {

    private final long blockNumber;

    private final QuiescenceController controller;

    private long relevantTransactionCount = 0;

    private Instant maxConsensusTime = Instant.EPOCH;

    private boolean blockFinalized = false;

    /**
     * Constructs a new block tracker.
     *
     * @param blockNumber the block number
     * @param controller  the quiescence controller
     */
    QuiescenceBlockTracker(final long blockNumber, @NonNull final QuiescenceController controller) {
        this.blockNumber = blockNumber;
        this.controller = controller;
    }

    public void blockTransaction(@NonNull final Transaction txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void consensusTimeAdvanced(@NonNull final Instant newConsensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finishedHandlingTransactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBlockNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRelevantTransactionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant getMaxConsensusTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
