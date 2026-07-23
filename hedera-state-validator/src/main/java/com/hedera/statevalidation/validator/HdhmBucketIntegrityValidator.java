// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import static com.hedera.statevalidation.util.ConfigUtils.COLLECTED_INFO_THRESHOLD;
import static com.hedera.statevalidation.util.LogUtils.printFileDataLocationError;
import com.hedera.hapi.platform.state.StateKey;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.statevalidation.util.reflect.BucketIterator;
import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.merkledb.MerkleDbDataSource;
import com.swirlds.merkledb.collections.LongList;
import com.swirlds.merkledb.files.DataFileCollection;
import com.swirlds.merkledb.files.hashmap.ParsedBucket;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @see HdhmBucketValidator
 */
public class HdhmBucketIntegrityValidator implements HdhmBucketValidator {

    private static final Logger log = LogManager.getLogger(HdhmBucketIntegrityValidator.class);

    public static final String HDHM_GROUP = "hdhm";

    private DataFileCollection pathToKeyValueDfc;

    private LongList pathToDiskLocationLeafNodes;

    private final AtomicLong processedCount = new AtomicLong(0);

    private final CopyOnWriteArrayList<StalePathInfo> stalePathsInfos = new CopyOnWriteArrayList<>();

    private final CopyOnWriteArrayList<NullLeafInfo> nullLeafsInfo = new CopyOnWriteArrayList<>();

    private final CopyOnWriteArrayList<UnexpectedKeyInfo> unexpectedKeyInfos = new CopyOnWriteArrayList<>();

    private final CopyOnWriteArrayList<PathMismatchInfo> pathMismatchInfos = new CopyOnWriteArrayList<>();

    private final CopyOnWriteArrayList<BucketIndexMismatchInfo> bucketIndexMismatchInfos = new CopyOnWriteArrayList<>();

    private final CopyOnWriteArrayList<HashCodeMismatchInfo> hashCodeMismatchInfos = new CopyOnWriteArrayList<>();

    @Override
    @NonNull
    public String getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(@NonNull final VirtualMapState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processBucket(long bucketLocation, @NonNull final ParsedBucket bucket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---
    private static StateKey parseKey(Bytes keyBytes) throws ParseException {
        return StateKey.PROTOBUF.parse(keyBytes);
    }

    private static <T> void collectInfo(T info, CopyOnWriteArrayList<T> list) {
        if (COLLECTED_INFO_THRESHOLD == 0 || list.size() < COLLECTED_INFO_THRESHOLD) {
            list.add(info);
        }
    }

    // Bucket entry path is not found in the leaf index
    record StalePathInfo(long path, StateKey key) {

        @Override
        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Bucket entry path is in the leaf index, but leaf data cannot be loaded
    private record NullLeafInfo(long path, StateKey key) {

        @Override
        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Bucket entry key doesn't match leaf key, leaf is loaded by entry path
    record UnexpectedKeyInfo(long path, StateKey expectedKey, StateKey actualKey) {

        @Override
        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Bucket entry path doesn't match leaf path, leaf is loaded by entry path
    private record PathMismatchInfo(long expectedPath, long actualPath, StateKey key) {

        @Override
        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Bucket entry landed in wrong bucket (entry's hash code & bucket index != bucket index)
    private record BucketIndexMismatchInfo(int entryHashCode, int bucketIndex) {

        @Override
        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Bucket entry hash code doesn't match key bytes hash code (hash code integrity broken)
    private record HashCodeMismatchInfo(int entryHashCode, int keyBytesHashCode) {

        @Override
        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
