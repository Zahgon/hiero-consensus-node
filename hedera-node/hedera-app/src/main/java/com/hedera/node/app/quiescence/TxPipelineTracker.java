// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.quiescence;

import static com.hedera.node.app.quiescence.QuiescenceUtils.isRelevantTransaction;
import static java.util.Objects.requireNonNull;
import com.hedera.node.app.workflows.prehandle.PreHandleResult;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.hiero.consensus.model.transaction.Transaction;

@Singleton
public class TxPipelineTracker {

    /**
     * Cheap, highly ephemeral count of this node's txs going through ingest checks but not yet submitted to network.
     */
    private final AtomicInteger preFlightCount = new AtomicInteger();

    /**
     * Count of all txs (user + node) that this node has submitted, but not seen in either a stale or pre-handled event.
     */
    private final AtomicInteger inFlightCount = new AtomicInteger();

    @Inject
    public TxPipelineTracker() {
        // Dagger2
    }

    public int estimateTxPipelineCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incrementPreFlight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void decrementPreFlight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incrementInFlight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void countLanded(@NonNull final Iterator<Transaction> iter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
