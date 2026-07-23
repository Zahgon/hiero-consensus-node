// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb;

import static com.hedera.pbj.runtime.ProtoParserTools.TAG_FIELD_OFFSET;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.MERKLE_DB;
import static com.swirlds.merkledb.KeyRange.INVALID_KEY_RANGE;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import com.swirlds.base.units.UnitConstants;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.config.api.Configuration;
import com.swirlds.merkledb.collections.HashListByteBuffer;
import com.swirlds.merkledb.collections.LongList;
import com.swirlds.merkledb.collections.LongListDisk;
import com.swirlds.merkledb.collections.LongListSegment;
import com.swirlds.merkledb.config.MerkleDbConfig;
import com.swirlds.merkledb.files.DataFileCollection.LoadedDataCallback;
import com.swirlds.merkledb.files.DataFileCommon;
import com.swirlds.merkledb.files.DataFileCompactor;
import com.swirlds.merkledb.files.DataFileReader;
import com.swirlds.merkledb.files.MemoryIndexDiskKeyValueStore;
import com.swirlds.merkledb.files.hashmap.HalfDiskHashMap;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.virtualmap.config.VirtualMapConfig;
import com.swirlds.virtualmap.datasource.VirtualDataSource;
import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import com.swirlds.virtualmap.datasource.VirtualHashRecord;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.base.file.FileSystemManager;
import org.hiero.base.file.FileUtils;
import org.hiero.base.io.IORunnable;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;

public final class MerkleDbDataSource implements VirtualDataSource {

    public static final String ID_TO_HASH_CHUNK = "IdToHashChunk";

    public static final String OBJECT_KEY_TO_PATH = "ObjectKeyToPath";

    public static final String PATH_TO_KEY_VALUE = "PathToKeyValue";

    private static final Logger logger = LogManager.getLogger(MerkleDbDataSource.class);

    /**
     * Label for database component used in logging, stats, etc.
     */
    static final String MERKLEDB_COMPONENT = "merkledb";

    /**
     * Count of open database instances
     */
    private static final LongAdder COUNT_OF_OPEN_DATABASES = new LongAdder();

    /**
     * Data source metadata fields
     */
    private static final FieldDefinition FIELD_DSMETADATA_MINVALIDKEY = new FieldDefinition("minValidKey", FieldType.UINT64, false, true, false, 1);

    private static final FieldDefinition FIELD_DSMETADATA_MAXVALIDKEY = new FieldDefinition("maxValidKey", FieldType.UINT64, false, true, false, 2);

    private static final FieldDefinition FIELD_DSMETADATA_INITIALCAPACITY = new FieldDefinition("initialCapacity", FieldType.UINT64, false, true, false, 3);

    @Deprecated
    private static final FieldDefinition FIELD_DSMETADATA_HASHESRAMTODISKTHRESHOLD = new FieldDefinition("hashesRamToDiskThreshold", FieldType.UINT64, false, true, false, 4);

    private static final FieldDefinition FIELD_DSMETADATA_HASHCHUNKHEIGHT = new FieldDefinition("hashChunkHeight", FieldType.UINT32, false, true, false, 7);

    /*
     * MerkleDb configuration.
     */
    private final MerkleDbConfig merkleDbConfig;

    /**
     * Table name. Used as a subdir name in the database directory
     */
    private final String tableName;

    private volatile long initialCapacity;

    /**
     * This field is only used, when a data source is created from an old snapshot, where
     * hashes are stored individually rather than in chunks.
     */
    @Deprecated
    volatile long hashesRamToDiskThreshold = 0;

    /**
     * Indicates whether disk based indices are used for this data source.
     */
    private final boolean preferDiskBasedIndices;

    /**
     * In memory off-heap index for hash chunks. Maps chunk IDs to disk locations.
     * A part of the hash chunk store.
     */
    private final LongList idToDiskLocationHashChunks;

    /**
     * In memory off-heap index for leaves. Maps paths to disk locations. A part of
     * the leaves store.
     */
    private final LongList pathToDiskLocationLeafNodes;

    /**
     * Hash chunk height. When an empty MerkleDb data source is created, the height is
     * read from {@link VirtualMapConfig#hashChunkHeight()}. When an existing
     * data source is loaded from disk, the value from the config is ignored, and the
     * height is loaded from the data source metadata file.
     */
    private final int hashChunkHeight;

    /**
     * Mixed disk (data) and off-heap memory (index) store for hash chunks. Stores
     * {@link VirtualHashChunk} objects.
     */
    private final MemoryIndexDiskKeyValueStore hashChunkStore;

    /**
     * Hash chunk cache threshold. All hash chunks with IDs less than the threshold will
     * be put to the cache on writes, other chunks will be written directly to disk.
     */
    private final int hashChunkCacheThreshold;

    /**
     * In memory cache for hash chunks with IDs less than {@link #hashChunkCacheThreshold}.
     * When a data source snapshot is written to disk, all hash chunks from this cache are
     * written to disk first.
     */
    private final Map<Long, VirtualHashChunk> hashChunkCache;

