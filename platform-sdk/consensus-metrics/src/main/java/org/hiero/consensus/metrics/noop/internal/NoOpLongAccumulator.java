// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.LongAccumulator;
import com.swirlds.metrics.api.MetricConfig;

/**
 * A no-op implementation of a long accumulator.
 */
public class NoOpLongAccumulator extends AbstractNoOpMetric implements LongAccumulator {

    public NoOpLongAccumulator(final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public long get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getInitialValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final long other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
