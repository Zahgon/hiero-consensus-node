// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics.cycle;

import com.swirlds.base.time.Time;
import java.util.Arrays;

/**
 * Tracks the time points of a thread cycle and passes on the information to the metrics
 */
public class CycleTracker {

    private final CycleMetrics metrics;

    /**
     * provides the current time in nanoseconds
     */
    private final Time time;

    /**
     * duration of each interval, in nanoseconds
     */
    private final long[] duration;

    private long lastTime;

    private int intervalStarted;

    public CycleTracker(final Time time, final CycleMetrics metrics) {
        this.metrics = metrics;
        this.time = time;
        this.duration = new long[metrics.getNumIntervals()];
        this.lastTime = now();
    }

    public void startCycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void intervalEnded(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cycleEnded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current system time value in ns
     *
     * @return current time in ns
     */
    private long now() {
        return time.nanoTime();
    }
}
