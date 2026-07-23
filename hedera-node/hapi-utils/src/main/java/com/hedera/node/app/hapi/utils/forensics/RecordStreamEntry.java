// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.forensics;

import static com.hedera.node.app.hapi.utils.CommonUtils.extractSignatureMap;
import static com.hedera.node.app.hapi.utils.CommonUtils.timestampToInstant;
import com.google.protobuf.InvalidProtocolBufferException;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.FileID;
import com.hedera.node.app.hapi.utils.CommonPbjConverters;
import com.hedera.services.stream.proto.RecordStreamItem;
import com.hederahashgraph.api.proto.java.HederaFunctionality;
import com.hederahashgraph.api.proto.java.ResponseCodeEnum;
import com.hederahashgraph.api.proto.java.ScheduleID;
import com.hederahashgraph.api.proto.java.SignatureMap;
import com.hederahashgraph.api.proto.java.Transaction;
import com.hederahashgraph.api.proto.java.TransactionBody;
import com.hederahashgraph.api.proto.java.TransactionID;
import com.hederahashgraph.api.proto.java.TransactionRecord;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;

/**
 * Represents a single {@code (Transaction, TransactionRecord)} entry from a record stream,
 * including the consensus time as a {@link Instant} for convenience.
 *
 * @param parts         the transaction parts
 * @param txnRecord     the resolved record the transaction
 * @param consensusTime the consensus time
 */
public record RecordStreamEntry(TransactionParts parts, TransactionRecord txnRecord, Instant consensusTime) implements Comparable<RecordStreamEntry> {

    @Override
    public int compareTo(@NonNull RecordStreamEntry that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RecordStreamEntry from(@NonNull final RecordStreamItem item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Transaction submittedTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SignatureMap submittedSignatureMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody body() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResponseCodeEnum finalStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AccountID createdAccountId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FileID createdFileId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScheduleID createdScheduleId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionID scheduledTransactionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HederaFunctionality function() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionRecord transactionRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant parentConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionID txnId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
