// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.DoubleGauge;
import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A no-op implementation of a double gauge.
 */
public class NoOpDoubleGauge extends AbstractNoOpMetric implements DoubleGauge {

    public NoOpDoubleGauge(@NonNull final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final double newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final double change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
