// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl;

import static com.hedera.hapi.block.stream.output.StateIdentifier.STATE_ID_BLOCK_STREAM_INFO;
import static com.hedera.hapi.node.base.BlockHashAlgorithm.SHA2_384;
import static com.hedera.hapi.util.HapiUtils.asInstant;
import static com.hedera.hapi.util.HapiUtils.asTimestamp;
import static com.hedera.node.app.blocks.BlockHashSigner.Request.SUCCINCT_SIGNATURE;
import static com.hedera.node.app.blocks.BlockStreamManager.PendingWork.GENESIS_WORK;
import static com.hedera.node.app.blocks.BlockStreamManager.PendingWork.NONE;
import static com.hedera.node.app.blocks.BlockStreamManager.PendingWork.POST_UPGRADE_WORK;
import static com.hedera.node.app.blocks.impl.BlockImplUtils.appendHash;
import static com.hedera.node.app.blocks.impl.BlockImplUtils.hashLeaf;
import static com.hedera.node.app.blocks.impl.streaming.FileBlockItemWriter.blockDirFor;
import static com.hedera.node.app.blocks.impl.streaming.FileBlockItemWriter.cleanUpPendingBlock;
import static com.hedera.node.app.blocks.impl.streaming.FileBlockItemWriter.loadContiguousPendingBlocks;
import static com.hedera.node.app.blocks.schemas.V0560BlockStreamSchema.BLOCK_STREAM_INFO_STATE_ID;
import static com.hedera.node.app.hapi.utils.CommonUtils.sha384DigestOrThrow;
import static com.hedera.node.app.quiescence.TctProbe.blockStreamInfoFrom;
import static com.hedera.node.app.records.BlockRecordService.EPOCH;
import static com.hedera.node.app.records.impl.BlockRecordInfoUtils.HASH_SIZE;
import static com.hedera.node.app.records.schemas.V0490BlockRecordSchema.BLOCKS_STATE_ID;
import static com.hedera.node.app.workflows.handle.HandleWorkflow.ALERT_MESSAGE;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.model.quiescence.QuiescenceCommand.QUIESCE;
import static org.hiero.consensus.platformstate.PlatformStateUtils.creationSemanticVersionOf;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.block.stream.BlockItem;
import com.hedera.hapi.block.stream.BlockProof;
import com.hedera.hapi.block.stream.MerkleSiblingHash;
import com.hedera.hapi.block.stream.StateProof;
import com.hedera.hapi.block.stream.TssSignedBlockProof;
import com.hedera.hapi.block.stream.output.BlockHeader;
import com.hedera.hapi.block.stream.output.SingletonUpdateChange;
import com.hedera.hapi.block.stream.output.StateChange;
import com.hedera.hapi.block.stream.output.StateChanges;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.blockrecords.BlockInfo;
import com.hedera.hapi.node.state.blockstream.BlockStreamInfo;
import com.hedera.hapi.node.state.history.ChainOfTrustProof;
import com.hedera.hapi.platform.state.PlatformState;
import com.hedera.node.app.blocks.BlockHashSigner;
import com.hedera.node.app.blocks.BlockItemWriter;
import com.hedera.node.app.blocks.BlockStreamManager;
import com.hedera.node.app.blocks.BlockStreamService;
import com.hedera.node.app.blocks.InitialStateHash;
import com.hedera.node.app.hapi.utils.CommonUtils;
import com.hedera.node.app.hints.impl.HintsContext;
import com.hedera.node.app.info.DiskStartupNetworks;
import com.hedera.node.app.info.DiskStartupNetworks.InfoType;
import com.hedera.node.app.quiescence.QuiescedHeartbeat;
import com.hedera.node.app.quiescence.QuiescenceController;
import com.hedera.node.app.quiescence.TctProbe;
import com.hedera.node.app.records.BlockRecordService;
import com.hedera.node.app.records.impl.BlockRecordInfoUtils;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.BlockRecordStreamConfig;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.config.data.NetworkAdminConfig;
import com.hedera.node.config.data.QuiescenceConfig;
import com.hedera.node.config.data.StakingConfig;
import com.hedera.node.config.data.TssConfig;
import com.hedera.node.config.data.VersionConfig;
import com.hedera.node.config.types.DiskNetworkExport;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.platform.system.Platform;
import com.swirlds.platform.system.state.notifications.StateHashedNotification;
import com.swirlds.state.State;
import com.swirlds.state.spi.CommittableWritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.ByteBuffer;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.concurrent.AbstractTask;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.event.ConsensusEvent;
import org.hiero.consensus.model.hashgraph.Round;
import org.hiero.consensus.model.quiescence.QuiescenceCommand;
import org.hiero.consensus.platformstate.PlatformStateService;
import org.hiero.consensus.platformstate.ReadablePlatformStateStore;
import org.hiero.consensus.platformstate.V0540PlatformStateSchema;