    /**
     * Mixed disk (data) and off-heap (index) memory store for key to path mappings.
     */
    private final HalfDiskHashMap keyToPath;

    /**
     * Mixed disk (data) and off-heap memory (index) store for leaves. Stores {@link
     * VirtualLeafBytes} objects.
     */
    private final MemoryIndexDiskKeyValueStore keyValueStore;

    /**
     * Cache size for reading virtual leaf records. Initialized in data source creation time from
     * MerkleDb settings. If the value is zero, the leaf records cache isn't used.
     */
    private final int leafRecordCacheSize;

    /**
     * Virtual leaf records cache. It's a simple array indexed by leaf keys % cache size. Cache
     * eviction is not needed, as array size is fixed and can be configured in MerkleDb settings.
     * Index conflicts are resolved in a very straightforward way: whatever entry is read last, it's
     * put to the cache.
     */
    private final VirtualLeafBytes[] leafRecordCache;

    /**
     * Thread pool storing path-to-hash mappings
     */
    private final ExecutorService storeHashesExecutor;

    /**
     * Thread pool storing path-to-leaf mappings
     */
    private final ExecutorService storeLeavesExecutor;

    /**
     * Thread pool storing key-to-path mappings
     */
    private final ExecutorService storeLeafKeysExecutor;

    /**
     * Thread pool creating snapshots, it is unbounded in threads, but we use at most 7
     */
    private final ExecutorService snapshotExecutor;

    /**
     * Flag for if a snapshot is in progress
     */
    private final AtomicBoolean snapshotInProgress = new AtomicBoolean(false);

    /**
     * The range of valid leaf paths for data currently stored by this data source.
     */
    private volatile KeyRange validLeafPathRange = INVALID_KEY_RANGE;

    /**
     * Paths to all database files and directories
     */
    private final MerkleDbPaths dbPaths;

    private final AtomicBoolean closed = new AtomicBoolean(false);

    /**
     * Runs compactions for the storages of this data source
     */
    final MerkleDbCompactionCoordinator compactionCoordinator;

    private MerkleDbStatisticsUpdater statisticsUpdater;

    /**
     * Scanner for the {@link #hashChunkStore} (IdToHashChunk). Traverses
     * {@link #idToDiskLocationHashChunks} to compute per-file garbage statistics.
     * Created once during construction and reused across flushes.
     */
    private final GarbageScanner chunkStoreScanner;

    /**
     * Scanner for the {@link #keyValueStore} (PathToKeyValue). Traverses
     * {@link #pathToDiskLocationLeafNodes} to compute per-file garbage statistics.
     * Created once during construction and reused across flushes.
     */
    private final GarbageScanner pathToKeyValueStoreScanner;

    /**
     * Scanner for the {@link #keyToPath} store (ObjectKeyToPath). Traverses the
     * bucket index ({@link HalfDiskHashMap#getBucketIndexToBucketLocation()}) to compute
     * per-file garbage statistics. Constructed with {@code deduplicateMirroredEntries = true}
     * to handle {@link HalfDiskHashMap} bucket index doubling, where unsanitized entries at
     * {@code index[x]} and {@code index[x + N/2]} may point to the same data location.
     * Created once during construction and reused across flushes.
     */
    private final GarbageScanner objectKeyToPathScanner;

    /**
     * Creates a new MerkleDb data source. The specified storage dir must exist and contain valid
     * data source files. Initial capacity and hashes RAM/disk threshold are read from data source
     * metadata file.
     */
    public MerkleDbDataSource(final Path storageDir, final Configuration config, final FileSystemManager fileSystemManager, final String tableName, final boolean compactionEnabled, final boolean offlineUse) throws IOException {
        this(storageDir, config, fileSystemManager, tableName, 0, compactionEnabled, offlineUse);
    }

