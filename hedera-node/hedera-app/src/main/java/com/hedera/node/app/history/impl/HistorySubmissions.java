// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.history.HistoryProof;
import com.hedera.hapi.node.state.history.HistoryProofVote;
import com.hedera.hapi.node.state.history.WrapsPhase;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.services.auxiliary.history.HistoryProofKeyPublicationTransactionBody;
import com.hedera.hapi.services.auxiliary.history.HistoryProofVoteTransactionBody;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.app.tss.TssSubmissions;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Singleton
public class HistorySubmissions extends TssSubmissions {

    private static final Logger logger = LogManager.getLogger(HistorySubmissions.class);

    private final BiConsumer<TransactionBody, String> onFailure = (body, reason) -> logger.warn("Failed to submit {} ({})", body, reason);

    @Inject
    public HistorySubmissions(@NonNull final Executor executor, @NonNull final AppContext appContext) {
        super(executor, appContext);
    }

    public CompletableFuture<Void> submitProofKeyPublication(@NonNull final Bytes proofKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitWrapsSigningMessage(@NonNull final WrapsPhase phase, @NonNull final Bytes message, final long constructionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitExplicitProofVote(final long constructionId, @NonNull final HistoryProof proof) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitCongruentProofVote(final long constructionId, final long congruentNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
