// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.metrics;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL;
import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.HederaFunctionality.ETHEREUM_TRANSACTION;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toMap;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethod.Category;
import com.hedera.node.app.service.contract.impl.exec.utils.SystemContractMethodRegistry;
import com.hedera.node.config.data.ContractsConfig;
import com.swirlds.metrics.api.*;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.inject.Inject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.metrics.platform.prometheus.NameConverter;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.frame.MessageFrame.State;

/**
 * Metrics collection management for Smart Contracts service
 *
 * Includes:
 * * Rejected transactions counters: Transactions which failed `pureCheck` for one reason or another
 */
public class ContractMetrics {

    private static final Logger log = LogManager.getLogger(ContractMetrics.class);

    private final Metrics metrics;

    private final Supplier<ContractsConfig> contractsConfigSupplier;

    private boolean p1MetricsEnabled;

    private boolean p2MetricsEnabled;

    private final SystemContractMethodRegistry systemContractMethodRegistry;

    private CountAccumulateAverageMetricTriplet transactionDuration;

    private CountAccumulateAverageMetricTriplet successfulTransactionDuration;

    private CountAccumulateAverageMetricTriplet failedTransactionDuration;

    private CountAccumulateAverageMetricTriplet transactionGasUsed;

    private LongGauge gasPrice;

    private final OpsDurationMetrics opsDurationMetrics;

    // Counters that are the P1 metrics
    private final ConcurrentHashMap<HederaFunctionality, Counter> rejectedTxsCounters = new ConcurrentHashMap<>();

    private final ConcurrentHashMap<HederaFunctionality, Counter> rejectedTxsLackingIntrinsicGas = new ConcurrentHashMap<>();

    private Counter rejectedEthType3Counter;

    private enum MethodMetricType {

        TOTAL(0, "total"), FAILED(1, "failed");

        public final int index;

        public final String name;

        MethodMetricType(final int index, @NonNull final String name) {
            this.index = index;
            this.name = name;
        }

        @NonNull
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public record TransactionProcessingSummary(long durationNanos, long opsDurationUnitsConsumed, long gasUsed, OptionalLong gasPrice, boolean success) {
    }

    // Counters that are the P2 metrics, and maps that take `SystemContractMethods` into the specific counters
    // Counters for SystemContract usage (i.e., calls to HAS, HSS, HTS)
    private final Map<SystemContractMethod.SystemContract, Counter[]> systemContractMethodCounters = new ConcurrentHashMap<>();

    // Counters for DIRECT vs PROXY usage
    private final Map<SystemContractMethod.CallVia, Counter[]> systemContractMethodCountersVia = new ConcurrentHashMap<>();

    // Counters for ERC-20 and ERC-721 usage (there's overlap as some methods are defined in _both_), plus the map
    // that takes a `SystemContract` to the ERC types (if any)
    private final Map<SystemContractMethod, EnumSet<SystemContractMethod.Category>> systemContractMethodErcMembers = new ConcurrentHashMap<>();

    private final Map<SystemContractMethod.Category, Counter[]> systemContractERCTypeCounters = new ConcurrentHashMap<>();

    // Counters for the "method groups" (e.g., transfers vs creates vs burns etc), plus the map that takes a
    // `SystemContract` to the method group(s) it is part of
    private final Map<SystemContractMethod, EnumSet<SystemContractMethod.Category>> systemContractMethodGroupMembers = new ConcurrentHashMap<>();

    private final Map<SystemContractMethod.Category, Counter[]> systemContractMethodGroupCounters = new ConcurrentHashMap<>();

    private static final Map<HederaFunctionality, String> POSSIBLE_FAILING_TX_TYPES = Map.of(CONTRACT_CALL, "contractCallTx", CONTRACT_CREATE, "contractCreateTx", ETHEREUM_TRANSACTION, "ethereumTx");