    /**
     * Creates a new MerkleDb data source. If the specified storage dir exists, it's considered a
     * data source snapshot, and the data source is loaded from the existing files. If no data or
     * metadata files are found, an exception is thrown. If the specified storage dir doesn't exist,
     * a new empty data source is created with initial capacity as specified.
     *
     * @param storageDir Directory to store data files
     * @param config Platform configuration
     * @param tableName Data source label, used in logs, metrics, etc.
     * @param initialCapacity Initial database capacity. Only used if a new database is created. If
     *                        an existing database is loaded from the storage dir, initial capacity
     *                        is read from MerkleDb metadata file
     * @param compactionEnabled Indicates whether background compaction should be running for this data
     *                          source
     * @param diskBasedIndices Indicates that the data source should use disk based indices
     * @throws IOException If an I/O error occurs
     */
    public MerkleDbDataSource(final Path storageDir, final Configuration config, final FileSystemManager fileSystemManager, final String tableName, final long initialCapacity, final boolean compactionEnabled, final boolean diskBasedIndices) throws IOException {
        this.tableName = tableName;
        this.preferDiskBasedIndices = diskBasedIndices || config.getConfigData(MerkleDbConfig.class).useDiskIndices();
        final VirtualMapConfig virtualMapConfig = config.getConfigData(VirtualMapConfig.class);
        this.hashChunkHeight = virtualMapConfig.hashChunkHeight();
        this.merkleDbConfig = config.getConfigData(MerkleDbConfig.class);
        // create thread group with label
        final ThreadGroup threadGroup = new ThreadGroup("MerkleDb-" + tableName);
        // create thread pool storing virtual node hashes
        storeHashesExecutor = Executors.newSingleThreadExecutor(new ThreadConfiguration(getStaticThreadManager()).setComponent(MERKLEDB_COMPONENT).setThreadGroup(threadGroup).setThreadName("Store hashes").setExceptionHandler((t, ex) -> logger.error(EXCEPTION.getMarker(), "[{}] Uncaught exception during storing hashes", tableName, ex)).buildFactory());
        // create thread pool storing virtual leaf nodes
        storeLeavesExecutor = Executors.newSingleThreadExecutor(new ThreadConfiguration(getStaticThreadManager()).setComponent(MERKLEDB_COMPONENT).setThreadGroup(threadGroup).setThreadName("Store leaves").setExceptionHandler((t, ex) -> logger.error(EXCEPTION.getMarker(), "[{}] Uncaught exception during storing leaves", tableName, ex)).buildFactory());
        // create thread pool storing virtual leaf keys
        storeLeafKeysExecutor = Executors.newSingleThreadExecutor(new ThreadConfiguration(getStaticThreadManager()).setComponent(MERKLEDB_COMPONENT).setThreadGroup(threadGroup).setThreadName("Store leaf keys").setExceptionHandler((t, ex) -> logger.error(EXCEPTION.getMarker(), "[{}] Uncaught exception during storing leaf keys", tableName, ex)).buildFactory());
        // thread pool creating snapshots, it is unbounded in threads, but we use at most 7
        snapshotExecutor = Executors.newCachedThreadPool(new ThreadConfiguration(getStaticThreadManager()).setComponent(MERKLEDB_COMPONENT).setThreadGroup(threadGroup).setThreadName("Snapshot").setExceptionHandler((t, ex) -> logger.error(EXCEPTION.getMarker(), "Uncaught exception during snapshots", ex)).buildFactory());
        dbPaths = new MerkleDbPaths(storageDir);
        // check if we are loading an existing database or creating a new one
        if (Files.exists(storageDir)) {
            // Read metadata, inits initialCapacity, hashesRamToDiskThreshold, and validLeafPathRange
            if (!loadMetadata(dbPaths)) {
                logger.error(MERKLE_DB.getMarker(), "[{}] Loading existing set of data files but no metadata file was found in" + " [{}]", tableName, storageDir.toAbsolutePath());
                throw new IOException("Can not load an existing MerkleDbDataSource from [" + storageDir.toAbsolutePath() + "] because metadata file is missing");
            }
        } else {
            this.initialCapacity = initialCapacity;
            Files.createDirectories(storageDir);
        }
        if (this.initialCapacity <= 0) {
            throw new IllegalStateException("Initial capacity must be greater than 0, but was " + this.initialCapacity);
        }
        saveMetadata(dbPaths);
        final boolean forceIndexRebuilding = merkleDbConfig.indexRebuildingEnforced();
        // Get the max number of keys is set in the MerkleDb config, then multiply it by
        // two, since virtual path range is 2 times the number of keys stored in a virtual map.
        // Path to KV index capacity will be based on this max virtual path. Hash chunk index
        // capacity will be derived from this max virtual path, too. Index capacity limits
        // the max size of the index, but it doesn't have anything to do with the index initial
        // size. If a new MerkleDb instance is created, both indices will have size 0
        final long maxPath = merkleDbConfig.maxNumOfKeys() * 2;
        // Path to KV index capacity is the same as max virtual path
        final long kvIndexCapacity = maxPath;
        // ID to hash index capacity is the min chunk ID to cover all paths from 0 to maxPath
        final long hashIndexCapacity = VirtualHashChunk.lastChunkIdForPaths(maxPath, hashChunkHeight) + 1;
        // Hash chunk disk location index (chunk ID to disk location)
        final Path idToHashChunksFile = dbPaths.idToDiskLocationHashChunksFile;
        if (Files.exists(idToHashChunksFile) && !forceIndexRebuilding) {
            idToDiskLocationHashChunks = preferDiskBasedIndices ? new LongListDisk(idToHashChunksFile, hashIndexCapacity, config, fileSystemManager) : new LongListSegment(idToHashChunksFile, hashIndexCapacity, config);
        } else {
            idToDiskLocationHashChunks = preferDiskBasedIndices ? new LongListDisk(hashIndexCapacity, config, fileSystemManager) : new LongListSegment(hashIndexCapacity, config);
        }
        // Hash chunk store (hash chunks)
        if (Files.exists(dbPaths.hashStoreRamFile) || Files.isDirectory(dbPaths.hashStoreDiskDirectory)) {
            if (idToDiskLocationHashChunks.size() != 0) {
                throw new IllegalStateException("Hash chunk index is not empty, but legacy hash stores exist");
            }
            hashChunkStore = new MemoryIndexDiskKeyValueStore(merkleDbConfig, dbPaths.hashChunkDirectory, tableName + "_idtohashchunk", null, null, idToDiskLocationHashChunks);
            // Try to rebuild hash chunks from legacy hash store RAM / disk. If hash store / disk
            // is used, but the legacy path to hash disk location index file is missing, the method
            // below will throw an exception (even if index rebuilding is forced)
            rebuildHashChunks(config, fileSystemManager, maxPath + 1, hashesRamToDiskThreshold);
        } else {
            final LoadedDataCallback hashChunkLoadedCallback;
            // Check if hash chunk index is to be restored: either the index file is missing, or
            // index rebuilding is explicitly forced in MerkleDbConfig
            final boolean needRestorePathToDiskLocationHashChunks = idToDiskLocationHashChunks.size() == 0;
            if (needRestorePathToDiskLocationHashChunks) {
                if (validLeafPathRange.getMaxValidKey() >= 0) {
                    idToDiskLocationHashChunks.updateValidRange(0, validLeafPathRange.getMaxValidKey());
                }
                hashChunkLoadedCallback = (dataLocation, hashData) -> {
                    final VirtualHashChunk hashChunk = VirtualHashChunk.parseFrom(hashData, hashChunkHeight);
                    final long path = hashChunk.path();
                    // Old data files may contain entries with paths outside the current virtual node range
                    final long firstHashPath = com.swirlds.virtualmap.internal.Path.getRightChildPath(path);
                    if (firstHashPath <= validLeafPathRange.getMaxValidKey()) {
                        final long chunkId = VirtualHashChunk.pathToChunkId(firstHashPath, hashChunkHeight);
                        idToDiskLocationHashChunks.put(chunkId, dataLocation);
                    }
                };
            } else {
                hashChunkLoadedCallback = null;
            }
            hashChunkStore = new MemoryIndexDiskKeyValueStore(merkleDbConfig, dbPaths.hashChunkDirectory, tableName + "_idtohashchunk", null, hashChunkLoadedCallback, idToDiskLocationHashChunks);
        }
        hashChunkCacheThreshold = merkleDbConfig.hashChunkCacheThreshold();
        hashChunkCache = new ConcurrentHashMap<>(hashChunkCacheThreshold);
        // KV disk location index (path to disk location)
        final Path pathToLeafLocationFile = dbPaths.pathToDiskLocationLeafNodesFile;
        if (Files.exists(pathToLeafLocationFile) && !forceIndexRebuilding) {
            pathToDiskLocationLeafNodes = preferDiskBasedIndices ? new LongListDisk(pathToLeafLocationFile, kvIndexCapacity, config, fileSystemManager) : new LongListSegment(pathToLeafLocationFile, kvIndexCapacity, config);
        } else {
            pathToDiskLocationLeafNodes = preferDiskBasedIndices ? new LongListDisk(kvIndexCapacity, config, fileSystemManager) : new LongListSegment(kvIndexCapacity, config);
        }
        // Leaves store (leaf nodes)
        final LoadedDataCallback leafRecordLoadedCallback;
        // Check if leaf node index is to be restored: either the index file is missing, or
        // index rebuilding is explicitly forced in MerkleDbConfig
        final boolean needRestorePathToDiskLocationLeafNodes = (pathToDiskLocationLeafNodes.size() == 0) && (validLeafPathRange.getMinValidKey() > 0);
        if (needRestorePathToDiskLocationLeafNodes) {
            if (validLeafPathRange.getMaxValidKey() >= 0) {
                pathToDiskLocationLeafNodes.updateValidRange(validLeafPathRange.getMinValidKey(), validLeafPathRange.getMaxValidKey());
            }
            leafRecordLoadedCallback = (dataLocation, leafData) -> {
                final VirtualLeafBytes<?> leafBytes = VirtualLeafBytes.parseFrom(leafData);
                final long path = leafBytes.path();
                // Old data files may contain entries with paths outside the current leaf range
                if (validLeafPathRange.withinRange(path)) {
                    pathToDiskLocationLeafNodes.put(path, dataLocation);
                }
            };
        } else {
            leafRecordLoadedCallback = null;
        }
        keyValueStore = new MemoryIndexDiskKeyValueStore(merkleDbConfig, dbPaths.pathToKeyValueDirectory, tableName + "_pathtohashkeyvalue", null, leafRecordLoadedCallback, pathToDiskLocationLeafNodes);
        // Keys (keys to paths)
        keyToPath = new HalfDiskHashMap(config, fileSystemManager, this.initialCapacity, dbPaths.keyToPathDirectory, tableName + "_objectkeytopath", null, preferDiskBasedIndices);
        keyToPath.printStats();
        // Repair keyToPath based on pathToKeyValue data, if requested and not disk based indices
        if (!preferDiskBasedIndices) {
            final String tablesToRepairHdhmConfig = merkleDbConfig.tablesToRepairHdhm();
            if (tablesToRepairHdhmConfig != null) {
                final String[] tableNames = tablesToRepairHdhmConfig.split(",");
                if (Arrays.stream(tableNames).filter(s -> !s.isBlank()).anyMatch(tableName::equals)) {
                    keyToPath.repair(getFirstLeafPath(), getLastLeafPath(), keyValueStore);
                }
            }
        }
        // Leaf records cache
        leafRecordCacheSize = merkleDbConfig.leafRecordCacheSize();
        leafRecordCache = (leafRecordCacheSize > 0) ? new VirtualLeafBytes[leafRecordCacheSize] : null;
        // Stats
        statisticsUpdater = new MerkleDbStatisticsUpdater(merkleDbConfig, tableName);
        // File compactions
        compactionCoordinator = new MerkleDbCompactionCoordinator(merkleDbConfig);
        if (compactionEnabled) {
            enableBackgroundCompaction();
        }
        chunkStoreScanner = new GarbageScanner(idToDiskLocationHashChunks, hashChunkStore.getFileCollection());
        pathToKeyValueStoreScanner = new GarbageScanner(pathToDiskLocationLeafNodes, keyValueStore.getFileCollection());
        objectKeyToPathScanner = new GarbageScanner(keyToPath.getBucketIndexToBucketLocation(), keyToPath.getFileCollection(), true);
        COUNT_OF_OPEN_DATABASES.increment();
        logger.info(MERKLE_DB.getMarker(), "Created MerkleDB [{}] with store path '{}', initial capacity = {}, hash chunk height = {}", tableName, storageDir, this.initialCapacity, this.hashChunkHeight);
    }

