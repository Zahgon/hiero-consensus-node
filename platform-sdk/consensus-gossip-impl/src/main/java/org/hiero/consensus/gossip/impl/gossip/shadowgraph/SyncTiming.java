// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.shadowgraph;

/**
 * A type to record the points for gossip steps. At the end of a gossip session,
 * the results are reported to the relevant statistics accumulators which quantify
 * gossip performance.
 */
public class SyncTiming {

    /**
     * number of time points to record = {number of time intervals} + 1
     */
    private static final int NUM_TIME_POINTS = 6;

    /**
     * JVM time points, in nanoseconds
     */
    private final long[] t = new long[NUM_TIME_POINTS];

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimePoint(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTimePoint(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPointDiff(final int end, final int start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current system time value in ns
     *
     * @return current time in ns
     */
    private static long now() {
        return System.nanoTime();
    }
}
