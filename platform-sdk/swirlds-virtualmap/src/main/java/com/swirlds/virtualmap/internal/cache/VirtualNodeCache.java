// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.cache;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.VIRTUAL_MERKLE_STATS;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.function.CheckedFunction;
import com.swirlds.base.state.MutabilityException;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.config.VirtualMapConfig;
import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.Path;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.FastCopyable;
import org.hiero.base.concurrent.futures.StandardFuture;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.exceptions.PlatformException;
import org.hiero.base.exceptions.ReferenceCountException;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;

/**
 * A cache for virtual merkel trees.
 * <p>
 * At genesis, a virtual merkel tree has an empty {@link VirtualNodeCache} and no data on disk. As values
 * are added to the tree, corresponding {@link VirtualLeafBytes}s are added to the cache. When the round
 * completes, a fast-copy of the tree is made, along with a fast-copy of the cache. Any new changes to the
 * modifiable tree are done through the corresponding copy of the cache. The original tree and original
 * cache have <strong>IMMUTABLE</strong> leaf data. The original tree is then submitted to multiple hashing
 * threads. All hashed internal and leaf nodes are grouped into {@link VirtualHashChunk}s and put to the
 * node cache.
 * <p>
 * Eventually, there are multiple copies of the cache in memory. It may become necessary to merge two
 * caches together. The {@link #merge()} method is provided to merge a cache with the one-prior cache.
 * These merges are non-destructive, meaning it is OK to continue to query against a cache that has been merged.
 * <p>
 * At some point, the cache should be flushed to disk. This is done by calling the {@link #dirtyLeavesForFlush(long,
 * long)} and {@link #dirtyHashesForFlush(long)} methods and sending them to the code responsible for flushing. The
 * cache itself knows nothing about the data source or how to save data, it simply maintains a record of mutations
 * so that some other code can perform the flushing.
 * <p>
 * A cache is {@link FastCopyable}, so that each copy of the {@link VirtualMap} has a corresponding copy of the
 * {@link VirtualNodeCache}, at the same version. It keeps track of immutability of leaf data and internal
 * data separately, since the set of dirty leaves in a copy is added during {@code handleTransaction}
 * (which uses the most current copy), but the set of dirty internals during the {@code hashing} phase,
 * which is always one-copy removed from the current copy.
 * <p>
 * Caches have pointers to the next and previous caches in the chain of copies. This is necessary to support
 * merging of two caches (we could have added API to explicitly merge two caches together, but our use case
 * only supports merging a cache and its next-of-kin (the next copy in the chain), so we made this the only
 * supported case in the API).
 * <p>
 * The {@link VirtualNodeCache} was designed with our specific performance requirements in mind. We need to
 * maintain a chain of mutations over versions (the so-called map-of-lists approach to a fast-copy data
 * structure), yet we need to be able to get all mutations for a given version quickly, and we need to release
 * memory back to the garbage collector quickly. We also need to maintain the mutations for leaf data, for
 * which leaves occupied a given path, and for the internal node hashes at a given path.
 * <p>
 * To fulfill these design requirements, each "chain" of caches share three different indexes:
 * {@link #keyToDirtyLeafIndex}, {@link #pathToDirtyKeyIndex}, and {@link #idToDirtyHashChunkIndex}.
 * Each of these is a map from either the leaf key or a path (long) to a custom linked list data structure. Each element
 * in the list is a {@link Mutation} with a reference to the data item (either a {@link VirtualHashChunk}
 * or a {@link VirtualLeafBytes}, depending on the list), and a reference to the next {@link Mutation}
 * in the list. In this way, given a leaf key or path (based on the index), you can get the linked list and
 * walk the links from mutation to mutation. The most recent mutation is first in the list, the oldest mutation
 * is last. There is at most one mutation per cache per entry in one of these indexes. If a leaf value is modified
 * twice in a single cache, only a single mutation exists recording the most recent change. There is no need to
 * keep track of multiple mutations per cache instance for the same leaf or internal node.
 * <p>
 * If there is one non-obvious gotcha that you *MUST* be aware of to use this class, it is that a record
 * (leaf or hash chunk) *MUST NOT BE REUSED ACROSS CACHE INSTANCES*. If I create a leaf record, and put it
 * into {@code cache0}, and then create a copy of {@code cache0} called {@code cache1}, I *MUST NOT* put
 * the same leaf record into {@code cache1} or modify the old leaf record, otherwise I will pollute
 * {@code cache0} with a leaf modified outside of the lifecycle for that cache. Instead, I must make a
 * fast copy of the leaf record and put *that* copy into {@code cache1}.
 */
