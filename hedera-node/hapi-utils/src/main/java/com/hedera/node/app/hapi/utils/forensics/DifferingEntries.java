// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.forensics;

import static java.util.Objects.requireNonNull;
import com.hederahashgraph.api.proto.java.Transaction;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Wraps up to two record stream entries that e.g. had different
 * {@link com.hederahashgraph.api.proto.java.TransactionRecord}s;
 * or, in an even more extreme divergence, did not even have the
 * same {@link Transaction} or consensus time.
 *
 * <p>If only one entry is non-null, it implies the other stream
 * did not have a corresponding entry; e.g., the first stream had
 * 10 entries and the second only 9 entries.
 *
 * @param firstEntry the entry from the first stream that differed, if any
 * @param secondEntry the entry from the second stream that differed, if any
 * @param summary a more concise summary of the divergence, if available
 */
public record DifferingEntries(@Nullable RecordStreamEntry firstEntry, @Nullable RecordStreamEntry secondEntry, @Nullable String summary) {

    public enum FirstEncounteredDifference {

        FIRST_IS_MISSING, SECOND_IS_MISSING, CONSENSUS_TIME_MISMATCH, TRANSACTION_MISMATCH, TRANSACTION_RECORD_MISMATCH
    }

    public FirstEncounteredDifference firstEncounteredDifference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String involvedFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
