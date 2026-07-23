// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.quiescence;

import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.node.app.workflows.prehandle.PreHandleResult;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Iterator;
import org.hiero.consensus.model.transaction.Transaction;

/**
 * Utility methods for the quiescence feature.
 */
public final class QuiescenceUtils {

    private QuiescenceUtils() {
        // Not to be instantiated
    }

    public static boolean isRelevantTransaction(@NonNull final TransactionBody body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRelevantTransaction(@NonNull final Transaction txn) throws BadMetadataException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long countRelevantTransactions(@NonNull final Iterator<Transaction> transactions) throws BadMetadataException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