@SuppressWarnings("rawtypes")
public final class VirtualNodeCache implements FastCopyable {

    private static final Logger logger = LogManager.getLogger(VirtualNodeCache.class);

    /**
     * A special {@link VirtualLeafBytes} that represents a deleted leaf. At times, the {@link VirtualMap}
     * will ask the cache for a leaf either by key or path. At such times, if we determine by looking at
     * the mutation that the leaf has been deleted, we will return this singleton instance.
     */
    public static final VirtualLeafBytes<?> DELETED_LEAF_RECORD = new VirtualLeafBytes<>(-1, Bytes.EMPTY, null, null);

    /**
     * Thread pool used to asynchronously clean up the indexes on cache release.
     */
    private final Executor cleaningPool;

    /**
     * The fast-copyable version of the cache. This version number is auto-incrementing and set
     * at construction time and cannot be changed, unless the cache is created through deserialization,
     * in which case it is set during deserialization and not changed thereafter.
     */
    private final AtomicLong fastCopyVersion = new AtomicLong(0L);

    // Pointers to the next and previous versions of VirtualNodeCache. When released,
    // the pointers are fixed so that next and prev point to each other instead of this
    // instance. The only time that these can be changed is during merge or release.
    // We only use these references during merging, otherwise we wouldn't even need them...
    /**
     * A reference to the next (older) version in the chain of copies. The reference is null
     * if this is the last copy in the chain.
     */
    private final AtomicReference<VirtualNodeCache> next = new AtomicReference<>();

    /**
     * A reference to the previous (newer) version in the chain of copies. The reference is
     * null if this is the first copy in the chain. This is needed to support merging.
     */
    private final AtomicReference<VirtualNodeCache> prev = new AtomicReference<>();

    /**
     * Height (number of ranks) in hash chunks. It must match chunk height at the data source level.
     */
    private final int hashChunkHeight;

    /**
     * Hash chunk loader, used to load chunks by chunk IDs. Usually, the current data source.
     */
    private final CheckedFunction<Long, VirtualHashChunk, IOException> hashChunkLoader;

    /**
     * A shared index of keys (K) to the linked lists that contain the values for that key
     * across different versions. The value is a reference to the
     * first {@link Mutation} in the list.
     * <p>
     * For example, the key "APPLE" might point to a {@link Mutation} that refers to the 3rd
     * copy, where "APPLE" was first modified. We simply follow the {@link Mutation} to that
     * {@link Mutation} and return the associated leaf value.
     * <p>
     * <strong>ONE PER CHAIN OF CACHES</strong>.
     */
    private final Map<Bytes, Mutation<Bytes, VirtualLeafBytes>> keyToDirtyLeafIndex;

    /**
     * A shared index of paths to leaves, via {@link Mutation}s. Works the same as {@link #keyToDirtyLeafIndex}.
     * <p>
     * <strong>ONE PER CHAIN OF CACHES</strong>.
     */
    private final Map<Long, Mutation<Long, Bytes>> pathToDirtyKeyIndex;

    /**
     * A shared index of chunk IDs to hash chunks, via {@link Mutation}s. Works the same as {@link #keyToDirtyLeafIndex}.
     *
     * <p><strong>ONE PER CHAIN OF CACHES</strong>.
     */
    private final Map<Long, Mutation<Long, VirtualHashChunk>> idToDirtyHashChunkIndex;

    /**
     * Whether this instance is released. A released cache is often the last in the
     * chain, but may be any in the middle of the chain. However, you cannot
     * call {@link #release()} on any cache except <strong>the last</strong> one
     * in the chain. To release an intermediate instance, call {@link #merge()}.
     */
    private final AtomicBoolean released = new AtomicBoolean(false);

    /**
     * Whether the <strong>leaf</strong> indexes in this cache are immutable. We track
     * immutability of leaves and internal nodes separately, because leaves are only
     * modified on the head of the chain (the most recent version).
     */
    private final AtomicBoolean leafIndexesAreImmutable = new AtomicBoolean(false);

