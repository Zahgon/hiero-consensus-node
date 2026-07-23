// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli.utility;

import com.hedera.hapi.platform.event.StateSignatureTransaction;
import com.swirlds.platform.builder.ExecutionLayer;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.List;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.model.transaction.TimestampedTransaction;

/**
 * A no-op implementation of the {@link ExecutionLayer} interface.
 * This class is used when no execution layer is needed, such as in CLI applications.
 */
public class NoOpExecutionLayer implements ExecutionLayer {

    @Override
    public void submitStateSignature(@NonNull final StateSignatureTransaction transaction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void newPlatformStatus(@NonNull final PlatformStatus platformStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<TimestampedTransaction> getTransactionsForEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasBufferedSignatureTransactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reportUnhealthyDuration(@NonNull final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
