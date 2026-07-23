// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.metrics;

import static java.util.Objects.requireNonNull;
import com.swirlds.base.utility.Pair;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;

/**
 * Metrics collection for smart contract operations duration tracking.
 * Tracks average duration of operations in nanoseconds, total duration and count of operations.
 */
@Singleton
public class SystemContractOpsDurationMetric {

    private final Map<Pair<String, String>, CountAccumulateAverageMetricTriplet> operationDurations = new ConcurrentHashMap<>();

    private final Metrics metrics;

    public SystemContractOpsDurationMetric(@NonNull final Metrics metrics) {
        this.metrics = requireNonNull(metrics);
    }

    public void recordOperationDuration(@NonNull final String systemContractName, @NonNull final String systemContractAddress, final long durationNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CountAccumulateAverageMetricTriplet getOrCreateMetric(@NonNull final String systemContractName, @NonNull final String systemContractAddress) {
        return operationDurations.computeIfAbsent(Pair.of(systemContractName, systemContractAddress), unused -> CountAccumulateAverageMetricTriplet.create(metrics, ContractMetrics.METRIC_CATEGORY, String.format("%s:OpsDuration_BySystemContract_%s_%s", ContractMetrics.METRIC_SERVICE, systemContractName, systemContractAddress), "Ops duration of system contract " + systemContractName + " with address " + systemContractAddress + " in nanoseconds"));
    }

    public CountAccumulateAverageMetricTriplet getSystemContractOpsDuration(@NonNull final String systemContractName, @NonNull final String systemContractAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