@Singleton
public class BlockStreamManagerImpl implements BlockStreamManager {

    private static final Logger log = LogManager.getLogger(BlockStreamManagerImpl.class);

    private static final long NO_BLOCK_SIGNING_REQUESTED = -1L;

    private final int roundsPerBlock;

    private final Duration blockPeriod;

    private final BlockHashSigner blockHashSigner;

    private final SemanticVersion version;

    private final SemanticVersion hapiVersion;

    private final ForkJoinPool executor;

    private final String diskNetworkExportFile;

    private final DiskNetworkExport diskNetworkExport;

    private final ConfigProvider configProvider;

    private final Supplier<BlockItemWriter> writerSupplier;

    private final BoundaryStateChangeListener boundaryStateChangeListener;

    private final Lifecycle lifecycle;

    private final BlockHashManager blockHashManager;

    private final RunningHashManager runningHashManager;

    private final Platform platform;

    private final QuiescenceController quiescenceController;

    private final QuiescedHeartbeat quiescedHeartbeat;

    // The status of pending work
    private PendingWork pendingWork = NONE;

    // The last time at which interval-based processing was done
    private Instant lastIntervalProcessTime = Instant.EPOCH;

    // The last consensus time for a top-level transaction; since only top-level transactions
    // can trigger stake period side effects, it is important to distinguish this from the
    // last-used consensus time for _any_ transaction (which might be children)
    private Instant lastTopLevelTime = Instant.EPOCH;

    // All this state is scoped to producing the current block
    private long blockNumber;

    private int eventIndex = 0;

    private final Map<Hash, Integer> eventIndexInBlock = new ConcurrentHashMap<>();

    private final AtomicReference<QuiescenceCommand> lastQuiescenceCommand = new AtomicReference<>();

    // The last non-empty (i.e., not skipped) round number that will eventually get a start-of-state hash
    private Bytes lastBlockHash;

    // Cutover only: carries over the final original record hash until `startBlock()` is called for the first time. This
    // should always be null except during cutover's gap between `init()` and the first call to `startBlock()`
    private Bytes cutoverTrailingBlockHash;

    private long lastRoundOfPrevBlock;

    // A block's starting timestamp is defined as the consensus timestamp of the round's first transaction
    private Timestamp blockTimestamp;

    private Instant consensusTimeCurrentRound;

    private Timestamp lastUsedTime;

    private BlockItemWriter writer;

    // Block merkle subtrees and leaves
    private IncrementalStreamingHasher previousBlockHashes;

    private IncrementalStreamingHasher consensusHeaderHasher;

    private IncrementalStreamingHasher inputTreeHasher;

    private IncrementalStreamingHasher outputTreeHasher;

    private IncrementalStreamingHasher stateChangesHasher;

    private IncrementalStreamingHasher traceDataHasher;

    private BlockStreamManagerTask worker;

    private final boolean hintsEnabled;

    private final boolean quiescenceEnabled;

    /**
     * Blocks awaiting proof via ledger signature on their block hash (or a subsequent block hash).
     */
    private final Queue<PendingBlock> pendingBlocks = new ConcurrentLinkedQueue<>();

    /**
     * The number of blocks awaiting proof via ledger signature on their block hash (or a subsequent block hash).
     */
    private final AtomicInteger pendingBlockProofCount = new AtomicInteger(0);

    /**
     * Guards the future returned to callers waiting for all pending block proofs to complete.
     */
    private final Object pendingBlockProofsFutureLock = new Object();

    /**
     * A future that completes when there are no blocks awaiting proof.
     */
    @Nullable
    private CompletableFuture<Void> pendingBlockProofsFuture = null;

    /**
     * Whether the current pending block proofs future has been requested by a caller.
     */
    private boolean pendingBlockProofsFutureRequested = false;

