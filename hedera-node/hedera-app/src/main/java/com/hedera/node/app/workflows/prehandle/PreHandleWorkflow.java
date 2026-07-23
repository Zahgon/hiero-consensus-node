// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.prehandle;

import static com.hedera.node.app.workflows.prehandle.PreHandleResult.Status.SO_FAR_SO_GOOD;
import static com.hedera.node.app.workflows.prehandle.PreHandleWorkflowImpl.isAtomicBatch;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.transaction.SignedTransaction;
import com.hedera.hapi.platform.event.StateSignatureTransaction;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.workflows.InnerTransaction;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.model.event.Event;
import org.hiero.consensus.model.transaction.ConsensusTransaction;
import org.hiero.consensus.model.transaction.Transaction;

/**
 * A workflow to pre-handle transactions.
 */
public interface PreHandleWorkflow {

    Logger log = LogManager.getLogger(PreHandleWorkflow.class);

    /**
     * Invoked if the pre-handle workflow "short circuits" when finding an event transaction that either,
     * <ol>
     *     <Li>Is a platform-managed {@link StateSignatureTransaction}; or,</Li>
     *     <Li>Was created by a node no longer in the roster (so encountered on PCES replay).</li>
     * </ol>
     * Receives the {@link StateSignatureTransaction} as first argument when applicable, null first argument otherwise.
     */
    interface ShortCircuitCallback {

        void onShortCircuit(@Nullable StateSignatureTransaction stateSignatureTx, @NonNull Bytes serializedSignedTx);
    }

    /**
     * Starts the pre-handle transaction workflow of the {@link Event}
     *
     * @param readableStoreFactory the {@link ReadableStoreFactory} that is used for looking up stores
     * @param creatorInfo if still known, the {@link AccountID} of the node that created these transactions
     * @param transactions an {@link Stream} over all transactions to pre-handle
     * @param shortCircuitCallback A callback to be called when encountering any short-circuiting
     * transaction type
     * @throws NullPointerException if one of the arguments is {@code null}
     */
    void preHandle(@NonNull ReadableStoreFactory readableStoreFactory, @Nullable NodeInfo creatorInfo, @NonNull Stream<Transaction> transactions, @NonNull ShortCircuitCallback shortCircuitCallback);

    /**
     * Starts the pre-handle transaction workflow for a single transaction.
     *
     * <p>If this method is called directly, pre-handle is done on the current thread.
     *
     * @param creatorInfo The {@link AccountID} of the node that created these transactions
     * @param storeFactory The {@link ReadableStoreFactory} based on the current state
     * @param accountStore The {@link ReadableAccountStore} based on the current state
     * @param serializedSignedTx The {@link Transaction} to pre-handle
     * @param maybeReusableResult The result of a previous call to the same method that may,
     * @param shortCircuitCallback A callback to be called when encountering any short-circuiting
     * transaction type
     * @param innerTransaction Whether the transaction is an inner transaction
     * @return The {@link PreHandleResult} of running pre-handle
     */
    @NonNull
    PreHandleResult preHandleTransaction(@Nullable NodeInfo creatorInfo, @NonNull ReadableStoreFactory storeFactory, @NonNull ReadableAccountStore accountStore, @NonNull Bytes serializedSignedTx, @Nullable PreHandleResult maybeReusableResult, @NonNull ShortCircuitCallback shortCircuitCallback, @NonNull InnerTransaction innerTransaction);

    default PreHandleResult preHandleAllTransactions(@Nullable NodeInfo creatorInfo, @NonNull ReadableStoreFactory storeFactory, @NonNull ReadableAccountStore accountStore, @NonNull Bytes serializedSignedTx, @Nullable PreHandleResult maybeReusableResult, @NonNull ShortCircuitCallback shortCircuitCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default PreHandleResult getCurrentPreHandleResult(@Nullable final NodeInfo creator, @NonNull final ConsensusTransaction platformTxn, @NonNull final ReadableStoreFactory storeFactory, @NonNull final ShortCircuitCallback shortCircuitCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
