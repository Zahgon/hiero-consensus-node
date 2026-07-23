// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.tss;

import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.services.auxiliary.hints.HintsPartialSignatureTransactionBody;
import com.hedera.node.app.hints.impl.RsaContext;
import com.hedera.node.app.spi.AppContext;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.NetworkAdminConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Signature;

/**
 * Base class for submitting node transactions to the network within an application context using a given executor.
 */
public class TssSubmissions {

    private static final Logger log = LogManager.getLogger(TssSubmissions.class);

    private final Executor executor;

    private final AppContext appContext;

    private final BiConsumer<TransactionBody, String> onFailure = (body, reason) -> log.warn("Failed to submit {} ({})", body, reason);

    public TssSubmissions(@NonNull final Executor executor, @NonNull final AppContext appContext) {
        this.executor = requireNonNull(executor);
        this.appContext = requireNonNull(appContext);
    }

    protected CompletableFuture<Void> submitIfActive(@NonNull final Consumer<TransactionBody.Builder> spec, @NonNull final BiConsumer<TransactionBody, String> onFailure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Signature sign(@NonNull final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> submitRsaSignature(@NonNull final Bytes message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CompletableFuture<Void> submitRsaSignature(@NonNull final Bytes message, @NonNull final BiConsumer<TransactionBody, String> onFailure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
