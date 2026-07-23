// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.quiescence;

import static java.util.Objects.requireNonNull;
import com.hedera.node.app.records.impl.BlockRecordManagerImpl;
import com.hedera.node.config.data.QuiescenceConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.time.InstantSource;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.LongSupplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.model.event.Event;
import org.hiero.consensus.model.quiescence.QuiescenceCommand;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.model.transaction.ConsensusTransaction;
import org.hiero.consensus.model.transaction.Transaction;

/**
 * Tracks all the information needed to determine if the system is quiescent or not. This class is thread-safe, it is
 * expected that all methods may be called concurrently from different threads.
 */
public class QuiescenceController {

    private static final Logger logger = LogManager.getLogger(QuiescenceController.class);

    private final QuiescenceConfig config;

    private final InstantSource time;

    private final LongSupplier pendingTransactionCount;

    private final AtomicReference<Instant> nextTct;

    private final AtomicLong pipelineTransactionCount;

    private final Map<Long, QuiescenceBlockTracker> blockTrackers;

    /**
     * If set, the block tracker for the in-progress block.
     */
    @Nullable
    private QuiescenceBlockTracker inProgressBlockTracker;

    /**
     * Constructs a new quiescence controller.
     *
     * @param config                  the quiescence configuration
     * @param time                    the time source
     * @param pendingTransactionCount a supplier that provides the number of transactions submitted to the node but not
     *                                yet included put into an event
     */
    public QuiescenceController(@NonNull final QuiescenceConfig config, @NonNull final InstantSource time, @NonNull final LongSupplier pendingTransactionCount) {
        this.config = requireNonNull(config);
        this.time = requireNonNull(time);
        this.pendingTransactionCount = requireNonNull(pendingTransactionCount);
        nextTct = new AtomicReference<>();
        pipelineTransactionCount = new AtomicLong(0);
        blockTrackers = new ConcurrentHashMap<>();
    }

    public void onPreHandle(@NonNull final List<Transaction> transactions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public QuiescenceBlockTracker startingBlock(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finishHandlingInProgressBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inProgressBlockTransaction(@NonNull final ConsensusTransaction txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean switchTracker(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void blockFinalized(@NonNull final QuiescenceBlockTracker blockTracker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void blockFullySigned(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void staleEvent(@NonNull final Event event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNextTargetConsensusTime(@Nullable final Instant targetConsensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void platformStatusUpdate(@NonNull final PlatformStatus platformStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public QuiescenceCommand getQuiescenceStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void disableQuiescence(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void disableQuiescence(@NonNull final Exception exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void disableQuiescence() {
        // During normal operation the count should never be negative, so we use that to indicate disabled.
        // We use Long.MIN_VALUE/2 to avoid any concurrent updates from overflowing and wrapping around to positive.
        pipelineTransactionCount.set(Long.MIN_VALUE / 2);
    }

    private static Instant tctUpdate(@Nullable final Instant currentTct, @NonNull final Instant currentConsensusTime) {
        if (currentTct == null) {
            return null;
        }
        // once consensus time passes the TCT, we want to return null to indicate that there is no TCT
        return currentConsensusTime.isAfter(currentTct) ? null : currentTct;
    }

    private void updateTransactionCount(final long delta) {
        final long updatedValue = pipelineTransactionCount.addAndGet(delta);
        if (updatedValue < 0) {
            disableQuiescence("Quiescence transaction count is negative, this indicates a bug");
        }
    }
}