    @NonNull
    public MerkleDbPaths getDbPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void rebuildHashChunks(final Configuration config, final FileSystemManager fileSystemManager, final long hashIndexCapacity, final long hashesRamToDiskThreshold) throws IOException {
        assert hashChunkStore != null;
        assert idToDiskLocationHashChunks.size() == 0;
        assert hashesRamToDiskThreshold >= 0;
        final long startTime = System.currentTimeMillis();
        logger.info(MERKLE_DB.getMarker(), "Migrating hashes to hash chunks");
        // Legacy hash store / RAM
        HashListByteBuffer hashStoreRam = null;
        // Legacy hash store / disk
        MemoryIndexDiskKeyValueStore hashStoreDisk = null;
        try {
            if (hashesRamToDiskThreshold > 0) {
                if (Files.exists(dbPaths.hashStoreRamFile)) {
                    hashStoreRam = new HashListByteBuffer(dbPaths.hashStoreRamFile, hashesRamToDiskThreshold, config);
                } else {
                    throw new IOException("Rebuild hash chunks failed: hashStoreRam is missing");
                }
            }
            if ((hashesRamToDiskThreshold < Long.MAX_VALUE) && (hashesRamToDiskThreshold <= getLastLeafPath())) {
                // Index
                assert hashIndexCapacity > hashesRamToDiskThreshold;
                final LongList pathToDiskLocationInternalNodes;
                if (Files.exists(dbPaths.pathToDiskLocationInternalNodesFile)) {
                    pathToDiskLocationInternalNodes = preferDiskBasedIndices ? new LongListDisk(dbPaths.pathToDiskLocationInternalNodesFile, hashIndexCapacity, config, fileSystemManager) : new LongListSegment(dbPaths.pathToDiskLocationInternalNodesFile, hashIndexCapacity, config);
                } else {
                    throw new IOException("Rebuild hash chunks failed: pathToDiskLocationInternalNodes is missing");
                }
                // Store
                hashStoreDisk = new MemoryIndexDiskKeyValueStore(merkleDbConfig, dbPaths.hashStoreDiskDirectory, tableName + "_internalhashes", null, null, pathToDiskLocationInternalNodes);
            }
            hashChunkStore.startWriting();
            final long lastChunkId = VirtualHashChunk.lastChunkIdForPaths(getLastLeafPath(), hashChunkHeight);
            hashChunkStore.updateValidKeyRange(0, lastChunkId);
            final int chunkSize = VirtualHashChunk.getChunkSize(hashChunkHeight);
            for (long chunkId = 0; chunkId <= lastChunkId; chunkId++) {
                final long chunkPath = VirtualHashChunk.chunkIdToChunkPath(chunkId, hashChunkHeight);
                final VirtualHashChunk chunk = new VirtualHashChunk(chunkPath, hashChunkHeight);
                long prevPath = -1;
                for (int i = 0; i < chunkSize; i++) {
                    long path = VirtualHashChunk.getPathInChunk(i, chunkPath, hashChunkHeight);
                    while (path > getLastLeafPath()) {
                        path = com.swirlds.virtualmap.internal.Path.getParentPath(path);
                    }
                    if (path == prevPath) {
                        // Multiple paths outside the leaf path range are mapped to the same
                        // location in the chunk
                        continue;
                    }
                    prevPath = path;
                    final Hash hash;
                    if (path < hashesRamToDiskThreshold) {
                        assert hashStoreRam != null;
                        hash = hashStoreRam.get(path);
                    } else {
                        assert hashStoreDisk != null;
                        final VirtualHashRecord rec = VirtualHashRecord.parseFrom(hashStoreDisk.get(path));
                        hash = rec == null ? null : rec.hash();
                    }
                    if (hash == null) {
                        throw new IOException("Rebuild hash chunks failed: hash not found, path=" + path);
                    }
                    chunk.setHashAtPath(path, hash);
                }
                hashChunkStore.put(chunkId, chunk::writeTo, chunk.getSerializedSizeInBytes());
            }
            hashChunkStore.endWriting();
        } finally {
            if (hashStoreRam != null) {
                hashStoreRam.close();
                Files.delete(dbPaths.hashStoreRamFile);
            }
            if (hashStoreDisk != null) {
                hashStoreDisk.close();
                FileUtils.deleteDirectory(dbPaths.hashStoreDiskDirectory);
            }
            logger.info(MERKLE_DB.getMarker(), "Migrated {} hashes in {} ms", getLastLeafPath(), System.currentTimeMillis() - startTime);
        }
    }

