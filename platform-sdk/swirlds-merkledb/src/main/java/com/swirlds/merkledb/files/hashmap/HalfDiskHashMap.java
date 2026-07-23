// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files.hashmap;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.MERKLE_DB;
import static java.util.Objects.requireNonNull;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.merkledb.FileStatisticAware;
import com.swirlds.merkledb.Snapshotable;
import com.swirlds.merkledb.collections.LongList;
import com.swirlds.merkledb.collections.LongListDisk;
import com.swirlds.merkledb.collections.LongListSegment;
import com.swirlds.merkledb.collections.OffHeapUser;
import com.swirlds.merkledb.config.MerkleDbConfig;
import com.swirlds.merkledb.files.DataFileCollection;
import com.swirlds.merkledb.files.DataFileCollection.LoadedDataCallback;
import com.swirlds.merkledb.files.DataFileCommon;
import com.swirlds.merkledb.files.DataFileReader;
import com.swirlds.merkledb.files.MemoryIndexDiskKeyValueStore;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.eclipse.collections.api.tuple.primitive.IntObjectPair;
import org.eclipse.collections.impl.map.mutable.primitive.IntObjectHashMap;
import org.hiero.base.concurrent.AbstractTask;
import org.hiero.base.file.FileSystemManager;

/**
 * This is a hash map implementation where the bucket index is in RAM and the buckets are on disk.
 * It maps a VirtualKey to a long value. This allows very large maps with minimal RAM usage and the
 * best performance profile as by using an in memory index we avoid the need for random disk writes.
 * Random disk writes are horrible performance wise in our testing.
 *
 * <p>This implementation depends on good hashCode() implementation on the keys, if there are too
 * many hash collisions the performance can get bad.
 *
 * <p><b>IMPORTANT: This implementation assumes a single writing thread. There can be multiple
 * readers while writing is happening.</b>
 */
public class HalfDiskHashMap implements AutoCloseable, Snapshotable, FileStatisticAware, OffHeapUser {

    private static final Logger logger = LogManager.getLogger(HalfDiskHashMap.class);

    /**
     * The version number for format of current data files
     */
    private static final int METADATA_FILE_FORMAT_VERSION = 1;

    /**
     * Metadata file name suffix with extension.
     */
    private static final String METADATA_FILENAME_SUFFIX = "_metadata.hdhm";

    /**
     * Bucket index file name suffix with extension
     */
    private static final String BUCKET_INDEX_FILENAME_SUFFIX = "_bucket_index.ll";

    /**
     * A marker to indicate that a value should be deleted from the map, or that there is
     * no old value to compare against in putIfEqual/deleteIfEqual
     */
    protected static final long INVALID_VALUE = Long.MIN_VALUE;

    /**
     * The average number of entries per bucket we aim for. When map size grows and
     * starts to exceed the number of buckets times this average number of entries, the
     * map is resized by doubling the number of buckets.
     */
    private final int goodAverageBucketEntryCount;

    /**
     * When average number of keys per bucket exceeds PERCENT_START_RESIZE percent of
     * goodAverageBucketEntryCount, HDHM will be resized to double the number of buckets.
     */
    static final int PERCENT_START_RESIZE = 70;

    /**
     * Platform configuration
     */
    @NonNull
    private final Configuration config;

    /**
     * Long list used for mapping bucketIndex(index into list) to disk location for latest copy of
     * bucket
     */
    private final LongList bucketIndexToBucketLocation;

    /**
     * DataFileCollection manages the files storing the buckets on disk
     */
    private final DataFileCollection fileCollection;

    /**
     * This is the next power of 2 bigger than minimumBuckets. It needs to be a power of two, so
     * that we can optimize and avoid the cost of doing a % to find the bucket index from hash code.
     */
    private final AtomicInteger numOfBuckets = new AtomicInteger();

    private final AtomicInteger bucketMaskBits = new AtomicInteger(0);

    /**
     * The name to use for the files prefix on disk
     */
    private final String storeName;

    /**
     * Bucket pool used by this HDHM
     */
    private final ReusableBucketPool bucketPool;

    /**
     * Store for session data during a writing transaction
     */
    private IntObjectHashMap<List<BucketMutation>> oneTransactionsData = null;

    // Fields related to flushes
    /**
     * The thread that called startWriting. We use it to check that other writing calls are done on
     * same thread
     */
    private Thread writingThread;

    /**
     * Fork-join pool for HDHM.endWriting()
     */
    private static volatile ForkJoinPool flushingPool = null;

