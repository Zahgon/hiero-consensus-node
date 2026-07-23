// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.standalone;

import static com.hedera.node.app.spi.AppContext.Gossip.UNAVAILABLE_GOSSIP;
import static com.hedera.node.app.throttle.ThrottleAccumulator.ThrottleType.NOOP_THROTTLE;
import static com.hedera.node.app.workflows.standalone.impl.NoopVerificationStrategies.NOOP_VERIFICATION_STRATEGIES;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.node.app.config.BootstrapConfigProviderImpl;
import com.hedera.node.app.config.ConfigProviderImpl;
import com.hedera.node.app.hints.impl.HintsLibraryImpl;
import com.hedera.node.app.hints.impl.HintsServiceImpl;
import com.hedera.node.app.history.impl.HistoryLibraryImpl;
import com.hedera.node.app.history.impl.HistoryServiceImpl;
import com.hedera.node.app.info.NodeInfoImpl;
import com.hedera.node.app.records.impl.producers.formats.SelfNodeAccountIdManagerImpl;
import com.hedera.node.app.service.addressbook.impl.AddressBookServiceImpl;
import com.hedera.node.app.service.consensus.impl.ConsensusServiceImpl;
import com.hedera.node.app.service.contract.impl.ContractServiceImpl;
import com.hedera.node.app.service.contract.impl.exec.ActionSidecarContentTracer;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.file.impl.FileServiceImpl;
import com.hedera.node.app.service.networkadmin.impl.NetworkServiceImpl;
import com.hedera.node.app.service.schedule.impl.ScheduleServiceImpl;
import com.hedera.node.app.service.token.impl.TokenServiceImpl;
import com.hedera.node.app.service.util.impl.UtilServiceImpl;
import com.hedera.node.app.services.AppContextImpl;
import com.hedera.node.app.signature.AppSignatureVerifier;
import com.hedera.node.app.signature.impl.SignatureExpanderImpl;
import com.hedera.node.app.signature.impl.SignatureVerifierImpl;
import com.hedera.node.app.state.recordcache.LegacyListRecordSource;
import com.hedera.node.app.throttle.AppScheduleThrottleFactory;
import com.hedera.node.app.throttle.ThrottleAccumulator;
import com.hedera.node.app.workflows.standalone.impl.StandaloneNetworkInfo;
import com.hedera.node.config.data.BlockStreamConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.types.StreamMode;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.InstantSource;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.hiero.consensus.metrics.noop.NoOpMetrics;
import org.hyperledger.besu.evm.operation.Operation;

/**
 * A factory for creating {@link TransactionExecutor} instances.
 */
public enum TransactionExecutors {

    TRANSACTION_EXECUTORS;

    /**
     * Prefer overriding {@code hedera.nodeTransaction.maxBytes} instead.
     */
    @Deprecated(since = "0.61")
    public static final String MAX_SIGNED_TXN_SIZE_PROPERTY = "executor.maxSignedTxnSize";

    public static final String DISABLE_THROTTLES_PROPERTY = "executor.disableThrottles";

    /**
     * A strategy to bind and retrieve {@link ActionSidecarContentTracer} scoped to a thread.
     */
    public interface TracerBinding extends Supplier<List<ActionSidecarContentTracer>> {

        void runWhere(@NonNull List<ActionSidecarContentTracer> tracers, @NonNull Runnable runnable);
    }

    /**
     * The properties to use when creating a new {@link TransactionExecutor}.
     * @param state the {@link State} to use
     * @param appProperties the properties to use
     * @param customTracerBinding the custom tracer binding to use
     * @param customOps the custom operations to use
     */
    public record Properties(@NonNull State state, @NonNull Map<String, String> appProperties, @Nullable TracerBinding customTracerBinding, @NonNull Set<Operation> customOps, @NonNull SemanticVersion softwareVersionFactory) {

        public static Builder newBuilder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builder for {@link Properties}.
         */
        public static class Builder {

            private State state;

            private TracerBinding customTracerBinding;

            private final Map<String, String> appProperties = new HashMap<>();

            private final Set<Operation> customOps = new HashSet<>();

            private SemanticVersion softwareVersionFactory;

            public Builder state(@NonNull final State state) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder appProperty(@NonNull final String key, @NonNull final String value) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder appProperties(@NonNull final Map<String, String> properties) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder customTracerBinding(@Nullable final TracerBinding customTracerBinding) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder customOps(@NonNull final Set<? extends Operation> customOps) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder addCustomOp(@NonNull final Operation customOp) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder softwareVersionFactory(@NonNull final SemanticVersion softwareVersionFactory) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Properties build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    public TransactionExecutor newExecutor(@NonNull final Properties properties, @NonNull final EntityIdFactory entityIdFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new {@link TransactionExecutor}.
     * @param state the {@link State} to use
     * @param properties the properties to use
     * @param customTracerBinding the custom tracer binding to use
     * @param customOps the custom operations to use
     * @return a new {@link TransactionExecutor}
     */
    private TransactionExecutor newExecutor(@NonNull final State state, @NonNull final Map<String, String> properties, @Nullable final TracerBinding customTracerBinding, @NonNull final Set<Operation> customOps, @NonNull final EntityIdFactory entityIdFactory) {
        final var tracerBinding = customTracerBinding != null ? customTracerBinding : DefaultTracerBinding.DEFAULT_TRACER_BINDING;
        final var executor = newExecutorComponent(state, properties, tracerBinding, customOps, entityIdFactory);
        executor.stateNetworkInfo().initFrom(state);
        executor.initializer().initialize(state, StreamMode.BOTH);
        final var exchangeRateManager = executor.exchangeRateManager();
        return (transactionBody, consensusNow, tracers) -> {
            final var dispatch = executor.standaloneDispatchFactory().newDispatch(state, transactionBody, consensusNow);
            tracerBinding.runWhere(List.of(tracers), () -> executor.dispatchProcessor().processDispatch(dispatch));
            final var recordSource = dispatch.stack().buildHandleOutput(consensusNow, exchangeRateManager.exchangeRates()).recordSourceOrThrow();
            return ((LegacyListRecordSource) recordSource).precomputedRecords();
        };
    }

    public ExecutorComponent newExecutorComponent(@NonNull final State state, @NonNull Map<String, String> properties, @NonNull final TracerBinding tracerBinding, @NonNull final Set<Operation> customOps, @NonNull final EntityIdFactory entityIdFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The default {@link TracerBinding} implementation that uses a {@link ThreadLocal}.
     */
    private enum DefaultTracerBinding implements TracerBinding {

        DEFAULT_TRACER_BINDING;

        private static final ThreadLocal<List<ActionSidecarContentTracer>> TRACERS = ThreadLocal.withInitial(List::of);

        @Override
        public void runWhere(@NonNull final List<ActionSidecarContentTracer> tracers, @NonNull final Runnable runnable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<ActionSidecarContentTracer> get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Metrics NO_OP_METRICS = new NoOpMetrics();
}
