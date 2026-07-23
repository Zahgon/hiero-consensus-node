// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap;

import static com.hedera.pbj.runtime.Codec.DEFAULT_MAX_DEPTH;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static com.swirlds.logging.legacy.LogMarker.TESTING_EXCEPTIONS_ACCEPTABLE_RECONNECT;
import static com.swirlds.logging.legacy.LogMarker.VIRTUAL_MERKLE_STATS;
import static com.swirlds.virtualmap.internal.Path.FIRST_LEFT_PATH;
import static com.swirlds.virtualmap.internal.Path.INVALID_PATH;
import static com.swirlds.virtualmap.internal.Path.ROOT_PATH;
import static com.swirlds.virtualmap.internal.Path.getLeftChildPath;
import static com.swirlds.virtualmap.internal.Path.getParentPath;
import static com.swirlds.virtualmap.internal.Path.getRightChildPath;
import static com.swirlds.virtualmap.internal.Path.getSiblingPath;
import static com.swirlds.virtualmap.internal.Path.isLeft;
import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.MINUTES;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.hashing.WritableMessageDigest;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.common.merkle.synchronization.utility.MerkleSynchronizationException;
import com.swirlds.common.merkle.synchronization.views.TeacherTreeView;
import com.swirlds.common.utility.Labeled;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.virtualmap.config.VirtualMapConfig;
import com.swirlds.virtualmap.config.VirtualMapReconnectMode;
import com.swirlds.virtualmap.datasource.VirtualDataSource;
import com.swirlds.virtualmap.datasource.VirtualDataSourceBuilder;
import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.AbstractVirtualRoot;
import com.swirlds.virtualmap.internal.RecordAccessor;
import com.swirlds.virtualmap.internal.VirtualRoot;
import com.swirlds.virtualmap.internal.cache.VirtualNodeCache;
import com.swirlds.virtualmap.internal.hash.FullLeafRehashHashListener;
import com.swirlds.virtualmap.internal.hash.VirtualHashListener;
import com.swirlds.virtualmap.internal.hash.VirtualHasher;
import com.swirlds.virtualmap.internal.merkle.VirtualMapMetadata;
import com.swirlds.virtualmap.internal.merkle.VirtualMapStatistics;
import com.swirlds.virtualmap.internal.pipeline.VirtualPipeline;
import com.swirlds.virtualmap.internal.reconnect.ConcurrentBlockingIterator;
import com.swirlds.virtualmap.internal.reconnect.TeacherPullVirtualTreeView;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.channels.ClosedByInterruptException;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.ValueReference;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.crypto.Hash;
import org.hiero.base.file.FileUtils;
import org.hiero.consensus.reconnect.config.ReconnectConfig;

