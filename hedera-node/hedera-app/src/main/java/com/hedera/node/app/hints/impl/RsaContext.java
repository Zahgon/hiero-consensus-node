// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hints.impl;

import static java.util.Objects.requireNonNull;
import static java.util.concurrent.TimeUnit.SECONDS;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;
import com.hedera.hapi.node.state.roster.NodeSignature;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterSignatures;
import com.hedera.hapi.services.auxiliary.hints.HintsPartialSignatureTransactionBody;
import com.hedera.node.config.data.TssConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.PublicKey;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongUnaryOperator;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.BytesSignatureVerifier;
import org.hiero.base.crypto.CryptographyException;
import org.hiero.base.crypto.SigningFactory;
import org.hiero.consensus.roster.RosterUtils;

/**
 * The RSA context that can be used to request signatures using the roster's gossip signing keys.
 */
@Singleton
public class RsaContext {

    private static final Logger log = LogManager.getLogger(RsaContext.class);

    public static final long CONSTRUCTION_ID = 0L;

    // For a quiesced network, a signature list could in principle take an entire day to assemble
    private static final Duration SIGNING_ATTEMPT_TIMEOUT = Duration.ofDays(1);

    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

    private final Supplier<Configuration> configProvider;

    private volatile Bytes rosterHash = Bytes.EMPTY;

    private volatile Map<Long, PublicKey> publicKeys = Map.of();

    private volatile Map<Long, Long> weights = Map.of();

    private final ThreadLocal<Map<Long, BytesSignatureVerifier>> verifiers = ThreadLocal.withInitial(HashMap::new);

    @Inject
    public RsaContext(@NonNull final Supplier<Configuration> configProvider) {
        this.configProvider = requireNonNull(configProvider);
    }

    public void initialize(@NonNull final Roster roster, @NonNull final LongUnaryOperator weightFn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean validate(final long nodeId, @NonNull final HintsPartialSignatureTransactionBody body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean validate(final long nodeId, @NonNull final Bytes message, @NonNull final Bytes signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BlockHashSigning newSigning(@NonNull final Bytes blockHash, @NonNull final Runnable onCompletion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long weightFor(@NonNull final LongUnaryOperator weightFn, final long nodeId) {
        final long weight = weightFn.applyAsLong(nodeId);
        if (weight < 0) {
            throw new IllegalArgumentException("Node " + nodeId + " has negative RSA signing weight " + weight);
        }
        return weight;
    }

    /**
     * A signing process spawned from this context.
     */
    public non-sealed class Signing implements BlockHashSigning {

        private final Bytes blockHash;

        private final Bytes rosterHash;

        private final long thresholdWeight;

        private final Map<Long, Long> nodeWeights;

        private final CompletableFuture<Bytes> future = new CompletableFuture<>();

        private final ConcurrentMap<Long, Bytes> signatures = new ConcurrentHashMap<>();

        private final AtomicLong weightOfSignatures = new AtomicLong();

        private final AtomicBoolean completed = new AtomicBoolean();

        public Signing(@NonNull final Bytes blockHash, @NonNull final Bytes rosterHash, final long thresholdWeight, @NonNull final Map<Long, Long> nodeWeights, @NonNull final Runnable onCompletion) {
            this.blockHash = requireNonNull(blockHash);
            this.rosterHash = requireNonNull(rosterHash);
            this.thresholdWeight = thresholdWeight;
            this.nodeWeights = requireNonNull(nodeWeights);
            requireNonNull(onCompletion);
            executor.schedule(() -> {
                if (!future.isDone()) {
                    log.warn("Completing RSA signing attempt on '{}' without obtaining a signature list (had {} from nodes {} for total weight {}/{} required)", blockHash, signatures.size(), signatures.keySet(), weightOfSignatures.get(), thresholdWeight);
                }
                onCompletion.run();
            }, SIGNING_ATTEMPT_TIMEOUT.getSeconds(), SECONDS);
        }

        public CompletableFuture<Bytes> future() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void incorporateValid(@NonNull final Bytes ignored, final long nodeId, @NonNull final Bytes signature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private RosterSignatures rosterSignatures() {
            final var nodeSignatures = signatures.entrySet().stream().sorted(Map.Entry.comparingByKey()).map(entry -> new NodeSignature(entry.getKey(), entry.getValue())).toList();
            return new RosterSignatures(rosterHash, nodeSignatures);
        }
    }
}
