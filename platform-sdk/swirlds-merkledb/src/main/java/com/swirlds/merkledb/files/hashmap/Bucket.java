// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files.hashmap;

import static com.hedera.pbj.runtime.ProtoParserTools.TAG_FIELD_OFFSET;
import static com.swirlds.logging.legacy.LogMarker.MERKLE_DB;
import static com.swirlds.merkledb.files.hashmap.HalfDiskHashMap.INVALID_VALUE;
import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Class for accessing the data in a bucket. Each bucket has an index and contains a number
 * of bucket entries. Entries contain key hash codes (as a single bucket may contain keys
 * with different hash codes), values, and full serialized key bytes.
 *
 * <p>This class is not fully thread safe. Buckets may be updated in one thread and then
 * accessed from different threads, this use case is supported. However, buckets aren't
 * designed to be updated concurrently from multiple threads.
 *
 * <p>Protobuf schema:
 *
 * <pre>
 * message Bucket {
 *
 *     // Bucket index
 *     uint32 index = 1;
 *
 *     // Items
 *     repeated BucketEntry entries = 11;
 * }
 *
 * message BucketEntry {
 *
 *     // Key hash code
 *     int32 hashCode = 1;
 *
 *     // Entry value, e.g. path
 *     int64 value = 2;
 *
 *     // Serialized key
 *     bytes keyBytes = 3;
 * }
 * </pre>
 */
public sealed class Bucket implements Closeable permits ParsedBucket {

    private static final Logger logger = LogManager.getLogger(Bucket.class);

    /**
     * Keep track of the bucket with most keys we have ever created for logging
     */
    private static final AtomicInteger LARGEST_BUCKET_CREATED = new AtomicInteger(0);

    protected static final FieldDefinition FIELD_BUCKET_INDEX = new FieldDefinition("index", FieldType.FIXED32, false, false, false, 1);

    protected static final FieldDefinition FIELD_BUCKET_ENTRIES = new FieldDefinition("entries", FieldType.MESSAGE, true, true, false, 11);

    protected static final FieldDefinition FIELD_BUCKETENTRY_HASHCODE = new FieldDefinition("hashCode", FieldType.FIXED32, false, false, false, 1);

    protected static final FieldDefinition FIELD_BUCKETENTRY_VALUE = new FieldDefinition("value", FieldType.FIXED64, false, false, false, 2);

    protected static final FieldDefinition FIELD_BUCKETENTRY_KEYBYTES = new FieldDefinition("keyBytes", FieldType.BYTES, false, false, false, 3);

    /**
     * Size of FIELD_BUCKET_INDEX, in bytes.
     */
    private static final int METADATA_SIZE = ProtoWriterTools.sizeOfTag(FIELD_BUCKET_INDEX, ProtoConstants.WIRE_TYPE_FIXED_32_BIT) + Integer.BYTES;

    /**
     * Bucket pool this bucket is managed by, optional. If not null, the bucket is
     * released back to the pool on close.
     */
    protected final ReusableBucketPool bucketPool;

    private volatile BufferedData bucketData;

    private volatile long bucketIndexFieldOffset = 0;

    /**
     * Create a new bucket with the default size.
     */
    protected Bucket() {
        this(null);
    }

    /**
     * Create a new bucket with the default size.
     */
    protected Bucket(final ReusableBucketPool bucketPool) {
        this.bucketPool = bucketPool;
        this.bucketData = BufferedData.allocate(METADATA_SIZE);
        clear();
    }