    /**
     * Guards the latest block signing submission future.
     */
    private final Object latestBlockSigningFutureLock = new Object();

    /**
     * The latest block number for which this node has requested signing.
     */
    private long latestBlockSigningBlockNumber = NO_BLOCK_SIGNING_REQUESTED;

    /**
     * A future that completes to the latest requested block number when this node submits its partial signature.
     */
    @NonNull
    private CompletableFuture<Long> latestBlockSigningFuture = CompletableFuture.completedFuture(NO_BLOCK_SIGNING_REQUESTED);

    /**
     * Futures that resolve when the end-of-round state hash is available for a given round number.
     */
    private final Map<Long, CompletableFuture<Bytes>> endRoundStateHashes = new ConcurrentHashMap<>();

    /**
     * If not null, a future to complete when the block manager's fatal shutdown process is done.
     */
    @Nullable
    private volatile CompletableFuture<Void> fatalShutdownFuture = null;

    /**
     * False until the node has tried to recover any blocks pending TSS signature still on disk.
     */
    private boolean hasCheckedForPendingBlocks = false;

    /**
     * The counter for the number of blocks closed with indirect proofs.
     */
    private final Counter indirectProofCounter;

    @Inject
    public BlockStreamManagerImpl(@NonNull final BlockHashSigner blockHashSigner, @NonNull final Supplier<BlockItemWriter> writerSupplier, @NonNull final ExecutorService executor, @NonNull final ConfigProvider configProvider, @NonNull final BoundaryStateChangeListener boundaryStateChangeListener, @NonNull final Platform platform, @NonNull final QuiescenceController quiescenceController, @NonNull final InitialStateHash initialStateHash, @NonNull final SemanticVersion version, @NonNull final Lifecycle lifecycle, @NonNull final QuiescedHeartbeat quiescedHeartbeat, @NonNull final Metrics metrics) {
        this.blockHashSigner = requireNonNull(blockHashSigner);
        this.platform = requireNonNull(platform);
        this.quiescenceController = requireNonNull(quiescenceController);
        this.version = requireNonNull(version);
        this.writerSupplier = requireNonNull(writerSupplier);
        this.executor = (ForkJoinPool) requireNonNull(executor);
        this.boundaryStateChangeListener = requireNonNull(boundaryStateChangeListener);
        this.lifecycle = requireNonNull(lifecycle);
        this.configProvider = requireNonNull(configProvider);
        this.quiescedHeartbeat = requireNonNull(quiescedHeartbeat);
        final var config = configProvider.getConfiguration();
        this.hintsEnabled = config.getConfigData(TssConfig.class).hintsEnabled();
        this.quiescenceEnabled = config.getConfigData(QuiescenceConfig.class).enabled();
        this.hapiVersion = hapiVersionFrom(config);
        final var blockStreamConfig = config.getConfigData(BlockStreamConfig.class);
        this.roundsPerBlock = blockStreamConfig.roundsPerBlock();
        this.blockPeriod = blockStreamConfig.blockPeriod();
        final var networkAdminConfig = config.getConfigData(NetworkAdminConfig.class);
        this.diskNetworkExport = networkAdminConfig.diskNetworkExport();
        this.diskNetworkExportFile = networkAdminConfig.diskNetworkExportFile();
        this.blockHashManager = new BlockHashManager(config);
        this.runningHashManager = new RunningHashManager();
        this.lastRoundOfPrevBlock = initialStateHash.roundNum();
        final var hashFuture = initialStateHash.hashFuture();
        endRoundStateHashes.put(lastRoundOfPrevBlock, hashFuture);
        indirectProofCounter = requireNonNull(metrics).getOrCreate(new Counter.Config("block", "numIndirectProofs").withDescription("Number of blocks closed with indirect proofs"));
        if (!quiescenceEnabled) {
            log.info("Quiescence is disabled");
            quiescedHeartbeat.shutdown();
        }
        log.info("Initialized BlockStreamManager from round {} with end-of-round state hash {}", lastRoundOfPrevBlock, hashFuture.isDone() ? hashFuture.join().toHex() : "<PENDING>");
    }

