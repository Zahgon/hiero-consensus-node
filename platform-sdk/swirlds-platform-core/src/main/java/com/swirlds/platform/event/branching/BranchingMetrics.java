// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.event.branching;

import com.swirlds.common.context.PlatformContext;
import com.swirlds.metrics.api.DoubleGauge;
import com.swirlds.metrics.api.LongGauge;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.SpeedometerMetric;

/**
 * Encapsulates metrics for branching events.
 */
public class BranchingMetrics {

    private static final SpeedometerMetric.Config BRANCHING_EVENT_SPEEDOMETER_CONFIG = new SpeedometerMetric.Config("platform", "branchingEvents").withUnit("hz");

    private final SpeedometerMetric branchingEvents;

    private static final LongGauge.Config BRANCHING_NODE_COUNT_CONFIG = new LongGauge.Config("platform", "branchingNodeCount").withUnit("count");

    private final LongGauge branchingNodeCount;

    private static final DoubleGauge.Config BRANCHING_WEIGHT_FRACTION_CONFIG = new DoubleGauge.Config("platform", "branchingWeightFraction").withUnit("fraction");

    private final DoubleGauge branchingWeightFraction;

    /**
     * Constructor.
     *
     * @param platformContext the platform context
     */
    public BranchingMetrics(@NonNull final PlatformContext platformContext) {
        branchingEvents = platformContext.getMetrics().getOrCreate(BRANCHING_EVENT_SPEEDOMETER_CONFIG);
        branchingNodeCount = platformContext.getMetrics().getOrCreate(BRANCHING_NODE_COUNT_CONFIG);
        branchingWeightFraction = platformContext.getMetrics().getOrCreate(BRANCHING_WEIGHT_FRACTION_CONFIG);
    }

    public void reportBranchingEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportBranchingNodeCount(final int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reportBranchingWeightFraction(final double fraction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