    /**
     * This method is invoked from a non-static method and uses the provided configuration.
     * Consequently, the flushing pool will be initialized using the configuration provided
     * by the first instance of HalfDiskHashMap class that calls the relevant non-static method.
     * Subsequent calls will reuse the same pool, regardless of any new configurations provided.
     * </br>
     * FUTURE WORK: it can be moved to MerkleDb.
     */
    private static ForkJoinPool getFlushingPool(@NonNull final Configuration config) {
        requireNonNull(config);
        ForkJoinPool pool = flushingPool;
        if (pool == null) {
            synchronized (HalfDiskHashMap.class) {
                pool = flushingPool;
                if (pool == null) {
                    final MerkleDbConfig merkleDbConfig = config.getConfigData(MerkleDbConfig.class);
                    final int flushThreadCount = merkleDbConfig.getNumHalfDiskHashMapFlushThreads();
                    pool = new ForkJoinPool(flushThreadCount);
                    flushingPool = pool;
                }
            }
        }
        return pool;
    }

    /**
     * Construct a new HalfDiskHashMap
     *
     * @param configuration                  Platform configuration.
     * @param fileSystemManager              File system manager to use for resolving file locations
     * @param initialCapacity                Initial map capacity. This should be more than big enough to avoid too
     *                                       many key collisions. This capacity is used to calculate the initial number
     *                                       of key buckets to store key to path entries. This number of buckets will
     *                                       then grow over time as needed
     * @param storeDir                       The directory to use for storing data files.
     * @param storeName                      The name for the data store, this allows more than one data store in a
     *                                       single directory.
     * @param legacyStoreName                Base name for the data store. If not null, the store will process
     *                                       files with this prefix at startup. New files in the store will be prefixed with {@code
     *                                       storeName}
     * @param preferDiskBasedIndex           When true we will use disk based index rather than ram where
     *                                       possible. This will come with a significant performance cost, especially for writing. It
     *                                       is possible to load a data source that was written with memory index with disk based
     *                                       index and vice versa.
     * @throws IOException If there was a problem creating or opening a set of data files.
     */
    public HalfDiskHashMap(@NonNull final Configuration configuration, @NonNull final FileSystemManager fileSystemManager, final long initialCapacity, final Path storeDir, final String storeName, final String legacyStoreName, final boolean preferDiskBasedIndex) throws IOException {
        this.config = requireNonNull(configuration);
        final MerkleDbConfig merkleDbConfig = this.config.getConfigData(MerkleDbConfig.class);
        this.goodAverageBucketEntryCount = merkleDbConfig.goodAverageBucketEntryCount();
        // Max number of keys is limited by merkleDbConfig.maxNumberOfKeys. Number of buckets is,
        // on average, goodAverageBucketEntryCount times smaller than the number of keys.
        // Additionally, HDHM resize is initiated, when avg number of keys per bucket exceeds
        // PERCENT_START_RESIZE percent of goodAverageBucketEntryCount. Set index capacity to
        // max number of keys / goodAverageBucketEntryCount / percent, rounded up to the nearest
        // power of two, since the number of buckets is always a power of two
        final long bucketIndexCapacity = calculateBucketIndexCapacity(merkleDbConfig.maxNumOfKeys(), goodAverageBucketEntryCount);
        this.storeName = storeName;
        Path indexFile = storeDir.resolve(storeName + BUCKET_INDEX_FILENAME_SUFFIX);
        // create bucket pool
        this.bucketPool = new ReusableBucketPool(Bucket::new);
        // load or create new
        LoadedDataCallback loadedDataCallback;
        if (Files.exists(storeDir)) {
            // load metadata
            Path metaDataFile = storeDir.resolve(storeName + METADATA_FILENAME_SUFFIX);
            boolean loadedLegacyMetadata = false;
            if (!Files.exists(metaDataFile)) {
                metaDataFile = storeDir.resolve(legacyStoreName + METADATA_FILENAME_SUFFIX);
                indexFile = storeDir.resolve(legacyStoreName + BUCKET_INDEX_FILENAME_SUFFIX);
                loadedLegacyMetadata = true;
            }
            if (Files.exists(metaDataFile)) {
                try (DataInputStream metaIn = new DataInputStream(Files.newInputStream(metaDataFile))) {
                    final int fileVersion = metaIn.readInt();
                    if (fileVersion != METADATA_FILE_FORMAT_VERSION) {
                        throw new IOException("Tried to read a file with incompatible file format version [" + fileVersion + "], expected [" + METADATA_FILE_FORMAT_VERSION + "].");
                    }
                    // backwards compatibility, was: minimumBuckets
                    metaIn.readInt();
                    setNumberOfBuckets(metaIn.readInt());
                }
                if (loadedLegacyMetadata) {
                    Files.delete(metaDataFile);
                }
            } else {
                logger.error(EXCEPTION.getMarker(), "Loading existing set of data files but no metadata file was found in [{}]", storeDir.toAbsolutePath());
                throw new IOException("Can not load an existing HalfDiskHashMap from [" + storeDir.toAbsolutePath() + "] because metadata file is missing");
            }
            // load or rebuild index
            final boolean forceIndexRebuilding = merkleDbConfig.indexRebuildingEnforced();
            if (Files.exists(indexFile) && !forceIndexRebuilding) {
                bucketIndexToBucketLocation = preferDiskBasedIndex ? new LongListDisk(indexFile, bucketIndexCapacity, configuration, fileSystemManager) : new LongListSegment(indexFile, bucketIndexCapacity, configuration);
                loadedDataCallback = null;
            } else {
                // create new index and setup call back to rebuild
                bucketIndexToBucketLocation = preferDiskBasedIndex ? new LongListDisk(bucketIndexCapacity, configuration, fileSystemManager) : new LongListSegment(bucketIndexCapacity, configuration);
                loadedDataCallback = (dataLocation, bucketData) -> {
                    final Bucket bucket = bucketPool.getBucket();
                    bucket.readFrom(bucketData);
                    bucketIndexToBucketLocation.put(bucket.getBucketIndex(), dataLocation);
                };
            }
        } else {
            // create store dir
            Files.createDirectories(storeDir);
            // calculate number of entries we can store in a disk page
            final int minimumBuckets = (int) (initialCapacity / goodAverageBucketEntryCount);
            // numOfBuckets is the nearest power of two greater than minimumBuckets with a min of 2
            setNumberOfBuckets(Math.max(Integer.highestOneBit(minimumBuckets) * 2, 2));
            // create new index
            bucketIndexToBucketLocation = preferDiskBasedIndex ? new LongListDisk(bucketIndexCapacity, configuration, fileSystemManager) : new LongListSegment(bucketIndexCapacity, configuration);
            // we are new, so no need for a loadedDataCallback
            loadedDataCallback = null;
            // write metadata
            writeMetadata(storeDir);
            logger.info(MERKLE_DB.getMarker(), "HalfDiskHashMap [{}] created with minimumBuckets={} and numOfBuckets={}", storeName, minimumBuckets, numOfBuckets);
        }
        bucketIndexToBucketLocation.updateValidRange(0, numOfBuckets.get() - 1);
        // create file collection
        fileCollection = new DataFileCollection(// Need: propagate MerkleDb merkleDbConfig from the database
        merkleDbConfig, storeDir, storeName, legacyStoreName, loadedDataCallback);
        fileCollection.updateValidKeyRange(0, numOfBuckets.get() - 1);
    }