    private void setSize(final int size, final boolean keepContent) {
        if (bucketData.capacity() < size) {
            final BufferedData newData = BufferedData.allocate(size);
            if (keepContent) {
                bucketData.resetPosition();
                newData.writeBytes(bucketData);
            }
            bucketData = newData;
        }
        bucketData.resetPosition();
        bucketData.limit(size);
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBucketIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBucketIndex(final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int getBucketEntryCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkLargestBucket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int sizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long findValue(final int keyHashCode, final Bytes key, final long notFoundValue) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void putValue(final Bytes key, final int keyHashCode, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean putValue(final Bytes key, final int keyHashCode, final long oldValue, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addValue(final Bytes key, final int keyHashCode, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeNewEntry(final int hashCode, final long value, final Bytes key) {
        final long entryOffset = bucketData.limit();
        final int keySize = Math.toIntExact(key.length());
        final int entrySize = ProtoWriterTools.sizeOfTag(FIELD_BUCKETENTRY_HASHCODE, ProtoConstants.WIRE_TYPE_FIXED_32_BIT) + Integer.BYTES + ProtoWriterTools.sizeOfTag(FIELD_BUCKETENTRY_VALUE, ProtoConstants.WIRE_TYPE_FIXED_64_BIT) + Long.BYTES + ProtoWriterTools.sizeOfDelimited(FIELD_BUCKETENTRY_KEYBYTES, keySize);
        final int totalSize = ProtoWriterTools.sizeOfDelimited(FIELD_BUCKET_ENTRIES, entrySize);
        setSize(Math.toIntExact(entryOffset + totalSize), true);
        bucketData.position(entryOffset);
        ProtoWriterTools.writeDelimited(bucketData, FIELD_BUCKET_ENTRIES, entrySize, out -> {
            ProtoWriterTools.writeTag(out, FIELD_BUCKETENTRY_HASHCODE);
            out.writeInt(hashCode);
            ProtoWriterTools.writeTag(out, FIELD_BUCKETENTRY_VALUE);
            out.writeLong(value);
            ProtoWriterTools.writeDelimited(out, FIELD_BUCKETENTRY_KEYBYTES, keySize, t -> t.writeBytes(key));
        });
    }

    public void readFrom(final ReadableSequentialData in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int readBucketEntryHashCode(final ReadableSequentialData in) {
        while (in.hasRemaining()) {
            final int tag = in.readVarInt(false);
            final int fieldNum = tag >> TAG_FIELD_OFFSET;
            if (fieldNum == FIELD_BUCKETENTRY_HASHCODE.number()) {
                return in.readInt();
            } else if (fieldNum == FIELD_BUCKETENTRY_VALUE.number()) {
                in.readLong();
            } else if (fieldNum == FIELD_BUCKETENTRY_KEYBYTES.number()) {
                final int bytesSize = in.readVarInt(false);
                in.skip(bytesSize);
            } else {
                throw new IllegalArgumentException("Unknown bucket entry field: " + fieldNum);
            }
        }
        throw new IllegalArgumentException("No bucket entry hash code found");
    }

    public void writeTo(final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean sanitize(final int expectedIndex, final int expectedMaskBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Copies len {@link #bucketData} bytes from src offset to dst offset.
     *
     * <p>If src and dst offsets are equal, this method is a no-op. This method makes no
     * checks against the length and the offsets, assuming they are within bucket data
     * buffer limits.
     */
    private void copyBucketDataBytes(final long src, final long dst, final long len) {
        if (src == dst) {
            return;
        }
        final long limit = bucketData.limit();
        final long pos = bucketData.position();
        final BufferedData srcBuf = bucketData.slice(src, len);
        try {
            bucketData.position(dst);
            bucketData.limit(dst + len);
            bucketData.writeBytes(srcBuf);
        } finally {
            bucketData.limit(limit);
            bucketData.position(pos);
        }
    }

    // =================================================================================================================
    // Private API
    private FindResult findEntry(final int keyHashCode, final Bytes key) {
        bucketData.resetPosition();
        while (bucketData.hasRemaining()) {
            final long fieldOffset = bucketData.position();
            final int tag = bucketData.readVarInt(false);
            final int fieldNum = tag >> TAG_FIELD_OFFSET;
            if (fieldNum == FIELD_BUCKET_INDEX.number()) {
                bucketData.skip(Integer.BYTES);
            } else if (fieldNum == FIELD_BUCKET_ENTRIES.number()) {
                final int entrySize = bucketData.readVarInt(false);
                final long nextEntryOffset = bucketData.position() + entrySize;
                final long oldLimit = bucketData.limit();
                bucketData.limit(nextEntryOffset);
                try {
                    int entryHashCode = -1;
                    long entryValueOffset = -1;
                    long entryValue = 0;
                    long entryKeyBytesOffset = -1;
                    int entryKeyBytesSize = -1;
                    while (bucketData.hasRemaining()) {
                        final int entryTag = bucketData.readVarInt(false);
                        final int entryFieldNum = entryTag >> TAG_FIELD_OFFSET;
                        if (entryFieldNum == FIELD_BUCKETENTRY_HASHCODE.number()) {
                            entryHashCode = bucketData.readInt();
                            if (entryHashCode != keyHashCode) {
                                break;
                            }
                        } else if (entryFieldNum == FIELD_BUCKETENTRY_VALUE.number()) {
                            entryValueOffset = bucketData.position();
                            entryValue = bucketData.readLong();
                        } else if (entryFieldNum == FIELD_BUCKETENTRY_KEYBYTES.number()) {
                            entryKeyBytesSize = bucketData.readVarInt(false);
                            if (entryKeyBytesSize != key.length()) {
                                break;
                            }
                            entryKeyBytesOffset = bucketData.position();
                            bucketData.skip(entryKeyBytesSize);
                        } else {
                            throw new IllegalArgumentException("Unknown bucket entry field: " + entryFieldNum);
                        }
                    }
                    if ((entryHashCode == keyHashCode) && (entryKeyBytesSize == key.length())) {
                        if (entryValueOffset == -1) {
                            logger.warn(MERKLE_DB.getMarker(), "Broken bucket entry");
                        } else {
                            if (keyEquals(entryKeyBytesOffset, key)) {
                                return new FindResult(true, fieldOffset, Math.toIntExact(nextEntryOffset - fieldOffset), entryValueOffset, entryValue);
                            }
                        }
                    }
                } finally {
                    bucketData.limit(oldLimit);
                    bucketData.position(nextEntryOffset);
                }
            } else {
                throw new IllegalArgumentException("Unknown bucket field: " + fieldNum);
            }
        }
        return FindResult.NOT_FOUND;
    }

    private boolean keyEquals(final long pos, final Bytes key) {
        final int size = (int) key.length();
        for (int i = 0; i < size; i++) {
            if (bucketData.getByte(pos + i) != key.getByte(i)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Simple record for entry lookup results. If an entry is found, "found" is set to true,
     * "entryOffset" is the entry offset in bytes in the bucket buffer, entrySize is the size of entry in
     * bytes, and "entryValue" is the entry value. If no entity is found, "found" is false, "entryOffset"
     * and "entrySize" are -1, and "entryValue" is undefined.
     */
    private record FindResult(boolean found, long entryOffset, int entrySize, long entryValueOffset, long entryValue) {

        static FindResult NOT_FOUND = new FindResult(false, -1, -1, -1, -1);
    }
}
