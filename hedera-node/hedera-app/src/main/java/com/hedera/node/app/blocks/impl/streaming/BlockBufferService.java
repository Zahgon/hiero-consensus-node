// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.block.internal.BufferedBlock;
import com.hedera.hapi.block.stream.BlockItem;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.node.app.metrics.BlockStreamMetrics;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockBufferConfig;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.config.types.StreamMode;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Manages the state and lifecycle of blocks being streamed to block nodes.
 * This class is responsible for:
 * <ul>
 *     <li>Maintaining the block states in a buffer</li>
 *     <li>Handling backpressure when the buffer is saturated</li>
 *     <li>Pruning the buffer based on max buffer size and saturation</li>
 * </ul>
 */
@Singleton
public class BlockBufferService {

    private static final Logger logger = LogManager.getLogger(BlockBufferService.class);

    private static final Duration DEFAULT_WORKER_INTERVAL = Duration.ofSeconds(1);

    private static final int DEFAULT_BUFFER_SIZE = 150;

    /**
     * Buffer that stores recent blocks. This buffer is unbounded, however it is technically capped because back
     * pressure will prevent blocks from being created. Generally speaking, the buffer should contain only blocks that
     * are recent (that are within the configured {@link BlockBufferConfig#maxBlocks() number}) and have yet to be
     * acknowledged. There may be cases where older blocks still exist in the buffer if they are unacknowledged, but
     * once they are acknowledged they will be pruned the next time {@link #openBlock(long)} is invoked.
     */
    private final ConcurrentMap<Long, BlockState> blockBuffer = new ConcurrentHashMap<>();

    /**
     * This tracks the earliest block number in the buffer.
     */
    private final AtomicLong earliestBlockNumber = new AtomicLong(Long.MIN_VALUE);

    /**
     * This tracks the highest block number that has been acknowledged by the connected block node. This is kept
     * separately instead of individual acknowledgement tracking on a per-block basis because it is possible that after
     * a block node reconnects, it (being the block node) may have processed blocks from another consensus node that are
     * newer than the blocks processed by this consensus node.
     */
    private final AtomicLong highestAckedBlockNumber = new AtomicLong(Long.MIN_VALUE);

    /**
     * Guard to skip redundant concurrent persist operations. When a periodic persist and a freeze
     * persist overlap, the second one is skipped since the first is already writing the same data.
     */
    private final AtomicBoolean isPersistInProgress = new AtomicBoolean(false);

    /**
     * Executor that is used to schedule buffer pruning and triggering backpressure if needed.
     */
    private ScheduledExecutorService execSvc;

    /**
     * Global CompletableFuture reference that is used to apply backpressure via {@link #ensureNewBlocksPermitted()}. If
     * the completed future has a value of {@code true}, then it means that the buffer is no longer saturated and no
     * blocking/backpressure is needed. If the value is {@code false} then it means this future was completed but
     * another one took its place and backpressure is still enabled.
     */
    private final AtomicReference<CompletableFuture<Boolean>> backpressureCompletableFutureRef = new AtomicReference<>();

    /**
     * Guards access to {@link #acknowledgementFutures}.
     */
    private final Object acknowledgementFuturesLock = new Object();

    /**
     * Futures waiting for the acknowledgement watermark to reach a given block number.
     */
    private final NavigableMap<Long, List<CompletableFuture<Void>>> acknowledgementFutures = new TreeMap<>();

    /**
     * The most recent produced block number (i.e. the last block to be opened). A value of -1 indicates that no blocks
     * have been open/produced yet.
     */
    private final AtomicLong lastProducedBlockNumber = new AtomicLong(-1);

    /**
     * Mechanism to retrieve configuration properties related to block-node communication.
     */
    private final ConfigProvider configProvider;

    /**
     * Metrics API for block stream-specific metrics.
     */
    private final BlockStreamMetrics blockStreamMetrics;

    /**
     * The most recent buffer pruning result.
     */
    private final AtomicReference<PruneResult> lastPruningResultRef = new AtomicReference<>(PruneResult.NIL);

    /**
     * Flag indicating whether the buffer transitioned from fully saturated to not, but we are still waiting to reach
     * the recovery threshold.
     */
    private boolean awaitingRecovery = false;

    /**
     * Utility for managing reading and writing block buffer to disk.
     */
    private final BlockBufferIO bufferIO;

    /**
     * Flag indicating if the buffer service has been started.
     */
    private final AtomicBoolean isStarted = new AtomicBoolean(false);

