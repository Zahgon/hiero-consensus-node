// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.DoubleAccumulator;
import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A no-op double accumulator.
 */
public class NoOpDoubleAccumulator extends AbstractNoOpMetric implements DoubleAccumulator {

    public NoOpDoubleAccumulator(@NonNull final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getInitialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final double other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
