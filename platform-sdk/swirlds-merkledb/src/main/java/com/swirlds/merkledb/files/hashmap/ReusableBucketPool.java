// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files.hashmap;

import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Function;

/**
 * HalfDiskHashMap buckets are somewhat expensive resources. Every bucket has an
 * underlying byte buffer to store bucket data and metadata, and the number of
 * buckets is huge. This class provides a bucket pool, so buckets can be reused
 * rather than created on every read / write call.
 *
 * <p>Bucket pool is accessed from multiple threads:
 * <ul>
 *     <li>Transaction thread, when a key path is loaded from HDHM as a part of
 *     get call</li>
 *     <li>Lifecycle thread, when updated bucket is written to disk in the end
 *     of HDHM flushing</li>
 *     <li>HDHM background bucket reading threads</li>
 *     <li>Warmup (aka prefetch) threads</li>
 * </ul>
 *
 * <p>If buckets were created, updated, and then released (marked as available
 * for other threads) on a single thread, this class would be as simple as a
 * single {@link ThreadLocal} object. This is not the case, unfortunately. For
 * example, when HDHM background reading threads read buckets from disk, buckets
 * are requested from the pool. Then buckets are updated and then stored to
 * disk on a different thread. After that buckets can be reused. This is why the
 * pool is implemented as an array of buckets with fast concurrent read/write
 * access from multiple threads.
 */
public class ReusableBucketPool {

    /**
     * Default number of reusable buckets in this pool
     */
    private static final int DEFAULT_POOL_SIZE = 64;

    /**
     * Buckets
     */
    private final ConcurrentLinkedDeque<Bucket> buckets;

    private final Function<ReusableBucketPool, Bucket> newBucketSupplier;

    /**
     * Creates a new reusable bucket pool of the default size.
     *
     * @param bucketSupplier To create new buckets
     */
    public ReusableBucketPool(final Function<ReusableBucketPool, Bucket> bucketSupplier) {
        this(DEFAULT_POOL_SIZE, bucketSupplier);
    }

    /**
     * Creates a new reusable bucket pool of the specified size.
     *
     * @param bucketSupplier To create new buckets
     */
    public ReusableBucketPool(final int size, Function<ReusableBucketPool, Bucket> bucketSupplier) {
        this.newBucketSupplier = bucketSupplier;
        buckets = new ConcurrentLinkedDeque<>();
        for (int i = 0; i < size; i++) {
            buckets.offerLast(bucketSupplier.apply(this));
        }
    }

    public Bucket getBucket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void releaseBucket(final Bucket bucket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