    /**
     * Creates a new BlockBufferService with the given configuration.
     *
     * @param configProvider the configuration provider
     * @param blockStreamMetrics metrics factory for monitoring block streaming
     */
    @Inject
    public BlockBufferService(@NonNull final ConfigProvider configProvider, @NonNull final BlockStreamMetrics blockStreamMetrics) {
        this.configProvider = configProvider;
        this.blockStreamMetrics = blockStreamMetrics;
        this.bufferIO = new BlockBufferIO(bufferConfig().bufferDirectory(), maxReadDepth());
    }

    /**
     * @return the current {@link BlockStreamConfig} instance
     */
    @NonNull
    private BlockStreamConfig bsConfig() {
        return configProvider.getConfiguration().getConfigData(BlockStreamConfig.class);
    }

    /**
     * @return the current {@link BlockBufferConfig} instance
     */
    @NonNull
    private BlockBufferConfig bufferConfig() {
        return configProvider.getConfiguration().getConfigData(BlockBufferConfig.class);
    }

    private boolean isGrpcStreamingEnabled() {
        return bsConfig().streamToBlockNodes();
    }

    private boolean isBackpressureEnabled() {
        return bsConfig().streamMode() == StreamMode.BLOCKS && isGrpcStreamingEnabled();
    }

    @Nullable
    public BlockBufferStatus latestBufferStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the interval in which the block buffer periodic operations will be invoked
     */
    private Duration workerTaskInterval() {
        final Duration interval = bufferConfig().workerInterval();
        if (interval.isNegative() || interval.isZero()) {
            return DEFAULT_WORKER_INTERVAL;
        } else {
            return interval;
        }
    }

    /**
     * @return the configured maximum number of buffered blocks
     */
    private int maxBufferedBlocks() {
        final int maxBufferedBlocks = bufferConfig().maxBlocks();
        return maxBufferedBlocks <= 0 ? DEFAULT_BUFFER_SIZE : maxBufferedBlocks;
    }

    /**
     * @return the buffer saturation level that once exceeded, proactive measures (i.e. switching block nodes) will be
     * taken to attempt buffery recovery
     */
    private double actionStageThreshold() {
        final double threshold = bufferConfig().actionStageThreshold();
        return Math.max(0.0D, threshold);
    }

    /**
     * @return the level of buffer saturation that needs to be achieved after back pressure is enabled before it will be
     * disabled. For example, if the threshold is 60.0, then once back pressure is engaged
     */
    private double recoveryThreshold() {
        final double threshold = bufferConfig().recoveryThreshold();
        return Math.max(0.0D, threshold);
    }

    /**
     * @return the max allowed depth of nested protobuf messages
     */
    private int maxReadDepth() {
        return configProvider.getConfiguration().getConfigData(BlockStreamConfig.class).maxReadDepth();
    }