    @Override
    public void enableBackgroundCompaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stopAndDisableBackgroundCompaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getCountOfOpenDatabases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getFirstLeafPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLastLeafPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getHashChunkHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void pauseCompactionAndRun(@NonNull final IORunnable action) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("rawtypes")
    public void saveRecords(final long firstLeafPath, final long lastLeafPath, @NonNull final Stream<VirtualHashChunk> hashChunksToUpdate, @NonNull final Stream<VirtualLeafBytes> leafRecordsToAddOrUpdate, @NonNull final Stream<VirtualLeafBytes> leafRecordsToDelete, final boolean isReconnectContext) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public VirtualLeafBytes<?> loadLeafRecord(final Bytes keyBytes) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public VirtualLeafBytes<?> loadLeafRecord(final long path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findKey(final Bytes keyBytes) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public VirtualHashChunk loadHashChunk(final long chunkId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close(final boolean keepData) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ConstantConditions")
    @Override
    public void snapshot(final Path snapshotDirectory) throws IOException, IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getInitialCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // For testing purpose
    boolean isCompactionEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void saveMetadata(final MerkleDbPaths targetDir) throws IOException {
        final KeyRange leafRange = validLeafPathRange;
        final Path targetFile = targetDir.metadataFile;
        try (final OutputStream fileOut = Files.newOutputStream(targetFile, StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {
            final WritableSequentialData out = new WritableStreamingData(fileOut);
            if (leafRange.getMinValidKey() != 0) {
                ProtoWriterTools.writeTag(out, FIELD_DSMETADATA_MINVALIDKEY);
                out.writeVarLong(leafRange.getMinValidKey(), false);
            }
            if (leafRange.getMaxValidKey() != 0) {
                ProtoWriterTools.writeTag(out, FIELD_DSMETADATA_MAXVALIDKEY);
                out.writeVarLong(leafRange.getMaxValidKey(), false);
            }
            // Initial capacity is always greater than 0
            ProtoWriterTools.writeTag(out, FIELD_DSMETADATA_INITIALCAPACITY);
            out.writeVarLong(initialCapacity, false);
            // Hash RAM/disk threshold is used in tests
            if (hashesRamToDiskThreshold != 0) {
                ProtoWriterTools.writeTag(out, FIELD_DSMETADATA_HASHESRAMTODISKTHRESHOLD);
                out.writeVarLong(hashesRamToDiskThreshold, false);
            }
            fileOut.flush();
        }
    }

    private boolean loadMetadata(final MerkleDbPaths sourceDir) throws IOException {
        if (Files.exists(sourceDir.metadataFile)) {
            final Path sourceFile = sourceDir.metadataFile;
            long minValidKey = 0;
            long maxValidKey = 0;
            try (final ReadableStreamingData in = new ReadableStreamingData(sourceFile)) {
                while (in.hasRemaining()) {
                    final int tag = in.readVarInt(false);
                    final int fieldNum = tag >> TAG_FIELD_OFFSET;
                    if (fieldNum == FIELD_DSMETADATA_MINVALIDKEY.number()) {
                        minValidKey = in.readVarLong(false);
                    } else if (fieldNum == FIELD_DSMETADATA_MAXVALIDKEY.number()) {
                        maxValidKey = in.readVarLong(false);
                    } else if (fieldNum == FIELD_DSMETADATA_INITIALCAPACITY.number()) {
                        initialCapacity = in.readVarLong(false);
                    } else if (fieldNum == FIELD_DSMETADATA_HASHESRAMTODISKTHRESHOLD.number()) {
                        hashesRamToDiskThreshold = in.readVarLong(false);
                    } else if (fieldNum == FIELD_DSMETADATA_HASHCHUNKHEIGHT.number()) {
                        final int hashChunkHeight = in.readVarInt(false);
                        if (this.hashChunkHeight != hashChunkHeight) {
                            throw new IllegalStateException("Hash chunk height mismatch, config=" + this.hashChunkHeight + " disk=" + hashChunkHeight);
                        }
                    } else {
                        throw new IOException("Unknown data source metadata field: " + fieldNum);
                    }
                }
                validLeafPathRange = new KeyRange(minValidKey, maxValidKey);
            }
            Files.delete(sourceFile);
            return true;
        }
        return false;
    }

    @Override
    public void registerMetrics(final Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void copyStatisticsFrom(final VirtualDataSource that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================================================================================================================
    // private methods
    /**
     * Shutdown threads if they are running and wait for them to finish
     *
     * @param executors array of threads to shut down.
     * @throws IOException if there was a problem or timeout shutting down threads.
     */
    private void shutdownThreadsAndWait(final ExecutorService... executors) throws IOException {
        try {
            // shutdown threads
            for (final ExecutorService executor : executors) {
                if (!executor.isShutdown()) {
                    executor.shutdown();
                    final boolean finishedWithoutTimeout = executor.awaitTermination(5, TimeUnit.MINUTES);
                    if (!finishedWithoutTimeout) {
                        throw new IOException("Timeout while waiting for executor service to finish.");
                    }
                }
            }
        } catch (final InterruptedException e) {
            logger.warn(EXCEPTION.getMarker(), "[{}] Interrupted while waiting on executors to shutdown", tableName, e);
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for shutdown to finish.", e);
        }
    }

    /**
     * Run a runnable on background thread using snapshot ExecutorService, counting down latch when
     * done.
     *
     * @param countDownLatch latch to count down when done
     * @param taskName the name of the task for logging
     * @param runnable the code to run
     */
    private void runWithSnapshotExecutor(final CountDownLatch countDownLatch, final String taskName, final Callable<Object> runnable) {
        snapshotExecutor.submit(() -> {
            final long START = System.currentTimeMillis();
            try {
                runnable.call();
                logger.trace(MERKLE_DB.getMarker(), "[{}] Snapshot {} complete in {} seconds", tableName, taskName, (System.currentTimeMillis() - START) * UnitConstants.MILLISECONDS_TO_SECONDS);
                // turns this into a callable, so it can throw checked
                return true;
                // exceptions
            } catch (final Throwable t) {
                // log and rethrow
                logger.error(EXCEPTION.getMarker(), "[{}] Snapshot {} failed", tableName, taskName, t);
                throw t;
            } finally {
                countDownLatch.countDown();
            }
        });
    }

    /**
     * Write all hashes to hashStore
     */
    private void writeHashes(final long maxValidPath, @NonNull final Stream<VirtualHashChunk> dirtyHashes, final boolean useCache) throws IOException {
        if (maxValidPath < 0) {
            // Empty store
            hashChunkStore.updateValidKeyRange(-1, -1);
        } else {
            hashChunkStore.updateValidKeyRange(0, VirtualHashChunk.lastChunkIdForPaths(maxValidPath, hashChunkHeight));
        }
        if (maxValidPath < 0) {
            // nothing to do
            return;
        }
        hashChunkStore.startWriting();
        dirtyHashes.forEach(chunk -> {
            statisticsUpdater.countFlushHashesWritten();
            final long chunkId = chunk.getChunkId();
            if (useCache && (chunkId < hashChunkCacheThreshold)) {
                hashChunkCache.put(chunkId, chunk);
            } else {
                try {
                    hashChunkStore.put(chunkId, chunk::writeTo, chunk.getSerializedSizeInBytes());
                } catch (final IOException e) {
                    logger.error(EXCEPTION.getMarker(), "[{}] IOException writing hash chunks", tableName, e);
                    throw new UncheckedIOException(e);
                }
            }
        });
        final DataFileReader newHashesFile = hashChunkStore.endWriting();
        statisticsUpdater.setFlushHashesStoreFileSize(newHashesFile);
    }

    /**
     * Write all the given leaf records to pathToKeyValue
     */
    private void writeLeavesToPathToKeyValue(final long firstLeafPath, final long lastLeafPath, @NonNull final VirtualLeafBytes<?>[] dirtyLeaves) throws IOException {
        if (lastLeafPath < 0) {
            // Empty store
            keyValueStore.updateValidKeyRange(-1, -1);
        } else {
            keyValueStore.updateValidKeyRange(firstLeafPath, lastLeafPath);
        }
        if (dirtyLeaves.length == 0) {
            // Nothing to do
            return;
        }
        // Functionally, leaves don't have to be sorted. However, performance wise, sorting
        // is beneficial, as adjacent leaves are written together, which reduces the number
        // of random reads later. Treat dirtyLeaves as immutable.
        VirtualLeafBytes<?>[] sortedDirtyLeaves = dirtyLeaves.clone();
        Arrays.parallelSort(sortedDirtyLeaves, Comparator.comparingLong(VirtualLeafBytes::path));
        keyValueStore.startWriting();
        // Iterate over leaf records
        for (VirtualLeafBytes<?> leafBytes : sortedDirtyLeaves) {
            // Update path to K/V store
            try {
                keyValueStore.put(leafBytes.path(), leafBytes::writeTo, leafBytes.getSizeInBytes());
            } catch (final IOException e) {
                logger.error(EXCEPTION.getMarker(), "[{}] IOException writing to pathToKeyValue", tableName, e);
                throw new UncheckedIOException(e);
            }
            statisticsUpdater.countFlushLeavesWritten();
        }
        // end writing
        final DataFileReader pathToKeyValueReader = keyValueStore.endWriting();
        statisticsUpdater.setFlushLeavesStoreFileSize(pathToKeyValueReader);
    }

    /**
     * Write all the given leaf records to keyToPath
     */
    private void writeLeavesToKeyToPath(final long firstLeafPath, final long lastLeafPath, @NonNull final VirtualLeafBytes<?>[] dirtyLeaves, @NonNull final VirtualLeafBytes<?>[] deletedLeaves, boolean isReconnect) throws IOException {
        if (dirtyLeaves.length == 0 && deletedLeaves.length == 0) {
            // Nothing to do
            return;
        }
        keyToPath.startWriting();
        // Iterate over leaf records
        for (final VirtualLeafBytes<?> leafBytes : dirtyLeaves) {
            // Check if the record is new or moved. If not, skip the path update
            if (leafBytes.isNewOrMoved()) {
                final long path = leafBytes.path();
                // Update key to path index
                keyToPath.put(leafBytes.keyBytes(), path);
                statisticsUpdater.countFlushLeafKeysWritten();
            }
            // cache the record
            invalidateReadCache(leafBytes.keyBytes());
        }
        // Iterate over leaf records to delete
        for (VirtualLeafBytes<?> leafBytes : deletedLeaves) {
            // Update key to path index. In some cases (e.g. during reconnect), some leaves in the
            // deletedLeaves stream have been moved to different paths in the tree. This is good
            // indication that these leaves should not be deleted. This is why putIfEqual() and
            // deleteIfEqual() are used below rather than unconditional put() and delete() as for
            // dirtyLeaves stream above
            if (isReconnect) {
                keyToPath.deleteIfEqual(leafBytes.keyBytes(), leafBytes.path());
            } else {
                keyToPath.delete(leafBytes.keyBytes());
            }
            statisticsUpdater.countFlushLeavesDeleted();
            // delete from pathToKeyValue, we don't need to explicitly delete leaves as
            // they will be deleted on
            // next merge based on range of valid leaf paths. If a leaf at path X is deleted
            // then a new leaf is
            // inserted at path X then the record is just updated to new leaf's data.
            // delete the record from the cache
            invalidateReadCache(leafBytes.keyBytes());
        }
        // end writing
        final DataFileReader keyToPathReader = keyToPath.endWriting();
        statisticsUpdater.setFlushLeafKeysStoreFileSize(keyToPathReader);
        if (!compactionCoordinator.isCompactionRunning(OBJECT_KEY_TO_PATH)) {
            keyToPath.resizeIfNeeded(firstLeafPath, lastLeafPath);
        }
    }

    DataFileCompactor newHashChunkStoreCompactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    DataFileCompactor newKeyValueStoreCompactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    DataFileCompactor newKeyToPathCompactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Invalidates the given key in virtual leaf record cache, if the cache is enabled.
     * <p>
     * If the key is deleted, it's still updated in the cache. It means no record with the given
     * key exists in the data source, so further lookups for the key are skipped.
     * <p>
     * Cache index is calculated as the key's hash code % cache size. The cache is only updated,
     * if the current record at this index has the given key. If the key is different, no update is
     * performed.
     *
     * @param keyBytes virtual key
     */
    private void invalidateReadCache(final Bytes keyBytes) {
        if (leafRecordCache == null) {
            return;
        }
        final int keyHashCode = keyBytes.hashCode();
        final int cacheIndex = Math.abs(keyHashCode % leafRecordCacheSize);
        final VirtualLeafBytes<?> cached = leafRecordCache[cacheIndex];
        if ((cached != null) && keyBytes.equals(cached.keyBytes())) {
            leafRecordCache[cacheIndex] = null;
        }
    }

    public void runHashChunkStoreCompaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void runPathToKeyValueStoreCompaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void runKeyToPathStoreCompaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void awaitForCurrentCompactionsToComplete(final long timeoutMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MemoryIndexDiskKeyValueStore getHashChunkStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HalfDiskHashMap getKeyToPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MemoryIndexDiskKeyValueStore getKeyValueStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    MerkleDbCompactionCoordinator getCompactionCoordinator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LongList getIdToDiskLocationHashChunks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LongList getPathToDiskLocationLeafNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
