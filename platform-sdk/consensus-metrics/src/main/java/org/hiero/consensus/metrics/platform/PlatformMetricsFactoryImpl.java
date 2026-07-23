// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.impl.DefaultMetricsFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.consensus.metrics.DurationGauge;
import org.hiero.consensus.metrics.FunctionGauge;
import org.hiero.consensus.metrics.IntegerPairAccumulator;
import org.hiero.consensus.metrics.PlatformMetricsFactory;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.metrics.SpeedometerMetric;
import org.hiero.consensus.metrics.StatEntry;
import org.hiero.consensus.metrics.config.MetricsConfig;

/**
 * An implementation of {@link PlatformMetricsFactory} that creates platform-internal {@link Metric}-instances
 */
public class PlatformMetricsFactoryImpl extends DefaultMetricsFactory implements PlatformMetricsFactory {

    private final MetricsConfig metricsConfig;

    /**
     * Constructs a new PlatformMetricsFactoryImpl with the given configuration.
     * @param metricsConfig the configuration for this metrics factory
     */
    public PlatformMetricsFactoryImpl(@NonNull final MetricsConfig metricsConfig) {
        this.metricsConfig = Objects.requireNonNull(metricsConfig, "metricsConfig is null");
    }

    @Override
    public DurationGauge createDurationGauge(final DurationGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> FunctionGauge<T> createFunctionGauge(final FunctionGauge.Config<T> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> IntegerPairAccumulator<T> createIntegerPairAccumulator(final IntegerPairAccumulator.Config<T> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RunningAverageMetric createRunningAverageMetric(final RunningAverageMetric.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SpeedometerMetric createSpeedometerMetric(final SpeedometerMetric.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("removal")
    @Override
    public StatEntry createStatEntry(final StatEntry.Config<?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
