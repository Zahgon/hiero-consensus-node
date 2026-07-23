// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.MetricConfig;

/**
 * A no-op implementation of a long gauge.
 */
public class NoOpLongGauge extends AbstractNoOpMetric implements LongGauge {

    public NoOpLongGauge(final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public long get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final long newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final long change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
