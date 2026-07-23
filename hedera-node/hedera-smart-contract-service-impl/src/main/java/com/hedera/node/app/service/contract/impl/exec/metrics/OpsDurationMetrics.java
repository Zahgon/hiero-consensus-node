// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.metrics;

import static java.util.Objects.requireNonNull;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;

public class OpsDurationMetrics {

    private final SystemContractOpsDurationMetric systemContractOpsDurationMetric;

    private final PrecompileOpsDurationMetric precompileOpsDurationMetric;

    private final TransactionThrottledByOpsDurationMetric transactionThrottledByOpsDurationMetric;

    private final CountAccumulateAverageMetricTriplet perTransactionOpsDuration;

    public OpsDurationMetrics(@NonNull final Metrics metrics) {
        requireNonNull(metrics, "Metrics cannot be null");
        this.systemContractOpsDurationMetric = new SystemContractOpsDurationMetric(metrics);
        this.precompileOpsDurationMetric = new PrecompileOpsDurationMetric(metrics);
        this.transactionThrottledByOpsDurationMetric = new TransactionThrottledByOpsDurationMetric(metrics);
        this.perTransactionOpsDuration = CountAccumulateAverageMetricTriplet.create(metrics, ContractMetrics.METRIC_CATEGORY, String.format("%s:OpsDuration_PerTxn", ContractMetrics.METRIC_SERVICE), "Ops duration of all transaction in nanoseconds");
    }

    public void recordSystemContractOpsDuration(@NonNull final String systemContractName, @NonNull final String systemContractAddress, final long durationNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordPrecompileOpsDuration(@NonNull final String precompile, final long durationNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getAveragePrecompileOpsDuration(@NonNull final String precompile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPrecompileOpsDurationCount(@NonNull final String precompile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalPrecompileOpsDuration(@NonNull final String precompile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordTxnTotalOpsDuration(final long opsDurationNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getAverageTransactionOpsDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTransactionOpsDurationCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalTransactionOpsDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordTransactionThrottledByOpsDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTransactionsThrottledByOpsDurationCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