/**
 * A Merkle tree that virtualizes all of its children, such that the child nodes
 * may not exist in RAM until they are required. Significantly, <strong>downward traversal in
 * the tree WILL NOT always returns consistent results until after hashes have been computed.</strong>
 * During the hash phase, all affected internal nodes are discovered and updated and "realized" into
 * memory. From that point, downward traversal through the tree will produce consistent results.
 *
 * <hr>
 * <p><strong>Virtualization</strong></p>
 *
 * <p>
 * All node data is persisted in a {@link VirtualDataSource}. The typical implementation would store node
 * data on disk. While an in-memory implementation may exist for various reasons (testing, benchmarking,
 * performance optimizations for certain scenarios), the best way to reason about this class is to
 * assume that the data source implementation is based on storing data on a filesystem.
 * <p>
 * Initially, the root node and other nodes are on disk and not in memory. When a client of the API
 * uses any of the map-like APIs, a leaf is read into memory. To make this more efficient, the leaf's
 * data is loaded lazily. Accessing the value causes the value to be read and deserialized from disk,
 * but does not cause the hash to be read or deserialized from disk. Central to the implementation is
 * avoiding as much disk access and deserialization as possible.
 * <p>
 * Each time a leaf is accessed, either for modification or reading, we first check an in-memory cache
 * to see if this leaf has already been accessed in some way. If so, we get it from memory directly and
 * avoid hitting the disk. The cache is shared across all copies of the map, so we actually check memory
 * for any existing versions going back to the oldest version that is still in memory (typically, a dozen
 * or so). If we have a cache miss there, then we go to disk, read an object, and place it in the cache,
 * if it will be modified later or is being modified now. We do not cache into memory records that are
 * only read.
 * <p>
 * One important optimization is avoiding accessing internal nodes during transaction handling. If a leaf
 * is added, we will need to create a new internal node, but we do not need to "walk up the tree" making
 * copies of the existing nodes. When we delete a leaf, we need to delete an internal node, but we don't
 * need to do anything special in that case either (except to delete it from our in memory cache). Avoiding
 * this work is important for performance, but it does lead to inconsistencies when traversing the children
 * of this node using an iterator, or any of the getChild methods on the class. This is because the state
 * of those internal nodes is unknown until we put in the work to sort them out. We do this efficiently during
 * the hashing process. Once hashing is complete, breadth or depth first traversal of the tree will be
 * correct and consistent for that version of the tree. It isn't hashing itself that makes the difference,
 * it is the method by which iteration happens.
 *
 * <hr>
 * <p><strong>Lifecycle</strong></p>
 * <p>
 * A {@link VirtualMap} is created at startup and copies are made as rounds are processed. Each map becomes
 * immutable through its map-like API after it is copied. Internal nodes can still be hashed until the hashing
 * round completes. Eventually, a map must be retired, and all in-memory references to the internal and leaf
 * nodes released for garbage collection, and all the data written to disk. It is <strong>essential</strong>
 * that data is written to disk in order from oldest to newest copy. Although maps may be released in any order,
 * they <strong>MUST</strong> be written to disk strictly in-order and only the oldest copy in memory can be
 * written. There cannot be an older copy in memory with a newer copy being written to disk.
 *
 * <hr>
 * <p><strong>Map-like Behavior</strong></p>
 * <p>
 * This class presents a map-like interface for getting and putting values. These values are stored
 * in the leaf nodes of this node's sub-tree. The map-like methods {@link #get(Bytes, Codec)},
 * {@link #put(Bytes, Object, Codec)}, and {@link #remove(Bytes, Codec)} can be used as a
 * fast and convenient way to read, add, modify, or delete the corresponding leaf nodes and
 * internal nodes. Indeed, you <strong>MUST NOT</strong> modify the tree structure directly, only
 * through the map-like methods.
 */
public final class VirtualMap extends AbstractVirtualRoot implements Labeled, VirtualRoot {

    /**
     * The number of elements to have in the buffer used during rehashing on start.
     */
    private static final int MAX_REHASHING_BUFFER_SIZE = 10_000_000;

    /**
     * Hardcoded virtual map label
     */
    public static final String LABEL = "state";

    private static final String NO_NULL_KEYS_ALLOWED_MESSAGE = "Null keys are not allowed";

    /**
     * Used for serialization.
     */
    public static final long CLASS_ID = 0xb881f3704885e853L;

    /**
     * Use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(VirtualMap.class);

    /**
     * Virtual Map platform configuration
     */
    @NonNull
    private final VirtualMapConfig virtualMapConfig;

    /**
     * This version number should be used to handle compatibility issues that may arise from any future changes
     */
    public static class ClassVersion {

        public static final int NO_VIRTUAL_ROOT_NODE = 4;
    }

    /**
     * @deprecated to be removed after 0.70 release
     */
    @Deprecated(forRemoval = true)
    public static final int MAX_LABEL_CHARS = 512;

    /**
     * A {@link VirtualDataSourceBuilder} used for creating instances of {@link VirtualDataSource}.
     * The data source used by this instance is created from this builder. The builder is needed
     * during reconnect to create a new data source based on a snapshot directory, or in
     * various other scenarios.
     */
    private final VirtualDataSourceBuilder dataSourceBuilder;

    /**
     * Provides access to the {@link VirtualDataSource} for tree data.
     * All instances of {@link VirtualMap} in the "family" (i.e. that are copies
     * going back to some first progenitor) share the exact same dataSource instance.
     */
    private final VirtualDataSource dataSource;

    /**
     * The target path for an asynchronous snapshot operation. Set to a non-null value when
     * an async snapshot is requested via {@link #createSnapshotAsync(Path)}, and cleared
     * back to {@code null} in {@link #flush()} after the snapshot completes, fails, or is cancelled.
     * Always set and cleared together with {@link #snapshotFuture}.
     * Set/read from multiple threads.
     */
    private final AtomicReference<Path> snapshotTargetPath = new AtomicReference<>();