    /**
     * Whether the <strong>internal node</strong> indexes in this cache are immutable.
     * It turns out that we do not have an easy way to know when a cache is no longer
     * involved in hashing, unless the {@link VirtualMap} tells it. So we add a method,
     * {@link #seal()}, to the virtual map which is called at the end of hashing to
     * let us know that the cache should be immutable from this point forward. Note that
     * an immutable cache can still be merged and released.
     * <p>
     * Since during the {@code handleTransaction} phase there should be no hashing going on,
     * we start off with this being set to true, just to catch bugs or false assumptions.
     */
    private final AtomicBoolean hashesAreImmutable = new AtomicBoolean(true);

    /**
     * A set of all modifications to leaves that occurred in this version of the cache.
     * Note that this isn't actually a set, we have to sort and filter duplicates later.
     * <p>
     * <strong>ONE PER CACHE INSTANCE</strong>.
     */
    private volatile ConcurrentArray<Mutation<Bytes, VirtualLeafBytes>> dirtyLeaves = new ConcurrentArray<>();

    /**
     * A set of leaf path changes that occurred in this version of the cache. This is separate
     * from dirtyLeaves because dirtyLeaves captures the history of changes to leaves, while
     * this captures the history of which leaves lived at a given path.
     * Note that this isn't actually a set, we have to sort and filter duplicates later.
     * <p>
     * <strong>ONE PER CACHE INSTANCE</strong>.
     */
    private volatile ConcurrentArray<Mutation<Long, Bytes>> dirtyLeafPaths = new ConcurrentArray<>();

    /**
     * A set of all modifications to hash chunks that occurred in this version of the cache.
     * We use a list as an optimization, but it requires us to filter out mutations for the
     * same key or path from multiple versions.
     * Note that this isn't actually a set, we have to sort and filter duplicates later.
     *
     * <p><strong>ONE PER CACHE INSTANCE</strong>.
     */
    private volatile ConcurrentArray<Mutation<Long, VirtualHashChunk>> dirtyHashChunks = new ConcurrentArray<>();

    /**
     * Estimated size of all leaf records in dirtyLeaves. This size is calculated lazily during
     * the first call to {@link #getEstimatedSize()}. This method may only be called after
     * {@link #leafIndexesAreImmutable} is updated to true.
     */
    private final AtomicLong estimatedLeavesSizeInBytes = new AtomicLong(0);

    /**
     * Estimated size of all hashes in dirtyHashes. This size is updated on every hash operation
     * (put, delete).
     */
    private final AtomicLong estimatedHashesSizeInBytes = new AtomicLong(0);

    /**
     * Indicates if this virtual cache instance contains mutations from older cache versions
     * as a result of cache merge operation.
     */
    private final AtomicBoolean mergedCopy = new AtomicBoolean(false);

    /**
     * A shared lock that prevents two copies from being merged/released at the same time. For example,
     * one thread might be merging two caches while another thread is releasing the oldest copy. These
     * all happen completely in parallel, but we have some bookkeeping which should be done inside
     * a critical section.
     */
    private final ReentrantLock releaseLock;

    /**
     * lastReleased serves as a lock shared by a VirtualNodeCache family.
     * It provides needed synchronization between purge() and snapshot() (see #5838).
     * It didn't have to be atomic, just a reference to mutable long.
     * Purge() may be blocked by snapshot() until it finishes.
     * Snapshot(), however, should not be blocked for long by purge().
     * lastReleased ensures that snapshot() is aware of which version should not be included in
     * the snapshot.
     */
    private final AtomicLong lastReleased;

    /**
     * Platform configuration for VirtualMap
     */
    @NonNull
    private final VirtualMapConfig virtualMapConfig;

    /**
     * Create a new VirtualNodeCache. The cache will be the first in the chain. It will get a
     * fastCopyVersion of zero, and create the shared data structures.
     *
     * @param virtualMapConfig platform configuration for VirtualMap
     * @param hashChunkHeight virtual hash chunk height
     * @param hashChunkLoader virtual hash chunk loader, must not be null
     */
    public VirtualNodeCache(@NonNull final VirtualMapConfig virtualMapConfig, final int hashChunkHeight, @NonNull final CheckedFunction<Long, VirtualHashChunk, IOException> hashChunkLoader) {
        this(virtualMapConfig, hashChunkHeight, hashChunkLoader, 0);
    }