    public void openBlock(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addItem(final long blockNumber, @NonNull final BlockItem blockItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void closeBlock(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public BlockState getBlockState(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAcked(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public CompletableFuture<Void> acknowledgedThroughFuture(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLatestAcknowledgedBlock(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void completeAcknowledgementFutures(final long highestBlock) {
        final List<CompletableFuture<Void>> futuresToComplete = new ArrayList<>();
        synchronized (acknowledgementFuturesLock) {
            final var completedFutures = acknowledgementFutures.headMap(highestBlock, true);
            completedFutures.values().forEach(futuresToComplete::addAll);
            completedFutures.clear();
        }
        futuresToComplete.forEach(future -> future.complete(null));
    }

    private void completeAcknowledgementFuturesExceptionally(@NonNull final Throwable cause) {
        requireNonNull(cause);
        final List<CompletableFuture<Void>> futuresToComplete = new ArrayList<>();
        synchronized (acknowledgementFuturesLock) {
            acknowledgementFutures.values().forEach(futuresToComplete::addAll);
            acknowledgementFutures.clear();
        }
        futuresToComplete.forEach(future -> future.completeExceptionally(cause));
    }

    public long getLastBlockNumberProduced() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getHighestAckedBlockNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getEarliestAvailableBlockNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ensureNewBlocksPermitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Loads the latest block buffer from disk, if one exists.
     */
    private void loadBufferFromDisk() {
        if (!bufferConfig().isBufferPersistenceEnabled()) {
            return;
        }
        final List<BufferedBlock> blocks;
        try {
            blocks = bufferIO.read();
        } catch (final IOException e) {
            logger.error("Failed to read block buffer from disk!", e);
            return;
        }
        if (blocks.isEmpty()) {
            logger.info("Block buffer will not be repopulated (reason: no blocks found on disk)");
            return;
        }
        logger.info("Block buffer is being restored from disk (blocksRead: {})", blocks.size());
        for (final BufferedBlock bufferedBlock : blocks) {
            final BlockState block = new BlockState(bufferedBlock.blockNumber());
            bufferedBlock.block().items().forEach(block::addItem);
            final Timestamp closedTimestamp = bufferedBlock.closedTimestamp();
            final Instant closedInstant = Instant.ofEpochSecond(closedTimestamp.seconds(), closedTimestamp.nanos());
            final Timestamp openedTimestamp = bufferedBlock.openedTimestamp();
            final Instant openedInstant = Instant.ofEpochSecond(openedTimestamp.seconds(), openedTimestamp.nanos());
            logger.debug("Reconstructed block {} from disk and closed at {}", bufferedBlock.blockNumber(), closedInstant);
            block.closeBlock(closedInstant);
            block.setOpenedTimestamp(openedInstant);
            if (bufferedBlock.isAcknowledged()) {
                setLatestAcknowledgedBlock(bufferedBlock.blockNumber());
            }
            if (blockBuffer.putIfAbsent(bufferedBlock.blockNumber(), block) != null) {
                logger.debug("Block {} was read from disk but it was already in the buffer; ignoring block from disk", bufferedBlock.blockNumber());
            }
        }
    }

    public void persistBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Persists any unacknowledged blocks to disk, if block buffer persistence is enabled. This method differs from
     * {@link #persistBuffer()} in that this method does not contain checks of whether streaming is enabled and whether
     * the buffer service is started. This means this method, unlike the public one, can be invoked during shutdown
     * when the buffer service is in a terminal state (i.e. {@link #isStarted} is set to false.)
     */
    private void persistBufferImpl() {
        if (!bufferConfig().isBufferPersistenceEnabled()) {
            return;
        }
        if (!isPersistInProgress.compareAndSet(false, true)) {
            logger.debug("Persistence request skipped; another persist is already in progress");
            return;
        }
        try {
            // collect all closed blocks which are not acked yet
            final List<BlockState> blocksToPersist = blockBuffer.values().stream().filter(BlockState::isClosed).filter(blockState -> blockState.blockNumber() > highestAckedBlockNumber.get()).toList();
            if (blocksToPersist.isEmpty()) {
                logger.info("No unacked blocks in the buffer to persist");
                return;
            }
            bufferIO.write(blocksToPersist, highestAckedBlockNumber.get());
            logger.info("Block buffer persisted to disk (blocksWritten: {})", blocksToPersist.size());
        } catch (final RuntimeException | IOException e) {
            logger.error("Failed to write block buffer to disk!", e);
        } finally {
            isPersistInProgress.set(false);
        }
    }

    /**
     * Prunes the block buffer deterministically by always removing the oldest acknowledged blocks first
     * until the buffer size is within the configured limit. Also computes saturation based on the number of
     * unacknowledged blocks.
     */
    @NonNull
    private PruneResult pruneBuffer() {
        final long highestBlockAcked = highestAckedBlockNumber.get();
        final int maxBufferSize = maxBufferedBlocks();
        int numPruned = 0;
        int numChecked = 0;
        int numPendingAck = 0;
        int numInProgress = 0;
        long newEarliestBlock = Long.MAX_VALUE;
        long newLatestBlock = Long.MIN_VALUE;
        // Create a sorted snapshot of keys so the pruning order is oldest-first
        final List<Long> orderedBuffer = new ArrayList<>(blockBuffer.keySet());
        // ascending (oldest first)
        Collections.sort(orderedBuffer);
        int size = blockBuffer.size();
        for (final long blockNumber : orderedBuffer) {
            final BlockState block = blockBuffer.get(blockNumber);
            ++numChecked;
            if (block.closedTimestamp() == null) {
                ++numInProgress;
                newEarliestBlock = Math.min(newEarliestBlock, blockNumber);
                newLatestBlock = Math.max(newLatestBlock, blockNumber);
                // the block is not finished yet, so skip checking it
                continue;
            }
            final boolean shouldPrune;
            if (!isBackpressureEnabled()) {
                // If backpressure is disabled, remove blocks based solely on the maximum buffer size
                shouldPrune = (size > maxBufferSize);
            } else {
                // If backpressure is enabled, only prune acknowledged blocks when over capacity
                shouldPrune = (size > maxBufferSize && blockNumber <= highestBlockAcked);
            }
            if (shouldPrune) {
                blockBuffer.remove(blockNumber);
                ++numPruned;
                --size;
            } else {
                // Track all unacknowledged blocks
                if (blockNumber > highestBlockAcked) {
                    ++numPendingAck;
                }
                // Keep track of the earliest and the latest remaining blocks
                newEarliestBlock = Math.min(newEarliestBlock, blockNumber);
                newLatestBlock = Math.max(newLatestBlock, blockNumber);
            }
        }
        // update the earliest block number after pruning
        newEarliestBlock = newEarliestBlock == Long.MAX_VALUE ? Long.MIN_VALUE : newEarliestBlock;
        newLatestBlock = newLatestBlock == Long.MIN_VALUE ? -1 : newLatestBlock;
        earliestBlockNumber.set(newEarliestBlock);
        blockStreamMetrics.recordNumberOfBlocksPruned(numPruned);
        blockStreamMetrics.recordBufferOldestBlock(newEarliestBlock == Long.MIN_VALUE ? -1 : newEarliestBlock);
        blockStreamMetrics.recordBufferNewestBlock(newLatestBlock);
        return new PruneResult(Instant.now(), maxBufferSize, numChecked, numInProgress, numPendingAck, numPruned, newEarliestBlock, newLatestBlock);
    }

    /**
     * Simple class that contains information related to the outcome of the buffer pruning.
     */
    static class PruneResult {

        static final PruneResult NIL = new PruneResult(Instant.MIN, 0, 0, 0, 0, 0, 0, 0);

        final Instant timestamp;

        final long idealMaxBufferSize;

        final int numBlocksInProgress;

        final int numBlocksChecked;

        final int numBlocksPendingAck;

        final int numBlocksPruned;

        final long oldestBlockNumber;

        final long newestBlockNumber;

        final double saturationPercent;

        final boolean isSaturated;

        PruneResult(final Instant timestamp, final long idealMaxBufferSize, final int numBlocksChecked, final int numBlocksInProgress, final int numBlocksPendingAck, final int numBlocksPruned, final long oldestBlockNumber, final long newestBlockNumber) {
            this.timestamp = timestamp;
            this.idealMaxBufferSize = idealMaxBufferSize;
            this.numBlocksChecked = numBlocksChecked;
            this.numBlocksInProgress = numBlocksInProgress;
            this.numBlocksPendingAck = numBlocksPendingAck;
            this.numBlocksPruned = numBlocksPruned;
            this.oldestBlockNumber = oldestBlockNumber;
            this.newestBlockNumber = newestBlockNumber;
            isSaturated = idealMaxBufferSize != 0 && numBlocksPendingAck >= idealMaxBufferSize;
            if (idealMaxBufferSize == 0) {
                saturationPercent = 0D;
            } else {
                final BigDecimal size = BigDecimal.valueOf(idealMaxBufferSize);
                final BigDecimal pending = BigDecimal.valueOf(numBlocksPendingAck);
                saturationPercent = pending.divide(size, 6, RoundingMode.HALF_EVEN).multiply(BigDecimal.valueOf(100)).doubleValue();
            }
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Prunes the block buffer and checks if the buffer is saturated. If the buffer is saturated, then a backpressure
     * mechanism is activated. The backpressure will be enabled until the next time this method is invoked, after which
     * the backpressure mechanism will be disabled if the buffer is no longer saturated, or maintained if the buffer
     * continues to be saturated.
     */
    private void checkBuffer() {
        if (!isGrpcStreamingEnabled()) {
            return;
        }
        final PruneResult pruningResult = pruneBuffer();
        final PruneResult previousPruneResult = lastPruningResultRef.getAndSet(pruningResult);
        // create a list of ranges of contiguous blocks in the buffer
        if (logger.isDebugEnabled()) {
            logger.debug("Block buffer status: idealMaxBufferSize: {}, blocksChecked: {}, blocksInProgress: {}, blocksPruned: {}, blocksPendingAck: {}, blockRange: {}, saturation: {}%", pruningResult.idealMaxBufferSize, pruningResult.numBlocksChecked, pruningResult.numBlocksInProgress, pruningResult.numBlocksPruned, pruningResult.numBlocksPendingAck, getContiguousRangesAsString(new ArrayList<>(blockBuffer.keySet())), pruningResult.saturationPercent);
        }
        blockStreamMetrics.recordBufferSaturation(pruningResult.saturationPercent);
        final double actionStageThreshold = actionStageThreshold();
        if (previousPruneResult.saturationPercent < actionStageThreshold) {
            if (pruningResult.isSaturated) {
                /*
                Zero -> Full
                The buffer has transitioned from zero/low saturation levels to fully saturated. We need to ensure back
                pressure is engaged and potentially change which Block Node we are connected to.
                 */
                enableBackPressure(pruningResult);
            } else if (pruningResult.saturationPercent >= actionStageThreshold) {
                /*
                Zero -> Action Stage
                The buffer has transitioned from zero/low saturation levels to exceeding the action stage threshold. We
                don't need to engage back pressure, but we should take proactive measures and swap to a different
                Block Node.
                 */
                blockStreamMetrics.recordBackPressureActionStage();
            } else {
                /*
                Zero -> Zero
                Before and after the pruning, the buffer saturation remained lower than the action stage threshold so
                there is no action we need to take.
                 */
                blockStreamMetrics.recordBackPressureDisabled();
            }
        } else if (!previousPruneResult.isSaturated && previousPruneResult.saturationPercent >= actionStageThreshold) {
            if (pruningResult.isSaturated) {
                /*
                Action Stage -> Full
                The buffer has transitioned from the action stage saturation level to being completely full/saturated.
                Back pressure needs to be applied and possibly switch to a different Block Node.
                 */
                enableBackPressure(pruningResult);
            } else if (pruningResult.saturationPercent >= actionStageThreshold) {
                /*
                Action Stage -> Action Stage
                Before and after the pruning, the buffer saturation remained at the action stage level. Back pressure
                does not need to be enabled yet (though may eventually if recovery is slow/blocked) but we should maybe
                swap Block Node connections.
                 */
                blockStreamMetrics.recordBackPressureActionStage();
            } else {
                /*
                Action Stage -> Zero
                The buffer has transitioned from an action stage to having a saturation that is below the action stage
                threshold. There is no further action to take since recovery has been achieved.
                 */
                blockStreamMetrics.recordBackPressureDisabled();
            }
        } else if (previousPruneResult.isSaturated) {
            if (pruningResult.isSaturated) {
                /*
                Full -> Full
                Before and after pruning, the buffer remained fully saturated. Back pressure should be enabled - if not
                already - and we should maybe swap to a different Block Node.
                 */
                enableBackPressure(pruningResult);
            } else if (pruningResult.saturationPercent >= actionStageThreshold) {
                /*
                Full -> Action Stage
                Before the pruning, the buffer was fully saturated, but after pruning the buffer is no longer fully
                saturated, although it is still above the action stage threshold. Back pressure should be disabled if
                there has been enough buffer recovery. Since the buffer appears to be recovering, avoid trying to
                connect to a different Block Node.
                 */
                disableBackPressureIfRecovered(pruningResult);
                if (awaitingRecovery) {
                    blockStreamMetrics.recordBackPressureRecovering();
                } else {
                    blockStreamMetrics.recordBackPressureActionStage();
                }
            } else {
                /*
                Full -> Zero
                Before pruning, the buffer was fully saturated, but after pruning the buffer saturation level dropped
                below the action stage threshold. If back pressure is still engaged, it should be removed. Furthermore,
                since the buffer fully recovered we should avoid trying to connect to a different Block Node.
                 */
                disableBackPressureIfRecovered(pruningResult);
                if (awaitingRecovery) {
                    blockStreamMetrics.recordBackPressureRecovering();
                } else {
                    blockStreamMetrics.recordBackPressureDisabled();
                }
            }
        }
        if (awaitingRecovery && !pruningResult.isSaturated) {
            disableBackPressureIfRecovered(pruningResult);
        }
    }

    /**
     * Disables back pressure if the buffer has recovered. Recovery is defined as the buffer saturation falling below
     * the recovery threshold (configured by {@link BlockBufferConfig#recoveryThreshold()}. If this method is invoked
     * and buffer saturation is not below the recovery threshold, then back pressure will remain engaged.
     *
     * @param latestPruneResult the latest pruning result
     */
    private void disableBackPressureIfRecovered(final PruneResult latestPruneResult) {
        if (!isBackpressureEnabled()) {
            // back pressure is not enabled, so nothing to do
            return;
        }
        final double recoveryThreshold = recoveryThreshold();
        if (latestPruneResult.saturationPercent > recoveryThreshold) {
            // there is not enough of the buffer reclaimed/available yet... do not disable back pressure
            awaitingRecovery = true;
            logger.debug("Attempted to disable back pressure, but buffer saturation is not less than or equal to recovery threshold (saturation: {}%, recoveryThreshold: {}%)", latestPruneResult.saturationPercent, recoveryThreshold);
            return;
        }
        awaitingRecovery = false;
        logger.debug("Buffer saturation is below or equal to the recovery threshold; back pressure will be disabled. (saturation: {}%, recoveryThreshold: {}%)", latestPruneResult.saturationPercent, recoveryThreshold);
        disableBackPressure();
    }

    /**
     * Disables back pressure.
     */
    private void disableBackPressure() {
        final CompletableFuture<Boolean> cf = backpressureCompletableFutureRef.get();
        if (cf != null && !cf.isDone()) {
            // the future isn't completed, so complete it to disable the blocking back pressure
            cf.complete(true);
        }
    }

    /**
     * Enables back pressure by creating a {@link CompletableFuture} that is not completed until back pressure is
     * removed. Calls to {@link #ensureNewBlocksPermitted()} will block when this future exists and is not completed.
     *
     * @param latestPruneResult the latest pruning result
     */
    private void enableBackPressure(final PruneResult latestPruneResult) {
        if (!isBackpressureEnabled()) {
            return;
        }
        CompletableFuture<Boolean> oldCf;
        CompletableFuture<Boolean> newCf;
        do {
            oldCf = backpressureCompletableFutureRef.get();
            if (oldCf == null || oldCf.isDone()) {
                // If the existing future is null or is completed, we need to create a new one
                newCf = new CompletableFuture<>();
                blockStreamMetrics.recordBackPressureActive();
                logger.warn("Block buffer is saturated; backpressure is being enabled " + "(idealMaxBufferSize: {}, blocksChecked: {}, blocksPruned: {}, blocksPendingAck: {}, saturation: {}%)", latestPruneResult.idealMaxBufferSize, latestPruneResult.numBlocksChecked, latestPruneResult.numBlocksPruned, latestPruneResult.numBlocksPendingAck, latestPruneResult.saturationPercent);
            } else {
                // If the existing future is not null and not completed, re-use it
                newCf = oldCf;
            }
        } while (!backpressureCompletableFutureRef.compareAndSet(oldCf, newCf));
    }

    /**
     * Schedules the next buffer pruning task based on the configured prune interval.
     * If the prune interval is set to 0, a default interval of 1 second is used to periodically
     * check if the configuration has changed.
     */
    private void scheduleNextWorkerTask() {
        if (!isGrpcStreamingEnabled()) {
            return;
        }
        final Duration interval = workerTaskInterval();
        execSvc.schedule(new BufferWorkerTask(), interval.toMillis(), TimeUnit.MILLISECONDS);
    }

    /**
     * Task that performs regular operations on the buffer (e.g. pruning and persisting to disk).
     */
    private class BufferWorkerTask implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Format the specified block numbers into a string that shows the range of discrete contiguous ranges. For example,
     * block numbers 3, 4, 5, 6 will be formatted as string "[(3-6)]". If the block numbers were 1, 2, 3, 10, 11, 12
     * then the formatted string will be "[(1-3),(10-12)]". If no block numbers are specified, then "[]" is returned.
     * If only one unique block number is specified, then it will be formatted as "[(N)]" where N is the unique number.
     *
     * @param blockNumbers the block numbers to format
     * @return a String representing the contiguous ranges of block numbers specified
     */
    private static String getContiguousRangesAsString(final List<Long> blockNumbers) {
        // Sort the block numbers
        Collections.sort(blockNumbers);
        if (blockNumbers.isEmpty()) {
            return "[]";
        }
        final List<String> ranges = new ArrayList<>();
        long start = blockNumbers.getFirst();
        long prev = start;
        for (int i = 1; i < blockNumbers.size(); i++) {
            final long current = blockNumbers.get(i);
            if (current != prev + 1) {
                // Close previous range
                ranges.add(formatRange(start, prev));
                start = current;
            }
            prev = current;
        }
        // Add last range
        ranges.add(formatRange(start, prev));
        return "[" + String.join(",", ranges) + "]";
    }

    /**
     * Format the specified range into a string. If the start and end are the same number N, the output will be "(N)".
     * If the start (S) and end (E) are different, then the output will be formatted as "(S-E)".
     *
     * @param start the start of the range
     * @param end the end of the range
     * @return a String representing the specified range
     */
    private static String formatRange(final long start, final long end) {
        return start == end ? "(" + start + ")" : "(" + start + "-" + end + ")";
    }
}
