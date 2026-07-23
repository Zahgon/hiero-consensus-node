// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.metrics;

import static com.swirlds.metrics.api.FloatFormats.FORMAT_10_6;
import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.LongAccumulator;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.RunningAverageMetric;

/**
 * Bundles a triplet of metrics: a counter, an accumulator and an average of a given value.
 */
public record CountAccumulateAverageMetricTriplet(Counter counter, LongAccumulator accumulator, RunningAverageMetric average) {

    private static final String AVERAGE_SUFFIX = "_avg";

    private static final String COUNT_SUFFIX = "_count";

    private static final String ACCUMULATOR_SUFFIX = "_sum";

    public static CountAccumulateAverageMetricTriplet create(@NonNull final Metrics metrics, @NonNull final String category, @NonNull final String baseName, @NonNull final String baseDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordObservation(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
