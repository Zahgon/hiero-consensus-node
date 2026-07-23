// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi;

import static com.hedera.hapi.node.base.ResponseCodeEnum.DUPLICATE_TRANSACTION;
import static com.hedera.hapi.util.HapiUtils.asTimestamp;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.TransactionID;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.spi.fees.FeeCharging;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.node.app.spi.signatures.SignatureVerifier;
import com.hedera.node.app.spi.throttle.ScheduleThrottle;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.lifecycle.Service;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import java.time.InstantSource;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Signature;

/**
 * Gives context to {@link Service} implementations on how the application workflows will do
 * shared functions like verifying signatures or computing the current instant.
 */
public interface AppContext {

    Logger log = LogManager.getLogger(AppContext.class);

    /**
     * The {@link Gossip} interface is used to submit transactions to the network.
     */
    interface Gossip {

        int NANOS_TO_SKIP_ON_DUPLICATE = 13;

        String DUPLICATE_TRANSACTION_REASON = "" + DUPLICATE_TRANSACTION;

        /**
         * A {@link Gossip} that throws an exception indicating it should never have been used; for example,
         * if the client code was running in a standalone mode.
         */
        Gossip UNAVAILABLE_GOSSIP = new Gossip() {

            @Override
            public void submit(@NonNull final TransactionBody body) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Signature sign(final byte[] ledgerId) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isAvailable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };

        default CompletableFuture<Void> submitFuture(@NonNull final AccountID selfId, @NonNull final Instant consensusNow, @NonNull final Duration validDuration, @NonNull final Consumer<TransactionBody.Builder> spec, @NonNull final Executor executor, final int timesToTry, final int distinctTxnIdsPerTry, @NonNull final Duration retryDelay, @NonNull final BiConsumer<TransactionBody, String> onFailure) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Attempts to submit the given transaction to the network.
         *
         * @param body the transaction to submit
         * @throws IllegalStateException    if node gossip is unavailable; the client should retry later
         * @throws IllegalArgumentException if body is invalid; so the client can retry immediately with a
         *                                  different transaction id if the exception's message is {@link ResponseCodeEnum#DUPLICATE_TRANSACTION}
         */
        void submit(@NonNull TransactionBody body);

        /**
         * Signs the given bytes with the node's RSA key and returns the signature.
         *
         * @param bytes the bytes to sign
         * @return the signature
         */
        Signature sign(byte[] bytes);

        /**
         * Whether node transactions can currently be submitted through gossip.
         */
        boolean isAvailable();
    }

    /**
     * The source of the current instant.
     *
     * @return the instant source
     */
    InstantSource instantSource();

    /**
     * The signature verifier the application workflows will use.
     *
     * @return the signature verifier
     */
    SignatureVerifier signatureVerifier();

    /**
     * The {@link Gossip} can be used to submit node transactions to the network when available.
     *
     * @return the gossip interface
     */
    Gossip gossip();

    /**
     * The active configuration of the application.
     * @return the configuration
     */
    Supplier<Configuration> configSupplier();

    /**
     * The supplier of the self node info.
     * @return the supplier
     */
    Supplier<NodeInfo> selfNodeInfoSupplier();

    /**
     * The supplier of (platform) metrics
     * @return the supplier
     */
    Supplier<Metrics> metricsSupplier();

    /**
     * The application's strategy for creating {@link ScheduleThrottle} instances.
     * @return the throttle factory
     */
    ScheduleThrottle.Factory throttleFactory();

    /**
     * Supplier of the application's strategy for charging fees.
     * @return the fee charging strategy
     */
    Supplier<FeeCharging> feeChargingSupplier();

    /**
     * The application's strategy for creating entity ids.
     * @return the entity id factory
     */
    EntityIdFactory idFactory();
}
