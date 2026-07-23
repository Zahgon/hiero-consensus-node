// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.impl.producers;

import static java.util.Objects.requireNonNull;
import static java.util.concurrent.CompletableFuture.completedFuture;
import static java.util.concurrent.CompletableFuture.failedFuture;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.state.blockrecords.RunningHashes;
import com.hedera.hapi.streams.HashAlgorithm;
import com.hedera.hapi.streams.HashObject;
import com.hedera.node.app.annotations.CommonExecutor;
import com.hedera.node.app.records.impl.BlockRecordStreamProducer;
import com.hedera.node.app.state.SingleTransactionRecord;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A highly concurrent implementation of {@link BlockRecordStreamProducer}.
 *
 * <p>Threading model: is really important here, This class depends on the fact that public methods are all called on
 * the handle transaction thread, so they are single threaded and executed in the correct order. The information
 * provided by calls to the public methods are then processed into files by the background threads. All async task are
 * done with {@link CompletableFuture}s.
 */
@Singleton
public final class StreamFileProducerConcurrent implements BlockRecordStreamProducer {

    /**
     * Simple pair class
     */
    record TwoResults<A, B>(A a, B b) {
    }

    /**
     * The result of closing a record file writer. Includes the last running hash so the next writer can still be
     * opened with the correct starting hash even if closing the previous writer failed.
     */
    record CloseResult(@NonNull Bytes lastRunningHash, @Nullable Bytes recordFileHash, @Nullable Throwable failure) {
    }

    /**
     * The logger
     */
    private static final Logger logger = LogManager.getLogger(StreamFileProducerConcurrent.class);

    /**
     * Creates new {@link BlockRecordWriter} instances
     */
    private final BlockRecordWriterFactory writerFactory;

    /**
     * The HAPI protobuf version. Does not change during execution.
     */
    private final SemanticVersion hapiVersion;

    /**
     * The {@link BlockRecordFormat} used to serialize items for output.
     */
    private final BlockRecordFormat format;

    /**
     * The executor service to use for background tasks
     */
    private final ExecutorService executorService;

    /**
     * The lock to protect the following state
     */
    private final Lock lock = new ReentrantLock();

    /**
     * Future for running hash results of last running hash updates task
     */
    private CompletableFuture<Bytes> lastRecordHashingResult = null;

    /**
     * Future for running hash results of previous lastRecordHashingResult
     */
    private CompletableFuture<Bytes> lastRecordHashingResultNMinus1 = null;

    /**
     * Future for running hash results of previous, previous lastRecordHashingResult
     */
    private CompletableFuture<Bytes> lastRecordHashingResultNMinus2 = null;

    /**
     * Future for running hash results of previous, previous, previous lastRecordHashingResult
     */
    private CompletableFuture<Bytes> lastRecordHashingResultNMinus3 = null;

    /**
     * Future for the current record file writer, this will always get you the record file writer for the current file
     * being written
     */
    private CompletableFuture<BlockRecordWriter> currentRecordFileWriter = null;

    /**
     * Set in {@link #switchBlocks(long, long, Instant)}, keeps track of the current block number.
     */
    private long currentBlockNumber;

    /**
     * Construct {@link StreamFileProducerConcurrent}
     *
     * @param format          The format to use for the record stream
     * @param writerFactory   the factory used to create new {@link BlockRecordWriter} instances
     * @param executorService The executor service to use for background threads
     */
    @Inject
    public StreamFileProducerConcurrent(@NonNull final BlockRecordFormat format, @NonNull final BlockRecordWriterFactory writerFactory, @CommonExecutor @NonNull final ExecutorService executorService, @NonNull final SemanticVersion hapiVersion) {
        this.writerFactory = requireNonNull(writerFactory);
        this.format = requireNonNull(format);
        this.hapiVersion = requireNonNull(hapiVersion);
        this.executorService = requireNonNull(executorService);
    }

    // =================================================================================================================
    // Implementation of BlockRecordStreamProducer methods
    //
    // These methods are ALWAYS called on the "handle" thread.
    @Override
    public void initRunningHash(@NonNull final RunningHashes runningHashes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Bytes getRunningHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes getNMinus3RunningHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Bytes> switchBlocks(final long lastBlockNumber, final long newBlockNumber, @NonNull final Instant newBlockFirstTransactionConsensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Bytes> finishCurrentBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeRecordStreamItems(@NonNull final Stream<SingleTransactionRecord> recordStreamItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // =================================================================================================================
    // private implementation
    private BlockRecordWriter createBlockRecordWriter(@NonNull Bytes lastRunningHash, @NonNull final Instant startConsensusTime, final long blockNumber) {
        try {
            logger.debug("Starting new block record file for block {}", blockNumber);
            final var writer = writerFactory.create();
            final var startRunningHash = asHashObject(lastRunningHash);
            writer.init(hapiVersion, startRunningHash, startConsensusTime, blockNumber);
            return writer;
        } catch (final Exception e) {
            logger.error("Error creating record file writer", e);
            throw e;
        }
    }

    private CloseResult closeWriter(BlockRecordWriter writer, Bytes lastRunningHash) {
        // An error here is bad news. But at least, let us catch this error and log it, and
        // move forward with the next block.
        try {
            return new CloseResult(lastRunningHash, writer.close(asHashObject(lastRunningHash)), null);
        } catch (final Exception e) {
            return new CloseResult(lastRunningHash, null, e);
        }
    }

    private HashObject asHashObject(@NonNull final Bytes hash) {
        return new HashObject(HashAlgorithm.SHA_384, (int) hash.length(), hash);
    }

    private static CompletableFuture<Bytes> recordFileHashFuture(@NonNull final CompletableFuture<CloseResult> future) {
        requireNonNull(future);
        return future.thenCompose(result -> {
            if (result.failure() != null) {
                return failedFuture(result.failure());
            }
            return completedFuture(requireNonNull(result.recordFileHash()));
        });
    }
}
