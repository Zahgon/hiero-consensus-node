// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.MetricConfig;

/**
 * A no-op implementation of an integer gauge.
 */
public class NoOpIntegerGauge extends AbstractNoOpMetric implements IntegerGauge {

    public NoOpIntegerGauge(final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public int get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final int newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final int change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