    @Override
    public boolean hasLedgerId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init(@NonNull final State state, @Nullable final Bytes lastBlockHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startRound(@NonNull final Round round, @NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    void initLastBlockHash(@NonNull final Bytes blockHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recovers the contents and proof context of any pending blocks from disk.
     */
    private void recoverPendingBlocks() {
        final var config = configProvider.getConfiguration();
        final var blockDirPath = blockDirFor(config);
        log.info("Attempting to recover any pending blocks contiguous to #{} still on disk @ {}", blockNumber, blockDirPath.toAbsolutePath());
        try {
            final var onDiskPendingBlocks = loadContiguousPendingBlocks(blockDirPath, blockNumber, maxReadDepth(config), maxReadBytesSize(config));
            if (onDiskPendingBlocks.isEmpty()) {
                log.info("No contiguous pending blocks found for block #{}", blockNumber);
                return;
            }
            for (int i = 0; i < onDiskPendingBlocks.size(); i++) {
                var block = onDiskPendingBlocks.get(i);
                try {
                    final var pendingWriter = writerSupplier.get();
                    pendingWriter.openBlock(block.number());
                    block.items().forEach(item -> pendingWriter.writePbjItemAndBytes(item, BlockItem.PROTOBUF.toBytes(item)));
                    addPendingBlock(new PendingBlock(block.number(), block.contentsPath(), block.blockHash(), block.pendingProof().previousBlockHash(), block.proofBuilder(), pendingWriter, block.pendingProof().blockTimestamp(), block.siblingHashesIfUseful()));
                    log.info("Recovered pending block #{}", block.number());
                } catch (Exception e) {
                    log.warn("Failed to recover pending block #{}", block.number(), e);
                }
            }
        } catch (Exception e) {
            log.warn("Failed to load pending blocks", e);
        }
    }

    private void addPendingBlock(@NonNull final PendingBlock pendingBlock) {
        requireNonNull(pendingBlock);
        synchronized (pendingBlockProofsFutureLock) {
            pendingBlocks.add(pendingBlock);
            final int previousPendingBlocks = pendingBlockProofCount.getAndIncrement();
            if (previousPendingBlocks == 0) {
                pendingBlockProofsFuture = new CompletableFuture<>();
                pendingBlockProofsFutureRequested = false;
            } else if (pendingBlockProofsFuture == null || pendingBlockProofsFuture.isDone()) {
                pendingBlockProofsFuture = new CompletableFuture<>();
                pendingBlockProofsFutureRequested = false;
                log.warn("Recreated pending block proofs future while {} block proofs are pending", pendingBlockProofCount.get());
            }
        }
    }

    private void markPendingBlockProofComplete(@NonNull final PendingBlock completedBlock) {
        requireNonNull(completedBlock);
        final CompletableFuture<Void> futureToComplete;
        final boolean futureWasRequested;
        synchronized (pendingBlockProofsFutureLock) {
            final int remainingPendingBlocks = pendingBlockProofCount.decrementAndGet();
            if (remainingPendingBlocks < 0) {
                log.warn("Pending block proof count went below zero; resetting to zero");
                pendingBlockProofCount.set(0);
            }
            if (pendingBlockProofCount.get() != 0 || pendingBlockProofsFuture == null || pendingBlockProofsFuture.isDone()) {
                return;
            }
            futureToComplete = pendingBlockProofsFuture;
            futureWasRequested = pendingBlockProofsFutureRequested;
            pendingBlockProofsFutureRequested = false;
        }
        if (futureWasRequested) {
            log.info("All pending block proofs completed after proving block #{}", completedBlock.number());
        }
        futureToComplete.complete(null);
    }

    @Override
    public void confirmPendingWorkFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public PendingWork pendingWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Instant lastIntervalProcessTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLastIntervalProcessTime(@NonNull final Instant lastIntervalProcessTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public final Instant lastTopLevelConsensusTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLastTopLevelTime(@NonNull final Instant lastTopLevelTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Instant lastUsedConsensusTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean willCloseBlock(@NonNull final State state, final long roundNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean endRound(@NonNull final State state, final long roundNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeItem(@NonNull final BlockItem item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeItem(@NonNull final Function<Timestamp, BlockItem> itemSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Bytes prngSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long blockNo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Timestamp blockTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Bytes blockHashByBlockNumber(final long blockNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If still pending, finishes the block proof for the block with the given hash using the given direct signature.
     * <p>
     * Synchronized to ensure that block proofs are always written in order, even in edge cases where multiple
     * pending block proofs become available at the same time.
     * <p>
     * <b>Note: It's critical to refrain from changing the signing algorithm while the chain of trust verification
     * is disabled!</b> See GitHub issue #22676 for more details.
     *
     * @param blockHash the block hash of the latest signed block. May be for a block later than the one being proven.
     * @param blockSignature the signature to use in the block proof
     * @param verificationKey if hinTS is enabled, the verification key to use in the block proof
     * @param chainOfTrustProof if history proofs are enabled, the chain of trust proof to use in the block proof
     */
    private synchronized void finishProofWithSignature(@NonNull final Bytes blockHash, @NonNull final Bytes blockSignature, @SuppressWarnings("unused") @Nullable final Bytes verificationKey, @SuppressWarnings("unused") @Nullable final ChainOfTrustProof chainOfTrustProof) {
        // Find the block whose hash is the signed message
        PendingBlock signedBlock = null;
        for (final var block : pendingBlocks) {
            if (block.blockHash().equals(blockHash)) {
                signedBlock = block;
                break;
            }
        }
        if (signedBlock == null) {
            log.debug("Ignoring signature on already proven block hash '{}'", blockHash);
            return;
        }
        final long blockNumber = signedBlock.number();
        final Bytes effectiveSignature;
        if (verificationKey != null && chainOfTrustProof != null) {
            if (chainOfTrustProof.hasWrapsProof()) {
                effectiveSignature = verificationKey.append(blockSignature).append(chainOfTrustProof.wrapsProofOrThrow());
            } else {
                effectiveSignature = verificationKey.append(blockSignature).append(chainOfTrustProof.aggregatedNodeSignaturesOrThrow().aggregatedSignature());
            }
        } else if (verificationKey != null) {
            effectiveSignature = verificationKey.append(blockSignature);
        } else {
            effectiveSignature = blockSignature;
        }
        // Write proofs for all pending blocks up to and including the signed block number
        final var latestSignedBlockProof = TssSignedBlockProof.newBuilder().blockSignature(effectiveSignature).build();
        while (!pendingBlocks.isEmpty() && pendingBlocks.peek().number() <= blockNumber) {
            final var currentPendingBlock = pendingBlocks.poll();
            final BlockProof.Builder proof;
            if (currentPendingBlock.number() == blockNumber) {
                // Block signatures on the current block will always produce a TssSignedBlockProof
                proof = currentPendingBlock.proofBuilder().signedBlockProof(latestSignedBlockProof);
            } else {
                // This is a pending block whose block number precedes the signed block number, so we construct an
                // indirect state proof
                final var stateProof = BlockStateProofGenerator.generateStateProof(currentPendingBlock, blockNumber, effectiveSignature, signedBlock.blockTimestamp(), // Pass the remaining pending blocks, but don't remove them from the queue
                pendingBlocks.stream());
                proof = currentPendingBlock.proofBuilder().blockStateProof(stateProof);
                if (log.isDebugEnabled()) {
                    logStateProof(effectiveSignature, currentPendingBlock, blockNumber, stateProof);
                }
                // Update the metrics
                indirectProofCounter.increment();
            }
            final var proofItem = BlockItem.newBuilder().blockProof(proof).build();
            currentPendingBlock.writer().writePbjItemAndBytes(proofItem, BlockItem.PROTOBUF.toBytes(proofItem));
            currentPendingBlock.writer().closeCompleteBlock();
            // Only report signatures to the quiescence controller if they were created in-memory first
            if (quiescenceEnabled && currentPendingBlock.contentsPath() == null) {
                quiescenceController.blockFullySigned(currentPendingBlock.number());
            }
            if (currentPendingBlock.contentsPath() != null) {
                cleanUpPendingBlock(currentPendingBlock.contentsPath());
            }
            markPendingBlockProofComplete(currentPendingBlock);
        }
    }

    @VisibleForTesting
    static PendingWork classifyPendingWork(@NonNull final BlockStreamInfo blockStreamInfo, @NonNull final SemanticVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean impliesPostUpgradeWorkPending(@NonNull final BlockStreamInfo blockStreamInfo, @NonNull final SemanticVersion version) {
        return !version.equals(blockStreamInfo.creationSoftwareVersion()) || !blockStreamInfo.postUpgradeWorkDone();
    }

    private boolean shouldCloseBlock(final long roundNumber, final long freezeRoundNumber) {
        if (fatalShutdownFuture != null) {
            return true;
        }
        // We need the signer to be ready
        if (!blockHashSigner.isReady()) {
            return false;
        }
        // During freeze round, we should close the block regardless of other conditions
        if (roundNumber == freezeRoundNumber || roundNumber == 1) {
            return true;
        }
        // If blockPeriod is 0, use roundsPerBlock
        if (blockPeriod.isZero()) {
            return roundNumber % roundsPerBlock == 0;
        }
        // For time-based blocks, check if enough consensus time has elapsed
        final var elapsed = Duration.between(asInstant(blockTimestamp), consensusTimeCurrentRound);
        return elapsed.compareTo(blockPeriod) >= 0;
    }

    private static void logStateProof(@NonNull final Bytes blockSignature, final PendingBlock currentPendingBlock, final long blockNumber, final StateProof stateProof) {
        final var tag = "Finishing proof (b=%s):".formatted(currentPendingBlock.number());
        log.debug("{} State proof inputs:", tag);
        log.debug("{}   - currentPendingBlock={}", tag, currentPendingBlock);
        log.debug("{}   - blockNumber={}", tag, blockNumber);
        log.debug("{}   - blockSignature={}", tag, blockSignature);
        log.debug("{}   - pending block siblings:", tag);
        final var pendingSibHashes = currentPendingBlock.siblingHashes();
        for (int i = 0; i < pendingSibHashes.length; i++) {
            final var sibling = pendingSibHashes[i];
            log.debug("{}     ||-- ({}) isFirst={}, siblingHash={}", i, tag, sibling.isFirst(), sibling.siblingHash());
        }
        log.debug("{} Generated state proof: {}", tag, stateProof);
    }

    class BlockStreamManagerTask {

        SequentialTask prevTask;

        SequentialTask currentTask;

        BlockStreamManagerTask() {
            prevTask = null;
            currentTask = new SequentialTask();
            currentTask.send();
        }

        void addItem(BlockItem item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void sync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class ParallelTask extends AbstractTask {

        BlockItem item;

        SequentialTask out;

        ParallelTask(BlockItem item, SequentialTask out) {
            super(executor, 1);
            this.item = item;
            this.out = out;
        }

        @Override
        protected boolean onExecute() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class SequentialTask extends AbstractTask {

        SequentialTask next;

        BlockItem item;

        byte[] serialized;

        SequentialTask() {
            super(executor, 3);
        }

        @Override
        protected boolean onExecute() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onException(final Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void send(SequentialTask next) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void send(BlockItem item, byte[] serialized) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private SemanticVersion hapiVersionFrom(@NonNull final Configuration config) {
        return config.getConfigData(VersionConfig.class).hapiVersion();
    }

    private static class RunningHashManager {

        private static final ThreadLocal<byte[]> HASHES = ThreadLocal.withInitial(() -> new byte[HASH_SIZE]);

        private static final ThreadLocal<MessageDigest> DIGESTS = ThreadLocal.withInitial(CommonUtils::sha384DigestOrThrow);

        byte[] nMinus3Hash;

        byte[] nMinus2Hash;

        byte[] nMinus1Hash;

        byte[] hash;

        Bytes latestHashes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void startBlock(@NonNull final BlockStreamInfo blockStreamInfo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void nextResultHash(@NonNull final ByteBuffer hash) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class BlockHashManager {

        final int numTrailingBlocks;

        private Bytes blockHashes;

        BlockHashManager(@NonNull final Configuration config) {
            this.numTrailingBlocks = config.getConfigData(BlockRecordStreamConfig.class).numOfBlockHashesInState();
        }

        void startBlock(@NonNull final BlockStreamInfo blockStreamInfo, @NonNull Bytes prevBlockHash) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        Bytes hashOfBlock(final long blockNo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Bytes blockHashes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public void notify(@NonNull final StateHashedNotification notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyFatalEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void awaitFatalShutdown(@NonNull final java.time.Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public CompletableFuture<Void> pendingBlockProofsFuture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void trackLatestBlockSigningFuture(final long blockNumber, @NonNull final CompletableFuture<Void> submissionFuture) {
        requireNonNull(submissionFuture);
        synchronized (latestBlockSigningFutureLock) {
            latestBlockSigningBlockNumber = blockNumber;
            latestBlockSigningFuture = submissionFuture.thenApply(ignore -> blockNumber);
        }
    }

    @Override
    public boolean allBlocksSigned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackEventHash(@NonNull Hash eventHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Integer> getEventIndex(@NonNull Hash eventHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BlockItem flushChangesFromListener(@NonNull final BoundaryStateChangeListener boundaryStateChangeListener) {
        final var stateChanges = new StateChanges(lastUsedTime, boundaryStateChangeListener.allStateChanges());
        boundaryStateChangeListener.reset();
        return BlockItem.newBuilder().stateChanges(stateChanges).build();
    }

    /**
     * Resets the subtree hashers for branches 4-8 to empty states. Since these subtrees only contain data specific to
     * the current block, they need to be reset whenever a new block starts.
     */
    private void resetSubtrees() {
        // Branch 4
        consensusHeaderHasher = new IncrementalStreamingHasher(sha384DigestOrThrow(), List.of(), 0);
        // Branch 5
        inputTreeHasher = new IncrementalStreamingHasher(sha384DigestOrThrow(), List.of(), 0);
        // Branch 6
        outputTreeHasher = new IncrementalStreamingHasher(sha384DigestOrThrow(), List.of(), 0);
        // Branch 7
        stateChangesHasher = new IncrementalStreamingHasher(sha384DigestOrThrow(), List.of(), 0);
        // Branch 8
        traceDataHasher = new IncrementalStreamingHasher(sha384DigestOrThrow(), List.of(), 0);
    }

    private record RootAndSiblingHashes(Bytes blockRootHash, MerkleSiblingHash[] siblingHashes) {
    }

    /**
     * Combines the given branch hashes into a block root hash and sibling hashes for a pending proof.
     * Since it's not known whether the pending proof will be directly signed at this point in the block's
     * lifecycle, the sibling hashes required for an indirect proof are also computed.
     * <p>
     * Note that all of these initial hash values should have all been hashed prior to this point, whether
     * as a leaf node (prefixed with {@link BlockImplUtils#LEAF_PREFIX}) or as an internal node (prefixed
     * with {@link BlockImplUtils#INTERNAL_NODE_PREFIX}). Therefore, they should <b>not</b> be hashed
     * again until combined with another hash.
     * <p>
     * While {@code prevBlockHash} could programmatically be null, in practice it never should be. Even
     * in the case of the genesis block, this value should be {@link BlockStreamManager#HASH_OF_ZERO}. For
     * all other blocks, it should be the actual previous block's root hash.
     * @return the block root hash and all possibly-required sibling hashes, ordered from bottom (the
     * leaf level, depth six) to top (the root, depth one)
     */
    private static RootAndSiblingHashes combine(@NonNull final Bytes prevBlockHash, @NonNull final Bytes prevBlockRootsHash, @NonNull final Bytes startingStateHash, @NonNull final Bytes consensusHeaderHash, @NonNull final Bytes inputsHash, @NonNull final Bytes outputsHash, @NonNull final Bytes stateChangesHash, @NonNull final Bytes traceDataHash, @NonNull final Timestamp firstConsensusTimeOfCurrentBlock) {
        requireNonNull(prevBlockHash);
        // Compute depth five hashes
        final var depth5Node1 = BlockImplUtils.hashInternalNode(prevBlockHash, prevBlockRootsHash);
        final var depth5Node2 = BlockImplUtils.hashInternalNode(startingStateHash, consensusHeaderHash);
        final var depth5Node3 = BlockImplUtils.hashInternalNode(inputsHash, outputsHash);
        final var depth5Node4 = BlockImplUtils.hashInternalNode(stateChangesHash, traceDataHash);
        // Compute depth four hashes
        final var depth4Node1 = BlockImplUtils.hashInternalNode(depth5Node1, depth5Node2);
        final var depth4Node2 = BlockImplUtils.hashInternalNode(depth5Node3, depth5Node4);
        // Compute depth three hash (there's no node 2 hash as the reserved subroots aren't encoded anywhere in the
        // tree)
        final var depth3Node1 = BlockImplUtils.hashInternalNode(depth4Node1, depth4Node2);
        // Compute depth two hashes (timestamp + last right sibling)
        final var tsBytes = Timestamp.PROTOBUF.toBytes(firstConsensusTimeOfCurrentBlock);
        final var depth2Node1 = hashLeaf(tsBytes);
        // (Depth 2, Node 2) represents the subroot of the tree where the actual data combine with the future reserved
        // roots 9-16, so we treat its child as the only child (even though other future roots may exist later).
        final var depth2Node2 = BlockImplUtils.hashInternalNodeSingleChild(depth3Node1);
        // Compute the block's root hash (depth 1)
        final var rootHash = BlockImplUtils.hashInternalNode(depth2Node1, depth2Node2);
        return new RootAndSiblingHashes(rootHash, new MerkleSiblingHash[] { // Level 6 first sibling (right child)
        new MerkleSiblingHash(false, prevBlockRootsHash), // Level 5 first sibling (right child)
        new MerkleSiblingHash(false, depth5Node2), // Level 4 first sibling (right child)
        new MerkleSiblingHash(false, depth4Node2) // Level 3 has no sibling because reserved roots 9-16 aren't represented as real subroots in the tree. It's
        // just a single child node hash operation. NOTE: if any of the reserved roots are ever included in the
        // tree, this level's hash will need to be re-added as an internal node here.
        // Level 2's _left_ sibling–the block's timestamp–is represented explicitly outside these sibling hashes
        });
    }

    private static Instant firstConsensusTimestampOf(final Round round) {
        for (final ConsensusEvent consensusEvent : round) {
            final var eventTimestamp = consensusEvent.getConsensusTimestamp();
            if (eventTimestamp != null && eventTimestamp.isAfter(Instant.EPOCH)) {
                return eventTimestamp;
            }
        }
        // No events with valid timestamps; fall back to round's consensus timestamp
        return round.getConsensusTimestamp();
    }

    private static int maxReadDepth(@NonNull final Configuration config) {
        requireNonNull(config);
        return config.getConfigData(BlockStreamConfig.class).maxReadDepth();
    }

    private static int maxReadBytesSize(@NonNull final Configuration config) {
        requireNonNull(config);
        return config.getConfigData(BlockStreamConfig.class).maxReadBytesSize();
    }

    /**
     * Returns true iff the following conditions are met:
     * <ul>
     *     <li>The {@code enableCutover} flag is set to true</li>
     *     <li>The preview {@code BlockStreamInfo} object has been overwritten with the real wrapped record
     *     block hash (i.e. cutover) data from {@code BlockInfo}</li>
     *     <li>{@code BlockInfo.previewStreamOverwritten} has been marked as true</li>
     *     <li>No post-cutover blocks have been produced yet (i.e. {@code BlockStreamInfo.blockNumber}
     *     is still equal to {@code BlockInfo.lastBlockNumber} following the schema overwrite)</li>
     * </ul>
     *
     * If any of these conditions are not met this method returns false, indicating that cutover logic
     * should not be executed and the block stream manager should proceed with normal initialization. If
     * all of these conditions are met this method returns true, signaling that the block stream manager
     * should initialize with the cutover data from state.
     */
    private static boolean loadCutoverData(final boolean cutoverEnabled, @NonNull final State state) {
        if (!cutoverEnabled) {
            log.info("Cutover not enabled, skipping cutover init logic");
            return false;
        }
        final var blockInfo = state.getReadableStates(BlockRecordService.NAME).<BlockInfo>getSingleton(BLOCKS_STATE_ID).get();
        if (blockInfo == null || !blockInfo.previewStreamOverwritten()) {
            // This case also applies _after_ cutover, since future restarts shouldn't ever overwrite a preview block
            // stream
            log.info("Preview block stream info not overwritten, skipping cutover init logic (previewStreamOverwritten={})", blockInfo != null ? false : "null");
            return false;
        }
        final var blockStreamInfo = state.getReadableStates(BlockStreamService.NAME).<BlockStreamInfo>getSingleton(BLOCK_STREAM_INFO_STATE_ID).get();
        if (blockStreamInfo == null || blockStreamInfo.blockNumber() != blockInfo.lastBlockNumber()) {
            log.info("Block streams cutover data already superseded (bsi#{} vs bi#{}), using normal init path", blockStreamInfo != null ? blockStreamInfo.blockNumber() : "null", blockInfo.lastBlockNumber());
            return false;
        }
        return true;
    }
}