    /**
     * A future that completes when an asynchronous snapshot operation finishes. Set to a non-null
     * value when an async snapshot is requested via {@link #createSnapshotAsync(Path)}, and cleared
     * back to {@code null} in {@link #flush()} after the snapshot completes, fails, or is cancelled.
     * The future is completed normally on success, completed exceptionally on error,
     * or may already be cancelled by the caller (e.g., on timeout) before {@link #flush()} runs.
     * Always set and cleared together with {@link #snapshotTargetPath}.
     * Set/read from multiple threads.
     */
    private final AtomicReference<CompletableFuture<Void>> snapshotFuture = new AtomicReference<>();

    /**
     * A cache for virtual tree nodes. This cache is very specific for this use case. The elements
     * in the cache are those nodes that were modified by this root node, or any copy of this node, that have
     * not yet been written to disk. This cache is used for two purposes. First, we avoid writing to
     * disk until the round is completed and hashed as both a performance enhancement and, more critically,
     * to avoid having to make the filesystem fast-copyable. Second, since modifications are not written
     * to disk, we must cache them here to return correct and consistent results to callers of the map-like APIs.
     * <p>
     * Deleted leaves are represented with records that have the "deleted" flag set.
     * <p>
     * Since this is fast-copyable and shared across all copies of a {@link VirtualMap}, it contains the changed
     * leaves over history. Since we always flush from oldest to newest, we know for certain that
     * anything here is at least as new as, or newer than, what is on disk. So we check it first whenever
     * we need a leaf. This allows us to keep the disk simple and not fast-copyable.
     */
    private final VirtualNodeCache cache;

    /**
     * A reference to the map metadata, such as the first leaf path, last leaf path, name ({@link VirtualMapMetadata}).
     */
    private final VirtualMapMetadata metadata;

    /**
     * An interface through which the {@link VirtualMap} can access record data from the cache and the
     * data source. By encapsulating this logic in a RecordAccessor, we make it convenient to access records
     * using a combination of different caches, states, and data sources, which becomes important for reconnect
     * and other uses.
     */
    private final RecordAccessor records;

    /**
     * The hasher is responsible for hashing data in a virtual merkle tree.
     */
    private final VirtualHasher hasher;

    /**
     * The {@link VirtualPipeline}, shared across all copies of a given {@link VirtualMap}, maintains the
     * lifecycle of the nodes, making sure they are merged or flushed or hashed in order and according to the
     * defined lifecycle rules. This class makes calls to the pipeline, and the pipeline calls back methods
     * defined in this class.
     */
    private final VirtualPipeline pipeline;

    /**
     * Hash of this root node. If null, the node isn't hashed yet.
     */
    private final AtomicReference<Hash> hash = new AtomicReference<>();

    /**
     * If true, then this copy of {@link VirtualMap} should eventually be flushed to disk. A heuristic is
     * used to determine which copy is flushed.
     */
    private final AtomicBoolean shouldBeFlushed = new AtomicBoolean(false);

    /**
     * Flush threshold. If greater than zero, then this virtual root will be flushed to disk, if
     * its estimated size exceeds the threshold. If this virtual root is explicitly requested to flush
     * using {@link #enableFlush()}, the threshold is not taken into consideration.
     *
     * <p>By default, the threshold is set to {@link VirtualMapConfig#copyFlushCandidateThreshold()}. The
     * threshold is inherited by all copies.
     */
    private final AtomicLong flushCandidateThreshold = new AtomicLong();

    /**
     * This latch is used to implement {@link #waitUntilFlushed()}.
     */
    private final CountDownLatch flushLatch = new CountDownLatch(1);

    /**
     * Specifies whether this current copy has been flushed. This will only be true if {@link #shouldBeFlushed}
     * is true, and it has been flushed.
     */
    private final AtomicBoolean flushed = new AtomicBoolean(false);

    /**
     * Specifies whether this current copy hsa been merged. This will only be true if {@link #shouldBeFlushed}
     * is false, and it has been merged.
     */
    private final AtomicBoolean merged = new AtomicBoolean(false);

    private final long fastCopyVersion;

