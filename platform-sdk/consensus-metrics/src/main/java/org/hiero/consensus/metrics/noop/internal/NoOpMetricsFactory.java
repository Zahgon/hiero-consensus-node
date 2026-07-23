// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.DoubleAccumulator;
import com.swirlds.metrics.api.DoubleGauge;
import com.swirlds.metrics.api.IntegerAccumulator;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.LongAccumulator;
import com.swirlds.metrics.api.LongGauge;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.DurationGauge;
import org.hiero.consensus.metrics.FunctionGauge;
import org.hiero.consensus.metrics.IntegerPairAccumulator;
import org.hiero.consensus.metrics.PlatformMetricsFactory;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.metrics.SpeedometerMetric;
import org.hiero.consensus.metrics.StatEntry;

/**
 * Builds no-op metrics.
 */
public class NoOpMetricsFactory implements PlatformMetricsFactory {

    @Override
    @NonNull
    public Counter createCounter(@NonNull final Counter.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public DoubleAccumulator createDoubleAccumulator(@NonNull final DoubleAccumulator.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public DoubleGauge createDoubleGauge(@NonNull final DoubleGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public DurationGauge createDurationGauge(@NonNull final DurationGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public <T> FunctionGauge<T> createFunctionGauge(@NonNull final FunctionGauge.Config<T> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public IntegerAccumulator createIntegerAccumulator(@NonNull final IntegerAccumulator.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public IntegerGauge createIntegerGauge(@NonNull final IntegerGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public <T> IntegerPairAccumulator<T> createIntegerPairAccumulator(@NonNull final IntegerPairAccumulator.Config<T> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public LongAccumulator createLongAccumulator(@NonNull final LongAccumulator.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public LongGauge createLongGauge(@NonNull final LongGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RunningAverageMetric createRunningAverageMetric(@NonNull final RunningAverageMetric.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public SpeedometerMetric createSpeedometerMetric(@NonNull final SpeedometerMetric.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public StatEntry createStatEntry(@NonNull final StatEntry.Config<?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
