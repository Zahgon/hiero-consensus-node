// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.IntegerAccumulator;
import com.swirlds.metrics.api.MetricConfig;

/**
 * A no-op implementation of an integer accumulator.
 */
public class NoOpIntegerAccumulator extends AbstractNoOpMetric implements IntegerAccumulator {

    public NoOpIntegerAccumulator(final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public int get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInitialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final int other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
