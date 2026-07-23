// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.metrics;

import static java.util.Objects.requireNonNull;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;

/**
 * Metrics collection for precompile operations duration tracking.
 * Tracks average duration of precompile operations in nanoseconds,
 * total duration and count of operations.
 */
@Singleton
public class PrecompileOpsDurationMetric {

    private final Map<String, CountAccumulateAverageMetricTriplet> precompileOpsDurations = new ConcurrentHashMap<>();

    private final Metrics metrics;

    public PrecompileOpsDurationMetric(@NonNull final Metrics metrics) {
        this.metrics = requireNonNull(metrics);
    }

    public void recordPrecompileDuration(final String precompileName, final long durationNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getAveragePrecompileDuration(final String precompileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPrecompileOpsDurationCount(final String precompileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPrecompileOpsTotalDuration(final String precompileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