    // String templates and other stringish things used to create metrics' names and descriptions
    static final String METRIC_CATEGORY = "app";

    static final String METRIC_SERVICE = "SmartContractService";

    private static final String METRIC_TXN_UNIT = "txs";

    // Templates:  %1$s - HederaFunctionality name
    //             %2$s - METRIC_SERVICE
    //             %3$s - short specific metric description
    private static final String REJECTED_NAME_TEMPLATE = "%2$s:Rejected_%1$s_total";

    private static final String REJECTED_DESCR_TEMPLATE = "submitted %1$s %3$s rejected by pureChecks";

    private static final String REJECTED_TXN_SHORT_DESCR = "txns";

    private static final String REJECTED_TYPE3_SHORT_DESCR = "Ethereum Type 3 txns";

    private static final String REJECTED_FOR_GAS_SHORT_DESCR = "txns with not even intrinsic gas";

    private static final String REJECTED_TYPE3_FUNCTIONALITY = "ethType3BlobTransaction";

    // The `SystemContractMethod.Category` enum has "categories" for both ERC-20/ERC-721, and method groups:
    // These maps distinguish them
    private static final EnumSet<SystemContractMethod.Category> ERC_TYPES = EnumSet.of(Category.ERC20, Category.ERC721);

    private static final EnumSet<SystemContractMethod.Category> METHOD_GROUPS = EnumSet.complementOf(ERC_TYPES);

    //             %1$s - metric name (system contract name or method category (group))
    //             %2$s = METRIC_SERVICE
    //             %3$s - METHOD_METRIC_TYPE
    //             %4%s - clarification
    private static final String METHOD_METRIC_NAME_TEMPLATE = "%2$s:SystemContractMethodCall_%1$s_%3$s";

    private static final String METHOD_METRIC_DESCR_TEMPLATE = "system contract method %1$s %3$s %4$s";

    @Inject
    public ContractMetrics(@NonNull final Metrics metrics, @NonNull final Supplier<ContractsConfig> contractsConfigSupplier, @NonNull final SystemContractMethodRegistry systemContractMethodRegistry) {
        this.metrics = requireNonNull(metrics, "metrics (from platform via ServicesMain/Hedera must not be null");
        this.contractsConfigSupplier = requireNonNull(contractsConfigSupplier, "contracts configuration supplier must not be null");
        this.systemContractMethodRegistry = requireNonNull(systemContractMethodRegistry, "systemContractMethodRegistry must not be null");
        this.opsDurationMetrics = new OpsDurationMetrics(metrics);
    }

    // --------------------
    // Creating the metrics
    public void createContractPrimaryMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private Counter makeCounter(@NonNull final MethodMetricType metricType, @NonNull final String name, @NonNull final String clarification) {
        final var metricName = toMethodMetricName(name, metricType);
        final var descr = toMethodMetricDescr(name, metricType, clarification);
        final var config = new Counter.Config(METRIC_CATEGORY, metricName).withDescription(descr).withUnit(METRIC_TXN_UNIT);
        return newCounter(metrics, config);
    }

    @NonNull
    private Counter[] makeCounterPair(@NonNull final String name, @NonNull final String clarification) {
        final var metricPair = new Counter[2];
        metricPair[MethodMetricType.TOTAL.index] = makeCounter(MethodMetricType.TOTAL, name, clarification);
        metricPair[MethodMetricType.FAILED.index] = makeCounter(MethodMetricType.FAILED, name, clarification);
        return metricPair;
    }

