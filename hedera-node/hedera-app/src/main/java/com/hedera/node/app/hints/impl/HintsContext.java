// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.SECONDS;
import static java.util.stream.Collectors.toMap;
import com.hedera.hapi.node.state.hints.HintsConstruction;
import com.hedera.hapi.node.state.hints.NodePartyId;
import com.hedera.hapi.services.auxiliary.hints.HintsPartialSignatureTransactionBody;
import com.hedera.node.app.hints.HintsLibrary;
import com.hedera.node.config.data.TssConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The hinTS context that can be used to request hinTS signatures using the latest
 * complete construction, if there is one. See {@link #setConstruction(HintsConstruction)}
 * for the ways the context can have a construction set.
 */
@Singleton
public class HintsContext {

    private static final Logger log = LogManager.getLogger(HintsContext.class);

    // For a quiesced network, a hinTS signature could in principle take an entire day to aggregate
    private static final Duration SIGNING_ATTEMPT_TIMEOUT = Duration.ofDays(1);

    public static final String INVALID_AGGREGATE_SIGNATURE_MESSAGE = "Aggregate hinTS signature was invalid";

    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

    private final HintsLibrary library;

    private final Supplier<Configuration> configProvider;

    private final HintsSigningMetrics signingMetrics;

    @Nullable
    private HintsConstruction construction;

    @Nullable
    private Map<Long, Integer> nodePartyIds;

    @Inject
    public HintsContext(@NonNull final HintsLibrary library, @NonNull final Supplier<Configuration> configProvider, @NonNull final HintsSigningMetrics signingMetrics) {
        this.library = requireNonNull(library);
        this.configProvider = requireNonNull(configProvider);
        this.signingMetrics = requireNonNull(signingMetrics);
    }

    public void setConstruction(@NonNull final HintsConstruction construction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes verificationKeyOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long constructionIdOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public HintsConstruction activeConstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean validate(final long nodeId, @Nullable final Bytes crs, @NonNull final HintsPartialSignatureTransactionBody body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockHashSigning newSigning(@NonNull final Bytes blockHash, @NonNull final Runnable onCompletion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the party assignments as a map of node IDs to party IDs.
     * @param nodePartyIds the party assignments
     * @return the map of node IDs to party IDs
     */
    private static Map<Long, Integer> asNodePartyIds(@NonNull final List<NodePartyId> nodePartyIds) {
        return nodePartyIds.stream().collect(toMap(NodePartyId::nodeId, NodePartyId::partyId));
    }

    /**
     * Throws an exception if the context is not ready.
     */
    private void throwIfNotReady() {
        if (!isReady()) {
            throw new IllegalStateException("Signing context not ready");
        }
    }

    /**
     * A signing process spawned from this context.
     */
    public non-sealed class Signing implements BlockHashSigning {

        private final long startNanos;

        private final long thresholdWeight;

        private final long thresholdDenominator;

        private final Bytes blockHash;

        private final Bytes aggregationKey;

        private final Bytes verificationKey;

        private final boolean validateSignature;

        private final Map<Long, Long> nodeWeights;

        private final Map<Long, Integer> partyIds;

        private final CompletableFuture<Bytes> future = new CompletableFuture<>();

        private final ConcurrentMap<Integer, Bytes> signatures = new ConcurrentHashMap<>();

        private final AtomicLong weightOfSignatures = new AtomicLong();

        private final AtomicBoolean completed = new AtomicBoolean();

        public Signing(@NonNull final Bytes blockHash, final long thresholdWeight, final long thresholdDenominator, @NonNull final Bytes aggregationKey, @NonNull final Map<Long, Integer> partyIds, @NonNull final Map<Long, Long> nodeWeights, @NonNull final Bytes verificationKey, @NonNull final Runnable onCompletion, final boolean validateSignature) {
            this.startNanos = System.nanoTime();
            this.thresholdWeight = thresholdWeight;
            this.validateSignature = validateSignature;
            this.thresholdDenominator = thresholdDenominator;
            requireNonNull(onCompletion);
            this.blockHash = requireNonNull(blockHash);
            this.aggregationKey = requireNonNull(aggregationKey);
            this.partyIds = requireNonNull(partyIds);
            this.nodeWeights = requireNonNull(nodeWeights);
            this.verificationKey = requireNonNull(verificationKey);
            executor.schedule(() -> {
                if (!future.isDone()) {
                    log.warn("Completing signing attempt on '{}' without obtaining a signature (had {} from parties {} for total weight {}/{} required)", blockHash, signatures.size(), signatures.keySet(), weightOfSignatures.get(), thresholdWeight);
                    signingMetrics.recordAttemptCompletedWithoutSignature();
                }
                onCompletion.run();
            }, SIGNING_ATTEMPT_TIMEOUT.getSeconds(), SECONDS);
        }

        public CompletableFuture<Bytes> future() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Bytes verificationKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void incorporateValid(@NonNull final Bytes crs, final long nodeId, @NonNull final Bytes signature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
