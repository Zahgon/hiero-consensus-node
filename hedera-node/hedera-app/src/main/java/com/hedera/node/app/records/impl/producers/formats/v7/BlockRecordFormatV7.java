// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.impl.producers.formats.v7;

import static com.hedera.hapi.streams.schema.RecordStreamFileSchema.RECORD_STREAM_ITEMS;
import static com.hedera.hapi.streams.schema.RecordStreamFileSchema.START_OBJECT_RUNNING_HASH;
import static com.hedera.pbj.runtime.ProtoWriterTools.writeMessage;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.base.Transaction;
import com.hedera.hapi.node.transaction.TransactionRecord;
import com.hedera.hapi.streams.HashObject;
import com.hedera.hapi.streams.TransactionSidecarRecord;
import com.hedera.node.app.records.impl.producers.BlockRecordFormat;
import com.hedera.node.app.records.impl.producers.SerializedSingleTransactionRecord;
import com.hedera.node.app.state.SingleTransactionRecord;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import org.hiero.base.crypto.DigestType;

/**
 * This is a prototype for a RecordFileWriter for a cleaned up version of V6 format, going to true protobuf and
 * no SelfSerializable formatting.
 * <p>
 * It is only here so that the APIs further up can be designed in a way that is compatible with the new format.
 */
public final class BlockRecordFormatV7 implements BlockRecordFormat {

    /**
     * The version of this format
     */
    public static final int VERSION_7 = 7;

    public static final BlockRecordFormat INSTANCE = new BlockRecordFormatV7();

    /**
     * True once the first item has been created
     * TODO remove this, find another way. Because this is not a singleton format it can not have state, so
     *      file writer or StreamFileProducer will need to maintain state.
     */
    private boolean hasFirstItemBeenSerializedYet = false;

    private BlockRecordFormatV7() {
        // Prohibit instantiation
    }

    @Override
    public SerializedSingleTransactionRecord serialize(@NonNull final SingleTransactionRecord singleTransactionRecord, final long blockNumber, @NonNull final SemanticVersion hapiVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes computeNewRunningHash(@NonNull final Bytes startRunningHash, @NonNull final List<SerializedSingleTransactionRecord> serializedItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeHeader(@NonNull final WritableStreamingData outputStream, @NonNull final SemanticVersion hapiProtoVersion, @NonNull final HashObject startObjectRunningHash) {
        try {
            // Write the record file version int first to start of file
            outputStream.writeInt(VERSION_7);
            // [2] - start_object_running_hash
            writeMessage(outputStream, START_OBJECT_RUNNING_HASH, startObjectRunningHash, com.hedera.hapi.streams.HashObject.PROTOBUF);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Write a {@link SerializedSingleTransactionRecord}.
     *
     * @param outputStream the output stream to write to
     * @param item the item to extract/convert
     */
    private void writeRecordStreamItem(@NonNull final WritableStreamingData outputStream, @NonNull final SerializedSingleTransactionRecord item) {
        final Bytes itemBytes = item.protobufSerializedRecordStreamItem();
        // [3] - record_stream_items
        // FUTURE can change once https://github.com/hashgraph/pbj/issues/44 is fixed to:
        // ProtoWriterTools.writeTag(outputStream, RECORD_STREAM_ITEMS, ProtoConstants.WIRE_TYPE_DELIMITED);
        outputStream.writeVarInt((RECORD_STREAM_ITEMS.number() << TAG_TYPE_BITS) | WIRE_TYPE_DELIMITED, false);
        outputStream.writeVarInt((int) itemBytes.length(), false);
        outputStream.writeBytes(itemBytes);
    }

    // =================================================================================================================
    /**
     * Temporary fake record stream item format for V7
     */
    public record RecordStreamItemV7(@Nullable Transaction transaction, @Nullable TransactionRecord transactionRecord, @Nullable Bytes hashOfSidecarItems, @Nullable SemanticVersion hapiVersion, long blockNumber, int recordFileVersion) {

        /**
         * Protobuf codec for reading and writing in protobuf format
         */
        public static final Codec<RecordStreamItemV7> PROTOBUF = new RecordStreamItemV7ProtoCodec();
    }

    public static final class RecordStreamItemV7ProtoCodec implements Codec<RecordStreamItemV7> {

        private static final RecordStreamItemV7 DEFAULT_VALUE = new RecordStreamItemV7(null, null, null, null, 0, 0);

        @Override
        public RecordStreamItemV7 getDefaultInstance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public RecordStreamItemV7 parse(@NonNull final ReadableSequentialData readableSequentialData, final boolean strictMode, final boolean parseUnknownFields, final int maxDepth, final int maxSize) throws ParseException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public RecordStreamItemV7 parse(@NonNull final ReadableSequentialData input, final boolean strictMode, final int maxDepth) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void write(@NonNull RecordStreamItemV7 item, @NonNull WritableSequentialData output) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int measure(@NonNull ReadableSequentialData input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int measureRecord(RecordStreamItemV7 item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean fastEquals(@NonNull RecordStreamItemV7 item, @NonNull ReadableSequentialData input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