    private final VirtualMapStatistics statistics;

    /**
     * This reference is used to assert that there is only one thread modifying the VM at a time.
     * NOTE: This field is used *only* if assertions are enabled, otherwise it always has null value.
     */
    private final AtomicReference<Thread> currentModifyingThreadRef = new AtomicReference<>(null);

    /**
     * Create a new {@link VirtualMap}.
     *
     * @param dataSourceBuilder
     * 		The data source builder. Must not be null.
     * @param configuration platform configuration
     */
    public VirtualMap(@NonNull final VirtualDataSourceBuilder dataSourceBuilder, @NonNull final Configuration configuration) {
        this.fastCopyVersion = 0L;
        this.virtualMapConfig = requireNonNull(configuration.getConfigData(VirtualMapConfig.class));
        this.flushCandidateThreshold.set(virtualMapConfig.copyFlushCandidateThreshold());
        this.dataSourceBuilder = requireNonNull(dataSourceBuilder);
        this.dataSource = dataSourceBuilder.build(LABEL, null, true, false);
        this.metadata = new VirtualMapMetadata();
        this.statistics = new VirtualMapStatistics(LABEL);
        this.statistics.setSize(size());
        final int hashChunkHeight = this.dataSource.getHashChunkHeight();
        this.hasher = new VirtualHasher(virtualMapConfig);
        this.cache = new VirtualNodeCache(virtualMapConfig, hashChunkHeight, this.dataSource::loadHashChunk);
        this.records = new RecordAccessor(this.metadata, hashChunkHeight, this.cache, this.dataSource);
        this.pipeline = new VirtualPipeline(virtualMapConfig, LABEL);
        this.pipeline.registerCopy(this);
    }

    /**
     * Create a virtual map from a snapshot
     * @param dataSourceBuilder the data source builder. Must not be null.
     * @param configuration platform configuration
     * @param snapshotPath path to the snapshot directory. Must not be null.
     */
    private VirtualMap(@NonNull final VirtualDataSourceBuilder dataSourceBuilder, @NonNull final Configuration configuration, @NonNull final Path snapshotPath) {
        requireNonNull(snapshotPath);
        this.fastCopyVersion = 0L;
        this.virtualMapConfig = requireNonNull(configuration.getConfigData(VirtualMapConfig.class));
        this.flushCandidateThreshold.set(virtualMapConfig.copyFlushCandidateThreshold());
        this.dataSourceBuilder = requireNonNull(dataSourceBuilder);
        this.dataSource = dataSourceBuilder.build(LABEL, snapshotPath, true, false);
        this.metadata = new VirtualMapMetadata(this.dataSource.getFirstLeafPath(), this.dataSource.getLastLeafPath());
        this.statistics = new VirtualMapStatistics(LABEL);
        this.statistics.setSize(size());
        final int hashChunkHeight = this.dataSource.getHashChunkHeight();
        this.hasher = new VirtualHasher(virtualMapConfig);
        this.cache = new VirtualNodeCache(virtualMapConfig, hashChunkHeight, this.dataSource::loadHashChunk);
        this.records = new RecordAccessor(this.metadata, hashChunkHeight, this.cache, this.dataSource);
        this.pipeline = new VirtualPipeline(virtualMapConfig, LABEL);
        this.pipeline.registerCopy(this);
    }

    /**
     * Create a copy of the given source.
     *
     * @param source
     * 		must not be null.
     */
    private VirtualMap(final VirtualMap source) {
        this.fastCopyVersion = source.fastCopyVersion + 1;
        this.virtualMapConfig = source.virtualMapConfig;
        this.flushCandidateThreshold.set(source.flushCandidateThreshold.get());
        this.dataSourceBuilder = source.dataSourceBuilder;
        this.dataSource = source.dataSource;
        this.metadata = source.metadata.copy();
        this.statistics = source.statistics;
        this.statistics.setSize(size());
        final int hashChunkHeight = this.dataSource.getHashChunkHeight();
        this.hasher = source.hasher;
        this.cache = source.cache.copy();
        this.records = new RecordAccessor(this.metadata, hashChunkHeight, this.cache, this.dataSource);
        this.pipeline = source.pipeline;
        if (this.pipeline.isTerminated()) {
            throw new IllegalStateException("A fast-copy was made of a VirtualMap with a terminated pipeline!");
        }
        this.pipeline.registerCopy(this);
    }