    public void createContractSecondaryMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------
    // P1 metrics:  `pureCheck` failures
    public void incrementRejectedTx(@NonNull final HederaFunctionality txKind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bumpRejectedTx(@NonNull final HederaFunctionality txKind, final long bumpBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incrementRejectedForGasTx(@NonNull final HederaFunctionality txKind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bumpRejectedForGasTx(@NonNull final HederaFunctionality txKind, final long bumpBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incrementRejectedType3EthTx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bumpRejectedType3EthTx(final long bumpBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------
    // P2 metrics: System contract per-method counts
    enum MethodResult {

        SUCCESS, FAILURE;

        @NonNull
        public static MethodResult from(@NonNull final MessageFrame.State state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void incrementSystemMethodCall(@NonNull SystemContractMethod systemContractMethod, @NonNull final MessageFrame.State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final ConcurrentHashMap<SystemContractMethod, SystemContractMethod> methodsThatHaveCallsWithNullMethod = new ConcurrentHashMap<>(50);

    public void logWarnMissingSystemContractMethodOnCall(@NonNull final SystemContractMethod systemContractMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordProcessedTransaction(final TransactionProcessingSummary summary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpsDurationMetrics opsDurationMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------
    // Unit test helpers
    @VisibleForTesting
    @NonNull
    public Set<Counter> getAllP1Counters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public Set<Counter> getAllP2Counters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public Set<Counter> getAllCounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public Map<String, Long> getAllP1CounterValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public Map<String, Long> getAllCounterValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public List<String> getAllP1CounterNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public List<String> getAllCounterNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public List<String> getAllCounterDescriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public String allCountersToString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @NonNull
    public String allCountersAsTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public long getProcessedTransactionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------
    // Helpers for making metrics' names
    @NonNull
    private Counter newCounter(@NonNull final Metrics metrics, @NonNull final Counter.Config config) {
        return metrics.getOrCreate(config);
    }

    @NonNull
    private static String toRejectedName(@NonNull final HederaFunctionality functionality, @NonNull final String shortDescription) {
        return toRejectedName(POSSIBLE_FAILING_TX_TYPES.get(functionality), shortDescription);
    }

    @NonNull
    private static String toRejectedName(@NonNull final String functionality, @NonNull final String shortDescription) {
        return toString(REJECTED_NAME_TEMPLATE, functionality, shortDescription);
    }

    @NonNull
    private static String toRejectedDescr(@NonNull final HederaFunctionality functionality, @NonNull final String shortDescription) {
        return toString(REJECTED_DESCR_TEMPLATE, POSSIBLE_FAILING_TX_TYPES.get(functionality), shortDescription);
    }

    @NonNull
    private static String toRejectedDescr(@NonNull final String functionality, @NonNull final String shortDescription) {
        return toString(REJECTED_DESCR_TEMPLATE, functionality, shortDescription);
    }

    @NonNull
    private static String toMethodMetricName(@NonNull final String name, @NonNull final MethodMetricType type) {
        return toString(METHOD_METRIC_NAME_TEMPLATE, name, type, "");
    }

    @NonNull
    private static String toMethodMetricDescr(@NonNull final String name, @NonNull final MethodMetricType type, @NonNull final String clarification) {
        return toString(METHOD_METRIC_DESCR_TEMPLATE, name, type, clarification);
    }

    @NonNull
    private static String toString(@NonNull final String template, @NonNull final String functionality, @NonNull final String shortDescription) {
        final var possiblyUnacceptableName = template.formatted(functionality, METRIC_SERVICE, shortDescription);
        final var definitelyAcceptableName = NameConverter.fix(possiblyUnacceptableName);
        return definitelyAcceptableName;
    }

    @NonNull
    private static String toString(@NonNull final String template, @NonNull final String name, @NonNull final MethodMetricType type, @NonNull final String clarification) {
        final var possiblyUnacceptableName = template.formatted(name, METRIC_SERVICE, type, clarification);
        final var definitelyAcceptableName = NameConverter.fix(possiblyUnacceptableName);
        return definitelyAcceptableName;
    }

    @NonNull
    private <E extends Enum<E>> EnumSet<E> intersect(@NonNull final EnumSet<E> set1, @NonNull final EnumSet<E> set2) {
        final var r = set1.clone();
        r.retainAll(set2);
        return r;
    }
}