    private void writeMetadata(final Path dir) throws IOException {
        try (DataOutputStream metaOut = new DataOutputStream(Files.newOutputStream(dir.resolve(storeName + METADATA_FILENAME_SUFFIX)))) {
            metaOut.writeInt(METADATA_FILE_FORMAT_VERSION);
            // backwards compatibility, was: minimumBuckets
            metaOut.writeInt(0);
            metaOut.writeInt(numOfBuckets.get());
            metaOut.flush();
        }
    }

    public void repair(final long firstLeafPath, final long lastLeafPath, final MemoryIndexDiskKeyValueStore store) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void snapshot(final Path snapshotDirectory) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getOffHeapConsumption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongSummaryStatistics getFilesSizeStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // =================================================================================================================
    // Writing API - Single thead safe
    public void startWriting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<BucketMutation> findBucketForUpdate(final Bytes keyBytes, final int keyHashCode) {
        if (keyBytes == null) {
            throw new IllegalArgumentException("Can not write a null key");
        }
        if (oneTransactionsData == null) {
            throw new IllegalStateException("Trying to write to a HalfDiskHashMap when you have not called startWriting().");
        }
        if (Thread.currentThread() != writingThread) {
            throw new IllegalStateException("Tried to write with different thread to startWriting()");
        }
        // store key and value in transaction cache
        final int bucketIndex = computeBucketIndex(keyHashCode);
        // For most buckets, there will be just one key/path mapping update. Sometimes, two.
        // A short array list of 2 elements should work fine here. In the worst case, when
        // there are many updates to a single bucket, the list will be resized
        return oneTransactionsData.getIfAbsentPut(bucketIndex, () -> new ArrayList<>(2));
    }