    /**
     * Creates a fully initialized {@link VirtualMap} after a reconnect operation on the learner
     * side has completed.
     *
     * <p>The resulting map is registered with a fresh {@link VirtualPipeline} and is immediately
     * ready for use.
     *
     * @param virtualMapConfig  the virtual map configuration
     * @param dataSourceBuilder the data source builder
     * @param dataSource        the data source containing the reconnected state
     * @param metadata          metadata describing the reconnected tree (size, first/last leaf paths)
     * @param statistics        statistics object carried over from the original map
     * @param hasher            the virtual hasher instance
     * @param reconnectHash     the root hash produced by the reconnect hashing process; may be
     *                          {@code null} for empty trees (hash is computed lazily in that case)
     */
    VirtualMap(@NonNull final VirtualMapConfig virtualMapConfig, @NonNull final VirtualDataSourceBuilder dataSourceBuilder, @NonNull final VirtualDataSource dataSource, @NonNull final VirtualMapMetadata metadata, @NonNull final VirtualMapStatistics statistics, @NonNull final VirtualHasher hasher, @Nullable final Hash reconnectHash) {
        this.fastCopyVersion = 0;
        this.virtualMapConfig = requireNonNull(virtualMapConfig);
        this.flushCandidateThreshold.set(virtualMapConfig.copyFlushCandidateThreshold());
        this.dataSourceBuilder = requireNonNull(dataSourceBuilder);
        this.dataSource = requireNonNull(dataSource);
        this.metadata = requireNonNull(metadata);
        this.statistics = requireNonNull(statistics);
        this.statistics.setSize(size());
        // Set the hash directly from the reconnect hashing result.
        // For empty trees reconnectHash may be null; getHash() will trigger lazy computation.
        this.hash.set(reconnectHash);
        final int hashChunkHeight = this.dataSource.getHashChunkHeight();
        this.hasher = requireNonNull(hasher);
        this.cache = new VirtualNodeCache(virtualMapConfig, hashChunkHeight, this.dataSource::loadHashChunk);
        this.records = new RecordAccessor(this.metadata, hashChunkHeight, this.cache, this.dataSource);
        this.pipeline = new VirtualPipeline(virtualMapConfig, LABEL);
        this.pipeline.registerCopy(this);
    }

