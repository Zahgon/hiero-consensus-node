// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.hints.PreprocessedKeys;
import com.hedera.hapi.node.state.hints.PreprocessingVote;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.services.auxiliary.hints.CrsPublicationTransactionBody;
import com.hedera.hapi.services.auxiliary.hints.HintsKeyPublicationTransactionBody;
import com.hedera.hapi.services.auxiliary.hints.HintsPartialSignatureTransactionBody;
import com.hedera.hapi.services.auxiliary.hints.HintsPreprocessingVoteTransactionBody;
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
public class HintsSubmissions extends TssSubmissions {

    private static final Logger logger = LogManager.getLogger(HintsSubmissions.class);

    private final HintsContext context;

    private final HintsKeyAccessor keyAccessor;

    private final BiConsumer<TransactionBody, String> onFailure = (body, reason) -> logger.warn("Failed to submit {} ({})", body, reason);

    @Inject
    public HintsSubmissions(@NonNull final Executor executor, @NonNull final AppContext appContext, @NonNull final HintsKeyAccessor keyAccessor, @NonNull final HintsContext context) {
        super(executor, appContext);
        this.keyAccessor = requireNonNull(keyAccessor);
        this.context = requireNonNull(context);
    }

    public CompletableFuture<Void> submitHintsKey(final int partyId, final int numParties, @NonNull final Bytes hintsKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitCrsUpdate(@NonNull final Bytes crs, @NonNull final Bytes proof) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitHintsVote(final long constructionId, final long congruentNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitHintsVote(final long constructionId, @NonNull final PreprocessedKeys preprocessedKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitPartialSignature(@NonNull final Bytes message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitRsaSignature(@NonNull final Bytes message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
