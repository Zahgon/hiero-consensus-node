// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

import com.swirlds.base.time.Time;
import com.swirlds.logging.legacy.LogMarker;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.metrics.statistics.internal.StatsBuffer;

/**
 * This class maintains a running average of some numeric value. It is exponentially weighted in time, with
 * a given half life. If it is always given the same value, then that value will be the average, regardless
 * of the timing.
 *
 * @deprecated Use {@link RunningAverageMetric} instead
 */
@Deprecated(forRemoval = true)
public class StatsRunningAverage implements StatsBuffered {

    private static final Logger logger = LogManager.getLogger(StatsRunningAverage.class);

    private final Time time;

    /**
     * the estimated running average
     */
    private double mean = 0;

    /**
     * each recordValue(X) counts as X calls to values.cycle()
     */
    @SuppressWarnings("removal")
    private StatsSpeedometer values;

    /**
     * each recordValue(X) counts as 1 call to times.cycle()
     */
    @SuppressWarnings("removal")
    private StatsSpeedometer times;

    /**
     * Did we just perform a reset, and are about to record the first value?
     */
    private boolean firstRecord = true;

    // FORMULA: mean = values.cyclesPerSeconds() / times.cyclesPerSecond()
    /**
     * the entire history of means of this RunningAverage
     */
    private StatsBuffer allHistory;

    /**
     * the recent history of means of this RunningAverage
     */
    private StatsBuffer recentHistory;

    /**
     * instantiation a RunningAverage and start the measurements right now.
     */
    public StatsRunningAverage() {
        // default: half the weight is in the last 10 seconds, for weighted average
        this(10);
    }

    /**
     * Instantiate a RunningAverage with the given halfLife and start the measurements right now. This will
     * calculate exponentially weighted averages of the values passed to recordValue(), where the
     * exponential weighting has a half life of halfLife seconds.
     *
     * @param halfLife
     * 		half of the exponential weighting comes from the last halfLife seconds
     */
    @SuppressWarnings("removal")
    public StatsRunningAverage(final double halfLife) {
        this(halfLife, Time.getCurrent());
    }

    /**
     * This constructor behaves exactly as the regular one, but permits to inject a {@link Time}.
     * It should only be used internally.
     *
     * @param halfLife
     * 		half of the exponential weighting comes from the last halfLife seconds
     * @param time
     * 		the {@code Clock} implementation, typically a mock when testing
     * @deprecated this constructor should only be used internally and will become non-public at some point
     */
    @Deprecated(forRemoval = true)
    public StatsRunningAverage(final double halfLife, final Time time) {
        this.time = time;
        reset(halfLife);
    }

    @SuppressWarnings("removal")
    @Override
    public void reset(final double halfLife) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordValue(final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getWeightedMean() {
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
