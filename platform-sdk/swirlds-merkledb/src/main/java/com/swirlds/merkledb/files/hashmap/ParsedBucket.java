// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files.hashmap;

import static com.hedera.pbj.runtime.ProtoParserTools.TAG_FIELD_OFFSET;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.merkledb.files.hashmap.HalfDiskHashMap.INVALID_VALUE;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 */
public final class ParsedBucket extends Bucket {

    private static final Logger logger = LogManager.getLogger(ParsedBucket.class);

    /**
     * Bucket index
     */
    private int bucketIndex = 0;

    /**
     * List of bucket entries in this bucket
     */
    private final List<BucketEntry> entries = new ArrayList<>(64);

    /**
     * Create a new bucket with the default size.
     */
    public ParsedBucket() {
        this(null);
    }

    /**
     * Create a new bucket with the default size.
     */
    ParsedBucket(final ReusableBucketPool bucketPool) {
        super(bucketPool);
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBucketIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBucketIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBucketEntryCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int sizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long findValue(final int keyHashCode, final Bytes key, final long notFoundValue) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean putValue(final Bytes keyBytes, final int keyHashCode, final long oldValue, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEachEntry(final Consumer<BucketEntry> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<BucketEntry> getEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readFrom(final ReadableSequentialData in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // =================================================================================================================
    // Private API
    private int findEntryIndex(final int keyHashCode, final Bytes keyBytes) throws IOException {
        final int entryCount = entries.size();
        for (int index = 0; index < entryCount; index++) {
            final BucketEntry entry = entries.get(index);
            if (keyHashCode == entry.getHashCode()) {
                if (entry.getKeyBytes().equals(keyBytes)) {
                    return index;
                }
            }
        }
        return -1;
    }

    @SuppressWarnings("StringConcatenationInsideStringBufferAppend")
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A single entry in a bucket, which contains key hash code, value (usually, path), and full
     * serialized key. A bucket may contain multiple such entries.
     *
     * <p>This class would be a record, if it was immutable. However, when a value is updated
     * in a bucket, and a bucket entry already exists for the same key, instead of creating a new
     * entry, we just update the value in the existing entry.
     */
    public static class BucketEntry {

        /**
         * Key hash code
         */
        private final int hashCode;

        /**
         * Long value. May be updated
         */
        private long value;

        /**
         * Key
         */
        private final Bytes keyBytes;

        /**
         * Creates new bucket entry from hash code, value, and serialized key bytes
         */
        public BucketEntry(final int hashCode, final long value, @NonNull final Bytes keyBytes) {
            this.hashCode = hashCode;
            this.value = value;
            this.keyBytes = keyBytes;
        }

        /**
         * Creates new bucket entry by reading its fields from the given protobuf buffer
         */
        public BucketEntry(final ReadableSequentialData entryData) {
            // defaults
            int hashCode = 0;
            long value = 0;
            Bytes keyBytes = null;
            // read fields
            while (entryData.hasRemaining()) {
                final int tag = entryData.readVarInt(false);
                final int fieldNum = tag >> TAG_FIELD_OFFSET;
                if (fieldNum == Bucket.FIELD_BUCKETENTRY_HASHCODE.number()) {
                    hashCode = entryData.readInt();
                } else if (fieldNum == Bucket.FIELD_BUCKETENTRY_VALUE.number()) {
                    value = entryData.readLong();
                } else if (fieldNum == Bucket.FIELD_BUCKETENTRY_KEYBYTES.number()) {
                    final int bytesSize = entryData.readVarInt(false);
                    keyBytes = entryData.readBytes(bytesSize);
                } else {
                    throw new IllegalArgumentException("Unknown bucket entry field: " + fieldNum);
                }
            }
            // check required fields
            if (keyBytes == null) {
                throw new IllegalArgumentException("Null key for bucket entry");
            }
            this.hashCode = hashCode;
            this.value = value;
            this.keyBytes = keyBytes;
        }

        public int getHashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setValue(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Bytes getKeyBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int sizeInBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void writeTo(final WritableSequentialData out) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