    void fullLeafRehashIfNecessary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualNodeCache getCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RecordAccessor getRecords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Exposed for tests only.
    public VirtualPipeline getPipeline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---- Package-private accessors for VirtualMapReconnect ----
    @NonNull
    VirtualDataSourceBuilder getDataSourceBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    VirtualMapStatistics getStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    VirtualHasher getHasher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    VirtualMapConfig getVirtualMapConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRegisteredToPipeline(final VirtualPipeline pipeline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void destroyNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsKey(final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <V> V get(@NonNull final Bytes key, final Codec<V> valueCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int valueParseMaxSizeBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @SuppressWarnings("rawtypes")
    public Bytes getBytes(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <V> void put(@NonNull final Bytes key, @Nullable final V value, @Nullable final Codec<V> valueCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putBytes(@NonNull final Bytes keyBytes, @Nullable final Bytes valueBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <V> void put(final Bytes key, final V value, final Codec<V> valueCodec, final Bytes valueBytes) {
        throwIfImmutable();
        assert !isHashed() : "Cannot modify already hashed node";
        assert currentModifyingThreadRef.compareAndSet(null, Thread.currentThread());
        try {
            requireNonNull(key, NO_NULL_KEYS_ALLOWED_MESSAGE);
            final long path = records.findPath(key);
            if (path == INVALID_PATH) {
                // The key is not stored. So add a new entry and return.
                add(key, value, valueCodec, valueBytes);
                statistics.countAddedEntities();
                statistics.setSize(metadata.getSize());
                return;
            }
            // Check the leaf is in cache, so we can reuse its old path. If not, the leaf is in
            // the data source, and the path above can be used as the old path
            final VirtualLeafBytes<V> existing = cache.lookupLeafByPath(path);
            final VirtualLeafBytes<V> updated;
            if (existing != null) {
                updated = valueCodec != null ? existing.withValue(value, valueCodec) : existing.withValueBytes(valueBytes);
            } else {
                // There is a leaf with the given key (because path != INVALID_PATH), but it
                // isn't in the cache, so it must be on disk. Loading the record from disk
                // with records.findLeafRecord() would be expensive and actually not needed.
                // The path and the key are known, it's enough to create a new record and
                // mark it as not moved
                updated = valueCodec != null ? new VirtualLeafBytes<>(path, false, key, value, valueCodec) : new VirtualLeafBytes<>(path, false, key, valueBytes);
            }
            cache.putLeaf(updated);
            statistics.countUpdatedEntities();
        } finally {
            assert currentModifyingThreadRef.compareAndSet(Thread.currentThread(), null);
        }
    }

    public <V> V remove(@NonNull final Bytes key, @NonNull final Codec<V> valueCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes remove(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Shutdown implementation
     **/
    @Override
    public void onShutdown(final boolean immediately) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void closeDataSource() {
        // Shut down the data source. If this doesn't shut things down, then there isn't
        // much we can do aside from logging the fact. The node may well die before too long
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (final Exception e) {
                logger.error(EXCEPTION.getMarker(), "Could not close the dataSource after all copies were destroyed", e);
            }
        }
    }

    /*
     * Merge implementation
     **/
    @Override
    public void merge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMerged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Flush implementation
     **/
    public void enableFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlushCandidateThreshold(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getFlushCandidateThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean shouldBeFlushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFlushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void waitUntilFlushed() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void flush(VirtualNodeCache cacheToFlush, VirtualMapMetadata stateToUse, VirtualDataSource ds) {
        try {
            // Get the leaves that were changed and sort them by path so that lower paths come first
            final Stream<VirtualLeafBytes> dirtyLeaves = cacheToFlush.dirtyLeavesForFlush(stateToUse.getFirstLeafPath(), stateToUse.getLastLeafPath());
            // Get the deleted leaves
            final Stream<VirtualLeafBytes> deletedLeaves = cacheToFlush.deletedLeaves();
            // Save the dirty hashes
            final Stream<VirtualHashChunk> dirtyHashes = cacheToFlush.dirtyHashesForFlush(stateToUse.getLastLeafPath());
            ds.saveRecords(stateToUse.getFirstLeafPath(), stateToUse.getLastLeafPath(), dirtyHashes, dirtyLeaves, deletedLeaves, false);
        } catch (final ClosedByInterruptException ex) {
            logger.info(TESTING_EXCEPTIONS_ACCEPTABLE_RECONNECT.getMarker(), "flush interrupted - this is probably not an error " + "if this happens shortly after a reconnect");
            Thread.currentThread().interrupt();
        } catch (final IOException ex) {
            logger.error(EXCEPTION.getMarker(), "Error while flushing VirtualMap", ex);
            throw new UncheckedIOException(ex);
        }
    }

    @Override
    public long estimatedSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualDataSource getDataSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualMapMetadata getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Implementation of MerkleInternal and associated APIs
     **/
    /**
     * {@inheritDoc}
     * @deprecated this method can be safely removed once we switch to pull-based reconnect,
     * see <a href="https://github.com/hiero-ledger/hiero-consensus-node/issues/12648">issue #12648</a>
     */
    @Deprecated(forRemoval = true)
    @Override
    public long getClassId() {
        // This class id is still required for the reconnect code
        return CLASS_ID;
    }

    @Override
    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Hashing implementation
    @Override
    public boolean isSelfHashing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This class is self-hashing, it doesn't use inherited {@link #setHash} method. Instead,
     * the hash is set using this private method.
     *
     * @param value Hash value to set
     */
    private void setHashPrivate(@Nullable final Hash value) {
        hash.set(value);
    }

    @Override
    public void setHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void invalidateHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHashed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void computeHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    VirtualDataSource detachAsDataSourceCopy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RecordAccessor detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a snapshot of this map's data source. This method must be called only when
     * the lifecycle thread is paused to make sure no data is flushed to the data source
     * while the copy is prepared. The base path to the snapshot is returned.
     */
    private Path dataSourceSnapshot() {
        if (isDestroyed()) {
            throw new IllegalStateException("Can't make data source copy: virtual map copy is already destroyed");
        }
        if (!isImmutable()) {
            throw new IllegalStateException("Can't make data source copy: virtual map copy is mutable");
        }
        if (!isHashed()) {
            throw new IllegalStateException("Can't make data source copy: virtual map copy isn't hashed");
        }
        return dataSourceBuilder.snapshot(null, dataSource);
    }

    /*
     * Reconnect Implementation
     **/
    public TeacherTreeView buildTeacherView(@NonNull final ReconnectConfig reconnectConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerMetrics(@NonNull final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void warm(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ----------------------
    /**
     * Adds a new leaf with the given key and value. The precondition to calling this
     * method is that the key DOES NOT have a corresponding leaf already either in the
     * cached leaves or in the data source.
     *
     * @param key
     * 		A non-null key. Previously validated.
     * @param value
     * 		The value to add. May be null.
     */
    private <V> void add(@NonNull final Bytes key, @Nullable final V value, @Nullable final Codec<V> valueCodec, @Nullable final Bytes valueBytes) {
        throwIfImmutable();
        assert !isHashed() : "Cannot modify already hashed node";
        // We're going to imagine what happens to the leaf and the tree without
        // actually bringing into existence any nodes. Virtual Virtual!! SUPER LAZY FTW!!
        // We will compute the new leaf path below, and ultimately set it on the leaf.
        long leafPath;
        // Find the lastLeafPath which will tell me the new path for this new item
        final long lastLeafPath = metadata.getLastLeafPath();
        if (lastLeafPath == INVALID_PATH) {
            // There are no leaves! So this one will just go left on the root
            leafPath = getLeftChildPath(ROOT_PATH);
            metadata.setLastLeafPath(leafPath);
            metadata.setFirstLeafPath(leafPath);
        } else if (isLeft(lastLeafPath)) {
            // The only time that lastLeafPath is a left node is if the parent is root.
            // In all other cases, it will be a right node. So we can just add this
            // to root.
            leafPath = getRightChildPath(ROOT_PATH);
            metadata.setLastLeafPath(leafPath);
        } else {
            // We have to make some modification to the tree because there is not
            // an open position on root. So we need to pick a node where a leaf currently exists
            // and then swap it out with a parent, move the leaf to the parent as the
            // "left", and then we can put the new leaf on the right. It turns out,
            // the slot is always the firstLeafPath
            final long firstLeafPath = metadata.getFirstLeafPath();
            final long nextFirstLeafPath = firstLeafPath + 1;
            // The firstLeafPath points to the old leaf that we want to replace.
            // Get the old leaf.
            final VirtualLeafBytes<?> oldLeaf = records.findLeafRecord(firstLeafPath);
            requireNonNull(oldLeaf);
            cache.clearLeafPath(firstLeafPath);
            cache.putLeaf(oldLeaf.withPath(getLeftChildPath(firstLeafPath)));
            // Create a new internal node that is in the position of the old leaf and attach it to the parent
            // on the left side. Put the new item on the right side of the new parent.
            leafPath = getRightChildPath(firstLeafPath);
            // Save the first and last leaf paths
            metadata.setLastLeafPath(leafPath);
            metadata.setFirstLeafPath(nextFirstLeafPath);
        }
        statistics.setSize(metadata.getSize());
        // FUTURE WORK: make VirtualLeafBytes.<init>(path, key, value, codec, bytes) public?
        final VirtualLeafBytes<V> newLeaf = valueCodec != null ? new VirtualLeafBytes<>(leafPath, key, value, valueCodec) : new VirtualLeafBytes<>(leafPath, key, valueBytes);
        cache.putLeaf(newLeaf);
    }

    @Override
    public long getFastCopyVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VirtualMap copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void createSnapshot(@NonNull final Path outputDirectory) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> createSnapshotAsync(@NonNull final Path outputDirectory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static VirtualMap loadFromDirectory(@NonNull final Path snapshotPath, @NonNull final Configuration configuration, @NonNull Supplier<VirtualDataSourceBuilder> dataSourceBuilderSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Implementation of Map-like methods
     **/
    /*
     * Gets the number of elements in this map.
     *
     * @return The number of key/value pairs in the map.
     */
    public long size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Gets whether this map is empty.
     *
     * @return True if the map is empty
     */
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
