// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.files;

import static com.hedera.pbj.runtime.ProtoParserTools.TAG_FIELD_OFFSET;
import static com.swirlds.merkledb.files.DataFileCommon.FIELD_DATAFILE_ITEMS;
import static com.swirlds.merkledb.files.DataFileCommon.FIELD_DATAFILE_METADATA;
import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.swirlds.base.utility.ToStringBuilder;
import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Objects;

/**
 * Data file's metadata that is stored in the data file's header.
 *
 * @see DataFileWriter
 * @see DataFileReader
 */
public final class DataFileMetadata {

    // Data file metadata protobuf fields
    private static final FieldDefinition FIELD_INDEX = new FieldDefinition("index", FieldType.UINT32, false, true, false, 1);

    private static final FieldDefinition FIELD_CREATION_SECONDS = new FieldDefinition("creationDateSeconds", FieldType.UINT64, false, false, false, 2);

    private static final FieldDefinition FIELD_CREATION_NANOS = new FieldDefinition("creationDateNanos", FieldType.UINT32, false, false, false, 3);

    private static final FieldDefinition FIELD_ITEMS_COUNT = new FieldDefinition("itemsCount", FieldType.FIXED64, false, false, false, 4);

    private static final FieldDefinition FIELD_COMPACTION_LEVEL = new FieldDefinition("compactionLevel", FieldType.UINT32, false, true, false, 6);

    /**
     * Maximum level of compaction for storage files.
     */
    public static final int MAX_COMPACTION_LEVEL = 127;

    /**
     * The file index, in a data file collection
     */
    private final int index;

    /**
     * The creation date of this file
     */
    private final Instant creationDate;

    /**
     * The level of compaction this file has. See {@link DataFileCompactor}
     */
    private final byte compactionLevel;

    /**
     * Total number of items in this file
     */
    private final long itemsCount;

    /**
     * Create a new metadata with complete set of data
     *
     * @param index The file index, in a data file collection
     * @param creationDate The creation data of this file, this is critical as it is used when
     *     merging two files to know which files data is newer.
     * @param compactionLevel The level of compaction this file has. See {@link DataFileCompactor}
     * @param itemsCount Total number of items in this file.
     */
    public DataFileMetadata(final int index, final Instant creationDate, final int compactionLevel, final long itemsCount) {
        assert compactionLevel >= 0 && compactionLevel < MAX_COMPACTION_LEVEL;
        this.index = index;
        this.creationDate = creationDate;
        this.compactionLevel = (byte) compactionLevel;
        this.itemsCount = itemsCount;
    }

    public static DataFileMetadata readFromFile(Path file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <T extends WritableSequentialData> void writeTo(final T out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Write metadata fields to the file.
     */
    private <T extends WritableSequentialData> void writeFields(final T out) {
        if (getIndex() != 0) {
            ProtoWriterTools.writeTag(out, FIELD_INDEX);
            out.writeVarInt(getIndex(), false);
        }
        final Instant creationInstant = getCreationDate();
        ProtoWriterTools.writeTag(out, FIELD_CREATION_SECONDS);
        out.writeVarLong(creationInstant.getEpochSecond(), false);
        ProtoWriterTools.writeTag(out, FIELD_CREATION_NANOS);
        out.writeVarInt(creationInstant.getNano(), false);
        ProtoWriterTools.writeTag(out, FIELD_ITEMS_COUNT);
        out.writeLong(getItemsCount());
        if (getCompactionLevel() != 0) {
            ProtoWriterTools.writeTag(out, FIELD_COMPACTION_LEVEL);
            out.writeVarInt(compactionLevel, false);
        }
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getCreationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getItemsCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // For testing purposes
    int metadataSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int calculateFieldsSizeInBytes() {
        int size = 0;
        if (index != 0) {
            size += ProtoWriterTools.sizeOfTag(FIELD_INDEX, ProtoConstants.WIRE_TYPE_VARINT_OR_ZIGZAG);
            size += ProtoWriterTools.sizeOfVarInt32(index);
        }
        size += ProtoWriterTools.sizeOfTag(FIELD_CREATION_SECONDS, ProtoConstants.WIRE_TYPE_VARINT_OR_ZIGZAG);
        size += ProtoWriterTools.sizeOfVarInt64(creationDate.getEpochSecond());
        size += ProtoWriterTools.sizeOfTag(FIELD_CREATION_NANOS, ProtoConstants.WIRE_TYPE_VARINT_OR_ZIGZAG);
        size += ProtoWriterTools.sizeOfVarInt64(creationDate.getNano());
        size += ProtoWriterTools.sizeOfTag(FIELD_ITEMS_COUNT, ProtoConstants.WIRE_TYPE_FIXED_64_BIT);
        size += Long.BYTES;
        if (compactionLevel != 0) {
            size += ProtoWriterTools.sizeOfTag(FIELD_COMPACTION_LEVEL, ProtoConstants.WIRE_TYPE_VARINT_OR_ZIGZAG);
            size += ProtoWriterTools.sizeOfVarInt32(compactionLevel);
        }
        return size;
    }

    public int getCompactionLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
