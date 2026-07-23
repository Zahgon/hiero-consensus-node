// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state.recordcache;

import static com.hedera.node.app.spi.records.RecordCache.isChild;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.transaction.TransactionReceipt;
import com.hedera.hapi.node.transaction.TransactionRecord;
import com.hedera.node.app.spi.records.RecordSource;
import com.hedera.node.app.state.SingleTransactionRecord;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.config.types.StreamMode;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.function.Consumer;

/**
 * A {@link RecordSource} that uses a list of precomputed {@link SingleTransactionRecord}s. Used exclusively when
 * {@link BlockStreamConfig#streamMode()} is {@link StreamMode#RECORDS} since in this case the
 * {@link SingleTransactionRecord} objects are already constructed for streaming.
 */
public record LegacyListRecordSource(@NonNull List<SingleTransactionRecord> precomputedRecords, @NonNull List<IdentifiedReceipt> identifiedReceipts) implements RecordSource {

    @Override
    @NonNull
    public List<SingleTransactionRecord> precomputedRecords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachTxnRecord(@NonNull final Consumer<TransactionRecord> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TransactionReceipt receiptOf(@NonNull final TransactionID txnId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TransactionReceipt> childReceiptsOf(@NonNull final TransactionID txnId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
