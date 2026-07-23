// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.SpeedometerMetric;

/**
 * A no-op implementation of a speedometer metric.
 */
public class NoOpSpeedometerMetric extends AbstractNoOpMetric implements SpeedometerMetric {

    public NoOpSpeedometerMetric(@NonNull final MetricConfig<?, ?> config) {
        super(config);
    }

    @NonNull
    @Override
    public Double get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getHalfLife() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
