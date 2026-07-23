// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import org.hiero.consensus.metrics.statistics.StatsBuffered;

/**
 * A no-op implementation of {@link StatsBuffered}.
 */
public class NoOpStatsBuffered implements StatsBuffered {

    @Override
    public void reset(final double halflife) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getMean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getStdDev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