    /**
     * Create a new VirtualNodeCache. The cache will be the first in the chain. It will get the
     * specified fastCopyVersion, and create the shared data structures.
     *
     * @param virtualMapConfig platform configuration for VirtualMap
     * @param hashChunkHeight virtual hash chunk height
     * @param hashChunkLoader virtual hash chunk loader, must not be null
     * @param fastCopyVersion  the version of this cache
     */
    public VirtualNodeCache(@NonNull final VirtualMapConfig virtualMapConfig, final int hashChunkHeight, @NonNull final CheckedFunction<Long, VirtualHashChunk, IOException> hashChunkLoader, final long fastCopyVersion) {
        this.hashChunkHeight = hashChunkHeight;
        this.hashChunkLoader = requireNonNull(hashChunkLoader);
        this.keyToDirtyLeafIndex = new ConcurrentHashMap<>();
        this.pathToDirtyKeyIndex = new ConcurrentHashMap<>();
        this.idToDirtyHashChunkIndex = new ConcurrentHashMap<>();
        this.releaseLock = new ReentrantLock();
        this.lastReleased = new AtomicLong(-1L);
        this.fastCopyVersion.set(fastCopyVersion);
        this.virtualMapConfig = requireNonNull(virtualMapConfig);
        if (Boolean.getBoolean("syncCleaningPool")) {
            cleaningPool = Runnable::run;
        } else {
            final ThreadPoolExecutor pool = new ThreadPoolExecutor(virtualMapConfig.getNumCleanerThreads(), virtualMapConfig.getNumCleanerThreads(), 60L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), new ThreadConfiguration(getStaticThreadManager()).setThreadGroup(new ThreadGroup("virtual-cache-cleaners")).setComponent("virtual-map").setThreadName("cache-cleaner").setExceptionHandler((t, ex) -> logger.error(EXCEPTION.getMarker(), "Failed to purge unneeded key/mutationList pairs", ex)).buildFactory());
            pool.allowCoreThreadTimeOut(true);
            cleaningPool = pool;
        }
    }

    /**
     * Create a copy of the cache. The resulting copy will have a reference to the previous cache,
     * and the previous cache will have a reference to the copy. The copy will have a fastCopyVersion
     * that is one greater than the one it copied from. It will share some data structures. Critically,
     * it will modify the {@link #hashesAreImmutable} to be false so that the older copy
     * can be hashed.
     *
     * @param source
     * 		Cannot be null and must be the most recent version!
     */
    @SuppressWarnings("CopyConstructorMissesField")
    private VirtualNodeCache(final VirtualNodeCache source) {
        // Make sure this version is exactly 1 greater than source
        this.fastCopyVersion.set(source.fastCopyVersion.get() + 1);
        this.hashChunkHeight = source.hashChunkHeight;
        this.hashChunkLoader = source.hashChunkLoader;
        // Get a reference to the shared data structures
        this.keyToDirtyLeafIndex = source.keyToDirtyLeafIndex;
        this.pathToDirtyKeyIndex = source.pathToDirtyKeyIndex;
        this.idToDirtyHashChunkIndex = source.idToDirtyHashChunkIndex;
        this.releaseLock = source.releaseLock;
        this.lastReleased = source.lastReleased;
        this.virtualMapConfig = source.virtualMapConfig;
        this.cleaningPool = source.cleaningPool;
        // The source now has immutable leaves and mutable internals
        source.prepareForHashing();
        // Wire up the next & prev references
        this.next.set(source);
        source.prev.set(this);
    }

    /**
     * Create a new VirtualNodeCache with a provided cleaning pool.
     * Used by {@link #snapshot()} to create snapshot caches that inherit
     * the parent's pool instead of creating a new one.
     */
    private VirtualNodeCache(@NonNull final VirtualMapConfig virtualMapConfig, final int hashChunkHeight, @NonNull final CheckedFunction<Long, VirtualHashChunk, IOException> hashChunkLoader, final long fastCopyVersion, @NonNull final Executor cleaningPool) {
        this.hashChunkHeight = hashChunkHeight;
        this.hashChunkLoader = requireNonNull(hashChunkLoader);
        this.keyToDirtyLeafIndex = new ConcurrentHashMap<>();
        this.pathToDirtyKeyIndex = new ConcurrentHashMap<>();
        this.idToDirtyHashChunkIndex = new ConcurrentHashMap<>();
        this.releaseLock = new ReentrantLock();
        this.lastReleased = new AtomicLong(-1L);
        this.fastCopyVersion.set(fastCopyVersion);
        this.virtualMapConfig = requireNonNull(virtualMapConfig);
        this.cleaningPool = requireNonNull(cleaningPool);
    }

    @SuppressWarnings("unchecked")
    @Override
    public VirtualNodeCache copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prepareForHashing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDestroyed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void merge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void seal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------------------------------------------------------------
    // API for caching leaves.
    //
    // The mutation APIs can **ONLY** be called on the handleTransaction thread and only on the
    // most recent copy. The query APIs can be called from any thread.
    // --------------------------------------------------------------------------------------------
    public void putLeaf(@NonNull final VirtualLeafBytes leaf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteLeaf(@NonNull final VirtualLeafBytes leaf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearLeafPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualLeafBytes lookupLeafByKey(final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualLeafBytes lookupLeafByPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<VirtualLeafBytes> dirtyLeavesForHash(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<VirtualLeafBytes> dirtyLeavesForFlush(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a stream of dirty leaves <strong>from this cache instance</strong>. Deleted leaves are not included
     * in this stream.
     *
     * <p>
     * This method is called for two purposes. First, to get dirty leaves to hash a single virtual map copy. The
     * resulting stream is expected to be sorted. No duplicate entries are expected in this case, as within a
     * single version there may not be duplicates. Second, to get dirty leaves to flush them to disk. In this
     * case, the stream doesn't need to be sorted, but there may be duplicated entries from different versions.
     *
     * <p>
     * This method may be called concurrently from multiple threads (although in practice, this should never happen).
     *
     * @param firstLeafPath
     * 		The first leaf path to receive in the results. It is possible, through merging of multiple rounds,
     * 		for the data to have leaf data that is outside the expected range for the {@link VirtualMap} of
     * 		this cache. We need to provide the leaf boundaries to compensate for this.
     * @param lastLeafPath
     * 		The last leaf path to receive in the results. It is possible, through merging of multiple rounds,
     * 		for the data to have leaf data that is outside the expected range for the {@link VirtualMap} of
     * 		this cache. We need to provide the leaf boundaries to compensate for this.
     * 	@param dedupe
     *      Indicates if the duplicated entries should be removed from the stream
     * @return A non-null stream of dirty leaves. May be empty. Will not contain duplicate records
     * @throws MutabilityException if called on a cache that still allows dirty leaves to be added
     */
    private Stream<VirtualLeafBytes> dirtyLeaves(final long firstLeafPath, final long lastLeafPath, final boolean dedupe) {
        if (!dirtyLeaves.isImmutable()) {
            throw new MutabilityException("Cannot call on a cache that is still mutable for dirty leaves");
        }
        if (dedupe) {
            // Mark obsolete mutations to filter later
            filterMutations(dirtyLeaves);
        }
        return dirtyLeaves.stream().filter(mutation -> {
            final long path = mutation.value.path();
            return path >= firstLeafPath && path <= lastLeafPath;
        }).filter(mutation -> {
            assert dedupe || mutation.notFiltered();
            return mutation.notFiltered();
        }).filter(mutation -> !mutation.isDeleted()).map(mutation -> mutation.value);
    }

    public Stream<VirtualLeafBytes> deletedLeaves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------------------------------------------------------------
    // API for caching node hashes.
    //
    // The mutation APIs should **ONLY** be called on the hashing threads, and can only be called
    // until the cache is sealed. The query APIs can be called from any thread.
    // --------------------------------------------------------------------------------------------
    public void putHashChunk(@NonNull final VirtualHashChunk chunk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualHashChunk lookupHashChunkById(final long chunkId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<VirtualHashChunk> dirtyHashesForFlush(final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getFastCopyVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualNodeCache snapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------------------------------------------------------------------------
    // Private helper methods.
    //
    // There is a lot of commonality between leaf and internal node caching logic. We try to
    // capture that (and more) here, to keep the rest of the code simple and sane.
    // --------------------------------------------------------------------------------------------
    /**
     * Wires together the {@code prev} and {@code next} caches.
     * <p>
     * Given a chain of caches:
     * <pre>
     *     +----------------+         +----------------+         +----------------+
     *     |    Cache v3    | #-----# |    Cache v2    | #-----# |    Cache v1    |
     *     +----------------+         +----------------+         +----------------+
     * </pre>
     * We should be able to remove any of the above caches. If "Cache v3" is removed, we
     * should see:
     * <pre>
     *     +----------------+         +----------------+
     *     |    Cache v2    | #-----# |    Cache v1    |
     *     +----------------+         +----------------+
     * </pre>
     * If "Cache v2" is removed instead, we should see:
     * <pre>
     *     +----------------+         +----------------+
     *     |    Cache v3    | #-----# |    Cache v1    |
     *     +----------------+         +----------------+
     * </pre>
     * And if "Cache v1" is removed, we should see:
     * <pre>
     *     +----------------+         +----------------+
     *     |    Cache v3    | #-----# |    Cache v2    |
     *     +----------------+         +----------------+
     * </pre>
     * <p>
     * This method IS NOT threadsafe! Control access via locks. It would be bad if a merge
     * and a release were to happen concurrently, or two merges happened concurrently,
     * among neighbors in the chain.
     */
    private void wirePrevAndNext() {
        final VirtualNodeCache n = this.next.get();
        final VirtualNodeCache p = this.prev.get();
        // If "p" is null, this is OK, we just set the "p" of next to null too.
        if (n != null) {
            n.prev.set(p);
        }
        // If "n" is null, that is OK, we just set the "n" of prev to null too.
        if (p != null) {
            p.next.set(n);
        }
        // Clear both of my references. I'm no longer part of the chain.
        this.next.set(null);
        this.prev.set(null);
    }

    private VirtualHashChunk loadHashChunk(final long chunkId) {
        try {
            return hashChunkLoader.apply(chunkId);
        } catch (final IOException e) {
            logger.error(VIRTUAL_MERKLE_STATS.getMarker(), "Failed to load hash chunk id=" + chunkId, e);
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Updates the mutation for {@code value} at the given {@code path}.
     * <p>
     * This method may be called concurrently from multiple threads, but <strong>MUST NOT</strong>
     * be called concurrently for the same record! It is NOT fully threadsafe!
     *
     * @param value
     * 		The value to store in the mutation. If null, then we interpret this to mean the path was deleted.
     * 		The value is a leaf key, or an internal record.
     * @param path
     * 		The path to update
     * @throws NullPointerException
     * 		if {@code dirtyPaths} is null.
     */
    private void updateKeyAtPath(final Bytes value, final long path) {
        pathToDirtyKeyIndex.compute(path, (key, mutation) -> {
            if (mutation == null || mutation.version != fastCopyVersion.get()) {
                // It must be that there is *NO* mutation in the dirtyPaths for this cache version.
                // I don't have an easy way to assert it programmatically, but by inspection, it must be true.
                // Create a mutation for this version pointing to the next oldest mutation (if any).
                mutation = new Mutation<>(mutation, path, value, fastCopyVersion.get());
                mutation.setDeleted(value == null);
                // Hold a reference to this newest mutation in this cache
                dirtyLeafPaths.add(mutation);
            } else if (mutation.value != value) {
                assert mutation.notFiltered();
                // This mutation already exists in this version. Simply update its value and deleted status
                mutation.value = value;
                mutation.setDeleted(value == null);
            }
            return mutation;
        });
    }

    public VirtualHashChunk preloadHashChunk(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a mutation list, look up the most recent mutation to this version, but no newer than this
     * cache's version. This method is very fast. Newer mutations are closer to the head of the mutation list,
     * making lookup very fast for the most recent version (O(n)).
     *
     * @param mutation
     * 		The mutation list, can be null.
     * @param <K> The key type held by the mutation. Either a Key or a path.
     * @param <V>>
     * 		The value type held by the mutation. It will be either a Key, leaf record, or a hash.
     * @return null if the mutation could be found, or the mutation.
     */
    private <K, V> Mutation<K, V> lookup(Mutation<K, V> mutation) {
        // Walk the list of values until we find the best match for our version
        for (; ; ) {
            // If mutation is null, then there is nothing else to look for. We're done.
            if (mutation == null) {
                return null;
            }
            // We have found the best match
            if (mutation.version <= fastCopyVersion.get()) {
                return mutation;
            }
            // Look up the next mutation
            mutation = mutation.next;
        }
    }

    /**
     * Record a mutation for the given leaf. If the specified mutation is null, or is of a different version
     * than this cache, then a new mutation will be created and added to the mutation list.
     *
     * @param leaf
     * 		The leaf record. This cannot be null.
     * @param mutation
     * 		The list of mutations for this leaf. This can be null.
     * @return The mutation for this leaf.
     */
    private Mutation<Bytes, VirtualLeafBytes> mutate(@NonNull final VirtualLeafBytes leaf, @Nullable Mutation<Bytes, VirtualLeafBytes> mutation) {
        long sizeDelta = 0;
        // We only create a new mutation if one of the following is true:
        //  - There is no mutation in the cache (mutation == null)
        //  - There is a mutation but not for this version of the cache
        if (mutation == null || mutation.version != fastCopyVersion.get()) {
            // Only the latest copy can change leaf data, and it cannot ever be merged into while changing,
            // So it should be true that this cache does not have this leaf in dirtyLeaves.
            // Create a new mutation
            final Mutation<Bytes, VirtualLeafBytes> newerMutation = new Mutation<>(mutation, leaf.keyBytes(), leaf, fastCopyVersion.get());
            dirtyLeaves.add(newerMutation);
            mutation = newerMutation;
            sizeDelta += leaf.getSizeInBytes();
        } else if (mutation.value != leaf) {
            // A different value (leaf) has arrived, but the mutation already exists for this version.
            // So we can just update the value
            assert mutation.value.keyBytes().equals(leaf.keyBytes());
            sizeDelta -= mutation.value.getSizeInBytes();
            mutation.value = leaf;
            mutation.setDeleted(false);
            sizeDelta += mutation.value.getSizeInBytes();
        } else {
            mutation.setDeleted(false);
        }
        estimatedLeavesSizeInBytes.addAndGet(sizeDelta);
        return mutation;
    }

    /**
     * Called by one of the purge threads to purge entries from the index that no longer have a referent
     * for the mutation list. This can be called concurrently.
     *
     * <p>BE AWARE: this method is called from the other NON-static method with providing the configuration.
     *
     * @param index
     * 		The index to look through for entries to purge
     * @param <K>
     * 		The key type used in the index
     * @param <V>
     * 		The value type referenced by the mutation list
     */
    private <K, V> void purge(final ConcurrentArray<Mutation<K, V>> array, final Map<K, Mutation<K, V>> index) {
        array.parallelTraverse(cleaningPool, (i, element) -> {
            // If a cache copy is released after flush, some mutations may be already marked as
            // filtered in dirtyLeavesForFlush() and dirtyHashesForFlush(). When a mutation is
            // filtered, it means there is a newer mutation for the same key in the same cache
            // copy. When this newer mutation is purged, it also takes care of the filtered
            // mutation, so there is no need to handle filtered mutations explicitly
            if (element.notFiltered()) {
                index.compute(element.key, (key, mutation) -> {
                    if ((mutation == null) || element.equals(mutation)) {
                        // Already removed for a more recent mutation
                        return null;
                    }
                    for (Mutation<K, V> m = mutation; m.next != null; m = m.next) {
                        if (element == m.next) {
                            m.next = null;
                            break;
                        }
                    }
                    return mutation;
                });
            }
        });
    }

    /**
     * Node cache contains lists of hash and leaf mutations for every cache version. When caches
     * are merged, the lists are merged, too. To make merges very fast, duplicates aren't removed
     * from the lists on merge. On flush / hash, no duplicates are allowed, so duplicated entries
     * need to be removed.
     *
     * <p>This method iterates over the given list of mutations and marks all obsolete mutations
     * as filtered. Later all marked mutations can be easily removed. A mutation is considered
     * obsolete, if there is a newer mutation for the same key.
     *
     * <p>BE AWARE: this method is called from the other NON-static method with providing the configuration.
     *
     * @param array the list of mutations to process
     * @param <K>
     * 		The key type used in the index
     * @param <V>
     * 		The value type referenced by the mutation list
     */
    private <K, V> void filterMutations(final ConcurrentArray<Mutation<K, V>> array) {
        final BiConsumer<Integer, Mutation<K, V>> action = (i, mutation) -> {
            // local variable is required because mutation.next can be changed by another thread to null
            // see https://github.com/hashgraph/hedera-services/issues/7046 for the context
            final Mutation<K, V> nextMutation = mutation.next;
            if (nextMutation != null) {
                nextMutation.setFiltered();
            }
        };
        try {
            array.parallelTraverse(cleaningPool, action).getAndRethrow();
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    /**
     * Copies the mutations from {@code src} into {@code dst}
     * with the following constraints:
     * <ul>
     *     <li>Only one mutation per key is copied</li>
     *     <li>Only the latest mutation with version less than or equal to the
     *     {@code fastCopyVersion} is added</li>
     *     <li>Null mutations are not copied</li>
     * </ul>
     *
     * @param src Map that contains the original mutations
     * @param dst Map that acts as the destination of mutations
     * @param <K> Key type
     * @param <L> Value type
     */
    private <K, L> void setMapSnapshotAndArray(final Map<K, Mutation<K, L>> src, final Map<K, Mutation<K, L>> dst, final ConcurrentArray<Mutation<K, L>> array) {
        final long accepted = fastCopyVersion.get();
        final long rejected = lastReleased.get();
        for (final Map.Entry<K, Mutation<K, L>> entry : src.entrySet()) {
            Mutation<K, L> mutation = entry.getValue();
            while (mutation != null && mutation.version > accepted) {
                mutation = mutation.next;
            }
            if (mutation == null || mutation.version <= rejected) {
                continue;
            }
            dst.put(entry.getKey(), mutation);
            array.add(mutation);
            // Estimated size is not updated, which is hopefully fine
        }
    }

    public long getEstimatedSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper method that throws a MutabilityException if the leaf is immutable.
     */
    private void throwIfLeafImmutable() {
        if (leafIndexesAreImmutable.get()) {
            throw new MutabilityException("This operation is not permitted on immutable leaves");
        }
    }

    /**
     * Helper method that throws MutabilityException if the internal is immutable
     */
    private void throwIfInternalsImmutable() {
        if (hashesAreImmutable.get()) {
            throw new MutabilityException("This operation is not permitted on immutable internals");
        }
    }

    /**
     * A mutation. Mutations are linked together within the mutation list. Each mutation
     * has a pointer to the next oldest mutation in the list.
     * @param <K> The key type of data held by the mutation.
     * @param <V> The type of data held by the mutation.
     */
    private static final class Mutation<K, V> {

        private volatile Mutation<K, V> next;

        // The version of the cache that owns this mutation
        private final long version;

        private final K key;

        private volatile V value;

        private volatile byte flags = 0;

        // A bit in the flags field, which indicates whether this mutation is for a deleted op
        private static final int FLAG_BIT_DELETED = 0;

        // A bit in the flags field, which indicates whether this mutation should not be included
        // into resulting stream of dirty hashes / leaves
        private static final int FLAG_BIT_FILTERED = 1;

        Mutation(Mutation<K, V> next, K key, V value, long version) {
            this.next = next;
            this.key = key;
            this.value = value;
            this.version = version;
        }

        static boolean getFlag(final byte flags, final int bit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("NonAtomicOperationOnVolatileField")
        void setFlag(int bit, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isDeleted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setDeleted(final boolean deleted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean notFiltered() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setFiltered() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("rawtypes")
    public String toDebugString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String toDebugStringChain() {
        final StringBuilder builder = new StringBuilder();
        builder.append("Copies:\n");
        builder.append("\t");
        VirtualNodeCache firstCache = this;
        VirtualNodeCache prevCache;
        while ((prevCache = firstCache.prev.get()) != null) {
            firstCache = prevCache;
        }
        while (firstCache != null) {
            builder.append("[").append(firstCache.fastCopyVersion.get()).append(firstCache == this ? "*" : "").append("]->");
            firstCache = firstCache.next.get();
        }
        return builder.toString();
    }

    private String toDebugStringIndex(final String indexName, @SuppressWarnings("rawtypes") final Map<Object, Mutation> index) {
        final StringBuilder builder = new StringBuilder();
        builder.append(indexName).append(":\n");
        index.forEach((key, mutation) -> {
            builder.append("\t").append(key).append(":==> ");
            while (mutation != null) {
                builder.append("[").append(mutation.key).append(",").append(mutation.value).append(",").append(mutation.isDeleted() ? "D," : "").append("V").append(mutation.version).append(mutation.version == this.fastCopyVersion.get() ? "*" : "").append("]->");
                mutation = mutation.next;
            }
            builder.append("\n");
        });
        return builder.toString();
    }

    private String toDebugStringArray(final String name, @SuppressWarnings("rawtypes") final ConcurrentArray<Mutation> arr) {
        final StringBuilder builder = new StringBuilder();
        builder.append(name).append(":\n");
        final int size = arr.size();
        for (int i = 0; i < size; i++) {
            final var mutation = arr.get(i);
            builder.append("\t").append(mutation.key).append(",").append(mutation.value).append(",").append(mutation.isDeleted() ? "D," : "").append("V").append(mutation.version).append(mutation.version == this.fastCopyVersion.get() ? "*" : "").append("]\n");
        }
        return builder.toString();
    }

    Executor getCleaningPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
