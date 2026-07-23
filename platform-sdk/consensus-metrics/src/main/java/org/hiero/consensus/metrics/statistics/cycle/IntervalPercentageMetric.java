// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics.cycle;

import com.swirlds.base.units.UnitConstants;
import com.swirlds.metrics.api.Metrics;

/**
 * Tracks the fraction of time spent in a single interval of a cycle
 */
public class IntervalPercentageMetric extends PercentageMetric {

    public IntervalPercentageMetric(final Metrics metrics, final CycleDefinition definition, final int intervalIndex) {
        super(metrics, definition.getCategory(), definition.getName() + "-" + definition.getIntervalName(intervalIndex), definition.getIntervalDescription(intervalIndex));
    }

    public void updateTime(final long cycleNanoTime, final long intervalNanoTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int toMicros(final long nanos) {
        return (int) (nanos * UnitConstants.NANOSECONDS_TO_MICROSECONDS);
    }
}