    public void put(final Bytes keyBytes, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void put(final Bytes keyBytes, final int keyHashCode, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delete(final Bytes keyBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteIfEqual(final Bytes keyBytes, final long oldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public DataFileReader endWriting() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A simple task to submit individual tasks to load, update, and store buckets
     * according to oneTransactionData. This task doesn't have any dependencies.
     */
    private class SubmitBucketTask extends AbstractTask {

        private final AbstractTask notifyTask;

        public SubmitBucketTask(final ForkJoinPool pool, final AbstractTask notifyTask) {
            super(pool, 1);
            this.notifyTask = notifyTask;
        }

        @Override
        protected boolean onExecute() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onException(final Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A task to load a bucket, apply all given updates (bucket mutations), and then
     * store the updated bucket to the file collection. After the task is complete,
     * it notifies the given notifyTask using send().
     */
    private class BucketTask extends AbstractTask {

        /// Bucket index
        private final int bucketIndex;

        /// Bucket mutations to apply to the bucket
        private final List<BucketMutation> keyUpdates;

        /// A task to notify, when bucket processing is complete
        private final AbstractTask notifyTask;

        BucketTask(final ForkJoinPool pool, final int bucketIndex, final List<BucketMutation> keyUpdates, final AbstractTask notifyTask) {
            super(pool, 1);
            this.bucketIndex = bucketIndex;
            this.keyUpdates = keyUpdates;
            this.notifyTask = notifyTask;
        }

        @Override
        protected boolean onExecute() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void onException(final Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A no-op task, which is used in {@link #endWriting()} to wait till all buckets
     * are processed. The task is created right in {@link #endWriting()}, but not started.
     * All individual bucket tasks notify this task, so when all buckets are processed,
     * this task is run, and {@link #endWriting()} is unblocked.
     */
    private static class NotifyTask extends AbstractTask {

        NotifyTask(final ForkJoinPool pool, final int bucketCount) {
            super(pool, bucketCount);
        }

        @Override
        protected boolean onExecute() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // =================================================================================================================
    // Reading API - Multi thead safe
    public long get(final Bytes keyBytes, final long notFoundValue) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long get(final Bytes keyBytes, final int keyHashCode, final long notFoundValue) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Bucket readBucket(final int bucketIndex) throws IOException {
        final BufferedData bucketData = fileCollection.readDataItemUsingIndex(bucketIndexToBucketLocation, bucketIndex);
        if (bucketData == null) {
            return null;
        }
        final Bucket bucket = bucketPool.getBucket();
        bucket.readFrom(bucketData);
        return bucket;
    }

    // -- Resize --
    public boolean isResizeNeeded(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resizeIfNeeded(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // =================================================================================================================
    // Debugging Print API
    public void printStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataFileCollection getFileCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LongList getBucketIndexToBucketLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // =================================================================================================================
    // Private API
    private long calculateBucketIndexCapacity(final long maxNumOfKeys, final int goodAverageBucketEntryCount) {
        // When the number of buckets reaches PERCENT_START_RESIZE percent, HDHM is doubled. We
        // need the last resize to cover all keys, i.e. be greater than maxNumOfKeys
        final long lastResizeStartedAtCount = maxNumOfKeys * 100L / PERCENT_START_RESIZE;
        return Long.highestOneBit(lastResizeStartedAtCount / goodAverageBucketEntryCount) * 2;
    }

    /**
     * Updates the number of buckets and bucket mask bits. The new value must be a power of 2.
     */
    private void setNumberOfBuckets(final int newValue) {
        numOfBuckets.set(newValue);
        final int trailingZeroes = Integer.numberOfTrailingZeros(newValue);
        bucketMaskBits.set(trailingZeroes);
    }

    // For testing purposes
    int getNumOfBuckets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes which bucket a key with the given hash falls. Depends on the fact the numOfBuckets
     * is a power of two. Based on same calculation that is used in java HashMap.
     *
     * @param keyHash the int hash for key
     * @return the index of the bucket that key falls in
     */
    private int computeBucketIndex(final int keyHash) {
        return (numOfBuckets.get() - 1) & keyHash;
    }
}
