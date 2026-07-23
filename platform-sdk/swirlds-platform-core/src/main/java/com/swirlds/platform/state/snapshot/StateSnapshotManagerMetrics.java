// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.snapshot;

import com.swirlds.common.context.PlatformContext;
import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.RunningAverageMetric;

/**
 * Encapsulates metrics for the state snapshot manager.
 */
public class StateSnapshotManagerMetrics {

    private static final RunningAverageMetric.Config WRITE_STATE_TO_DISK_TIME_CONFIG = new RunningAverageMetric.Config("platform", "writeStateToDisk").withDescription("average time it takes to write a SignedState to disk (in milliseconds)").withUnit("ms");

    private final RunningAverageMetric writeStateToDiskTime;

    private static final RunningAverageMetric.Config STATE_TO_DISK_TIME_CONFIG = new RunningAverageMetric.Config("platform", "stateToDisk").withDescription("average time it takes to do perform all actions when writing a SignedState to disk " + "(in milliseconds)").withUnit("ms");

    private final RunningAverageMetric stateToDiskTime;

    private static final Counter.Config TOTAL_NEVER_SIGNED_DISK_STATES_CONFIG = new Counter.Config("platform", "totalNeverSignedDiskStates").withDescription("total number of disk-bound states that did not receive enough signatures in the allowed time").withUnit("count");

    private final Counter totalNeverSignedDiskStates;

    /**
     * Constructor.
     *
     * @param platformContext the platform context
     */
    public StateSnapshotManagerMetrics(@NonNull final PlatformContext platformContext) {
        final Metrics metrics = platformContext.getMetrics();
        stateToDiskTime = metrics.getOrCreate(STATE_TO_DISK_TIME_CONFIG);
        writeStateToDiskTime = metrics.getOrCreate(WRITE_STATE_TO_DISK_TIME_CONFIG);
        totalNeverSignedDiskStates = metrics.getOrCreate(TOTAL_NEVER_SIGNED_DISK_STATES_CONFIG);
    }

    @NonNull
    public RunningAverageMetric getWriteStateToDiskTimeMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RunningAverageMetric getStateToDiskTimeMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Counter getTotalUnsignedDiskStatesMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
