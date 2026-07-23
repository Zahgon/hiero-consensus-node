// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.impl;

import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.DoubleAccumulator;
import com.swirlds.metrics.api.DoubleGauge;
import com.swirlds.metrics.api.IntegerAccumulator;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.LongAccumulator;
import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.MetricsFactory;

public class DefaultMetricsFactory implements MetricsFactory {

    @Override
    public Counter createCounter(final Counter.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleAccumulator createDoubleAccumulator(final DoubleAccumulator.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleGauge createDoubleGauge(final DoubleGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntegerAccumulator createIntegerAccumulator(final IntegerAccumulator.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntegerGauge createIntegerGauge(final IntegerGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongAccumulator createLongAccumulator(final LongAccumulator.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongGauge createLongGauge(final LongGauge.Config config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
