// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

import com.swirlds.base.time.Time;
import java.util.Objects;
import org.hiero.consensus.metrics.SpeedometerMetric;
import org.hiero.consensus.metrics.statistics.internal.StatsBuffer;

/**
 * This class measures how many times per second the cycle() method is called. It is recalculated every
 * period, where its period is 0.1 seconds by default. If instantiated with gamma=0.9, then half the
 * weighting comes from the last 7 periods. If 0.99 it's 70 periods, 0.999 is 700, etc.
 * <p>
 * The timer starts at instantiation, and can be reset with the reset() method.
 *
 * @deprecated Use {@link SpeedometerMetric} instead
 */
@Deprecated(forRemoval = true)
public class StatsSpeedometer implements StatsBuffered {

    private static final double LN_2 = Math.log(2);

    private final Time time;

    /**
     * find average since this time
     */
    private long startTime;

    /**
     * the last time update() was called
     */
    private long lastTime;

    /**
     * estimated average calls/sec to cycle()
     */
    private double cyclesPerSecond = 0;

    /**
     * half the weight = this many sec
     */
    private double halfLife = 7;

    /**
     * the entire history of values of this speedometer
     */
    private StatsBuffer allHistory = null;

    /**
     * the recent history of values of this speedometer
     */
    private StatsBuffer recentHistory = null;

    /**
     * Instantiate a Speedometer with the given halfLife and start the measurements right now. This will
     * calculate exponentially weighted averages of the number of times update() is called per second. Where
     * the exponential weighting has a half life of halfLife seconds. This will record the history, so it is
     * the same as using the constructor new StatsSpeedometer(halfLife, true).
     *
     * @param halfLife
     * 		half of the exponential weighting comes from the last halfLife seconds
     */
    public StatsSpeedometer(final double halfLife) {
        this(halfLife, true);
    }

    /**
     * Instantiate a Speedometer with the given halfLife and start the measurements right now. This will
     * calculate exponentially weighted averages of the number of times update() is called per second. Where
     * the exponential weighting has a half life of halfLife seconds.
     *
     * @param halfLife
     * 		half of the exponential weighting comes from the last halfLife seconds
     * @param saveHistory
     * 		true if a StatsBuffer of recent and all history should be created and used
     */
    @SuppressWarnings("removal")
    public StatsSpeedometer(final double halfLife, final boolean saveHistory) {
        this(halfLife, saveHistory, Time.getCurrent());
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
    public StatsSpeedometer(final double halfLife, final Time time) {
        this(halfLife, true, time);
    }

    /**
     * This constructor behaves exactly as the regular one, but permits to inject a {@link Time}.
     * It should only be used internally.
     *
     * @param halfLife
     * 		half of the exponential weighting comes from the last halfLife seconds
     * @param time
     * 		the {@code Clock} implementation, typically a mock when testing
     * @throws NullPointerException in case {@code time} parameter is {@code null}
     * @deprecated this constructor should only be used internally and will become non-public at some point
     */
    @Deprecated(forRemoval = true)
    public StatsSpeedometer(final double halfLife, final boolean saveHistory, final Time time) {
        this.time = Objects.requireNonNull(time, "time must not be null");
        final long now = time.nanoTime();
        this.startTime = now;
        this.lastTime = now;
        reset(halfLife, saveHistory);
    }

    @Override
    public void reset(final double halfLife) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Start over on the measurements and counts, to get an exponentially-weighted average number of calls
     * to cycle() per second, with the weighting having a half life of halfLife seconds. This is equivalent
     * to instantiating a new Speedometer. If halfLife &lt; 0.01 then 0.01 will be used.
     *
     * @param halfLife
     * 		half of the exponential weighting comes from the last halfLife seconds
     * @param saveHistory
     * 		true if a StatsBuffer of recent and all history should be created and used
     */
    private void reset(final double halfLife, final boolean saveHistory) {
        final StatSettings settings = StatSettingsFactory.get();
        // clip to 0.01 to avoid division by zero problems
        this.halfLife = Math.max(0.01, halfLife);
        // find average since this time
        startTime = time.nanoTime();
        // the last time update() was called
        lastTime = startTime;
        // estimated average calls to cycle() per second
        cyclesPerSecond = 0;
        if (saveHistory) {
            allHistory = new StatsBuffer(settings.getBufferSize(), 0, settings.getSkipSeconds(), time);
            recentHistory = new StatsBuffer(settings.getBufferSize(), settings.getRecentSeconds(), 0, time);
        } else {
            allHistory = null;
            recentHistory = null;
        }
    }

    public double getCyclesPerSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double cycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized double update(final double numCycles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The same as update(numCycles), except this will only record a new data point if recordData==true
     *
     * @param numCycles
     * 		number of cycles to record
     * @return estimated number of calls to cycle() per second
     */
    private synchronized double update(final double numCycles, final boolean recordData) {
        final long currentTime = time.nanoTime();
        // seconds: start to last update
        final double t1 = (lastTime - startTime) / 1.0e9;
        // seconds: start to now
        final double t2 = (currentTime - startTime) / 1.0e9;
        // seconds: last update to now
        final double dt = (currentTime - lastTime) / 1.0e9;
        if (t2 >= 1e-9) {
            // skip cases were no time has passed since last call
            if (1.0 / t2 > LN_2 / halfLife) {
                // during startup period, so do uniformly-weighted average
                cyclesPerSecond = (cyclesPerSecond * t1 + numCycles) / t2;
            } else {
                // after startup, so do exponentially-weighted average with given half life
                cyclesPerSecond = cyclesPerSecond * Math.pow(0.5, dt / halfLife) + numCycles * LN_2 / halfLife;
            }
        }
        lastTime = currentTime;
        if (allHistory != null && recordData) {
            allHistory.recordValue(cyclesPerSecond);
            recentHistory.recordValue(cyclesPerSecond);
        }
        return cyclesPerSecond;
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
// derivation of the formulas in update():
// if only update(n) is called (not cycle), and if it is always called
// exactly once a second since the start, then exponential weighting would be:
// cyclesPerSecond = gamma * cyclesPerSecond + (1-gamma) * n
// It is easy to verify that if we want a half life of halfLife seconds, we use:
// gamma = Math.pow(0.5, 1 / halfLife)
// If we have skipped calling update() for the last dt seconds,
// each of which should have been calls to update(0), but
// those calls weren't made, then calling update(n) now should do:
// cyclesPerSecond = Math.pow(gamma, dt) * cyclesPerSecond + (1-gamma) * n
// Suppose the calls to update(n) aren't once a second, but are K times a second.
// Then we should multiply all 3 variables (dt, halfLife, n) by K. Plugging
// gamma into the first equation, and taking the limit as K goes to infinity gives:
// cyclesPerSecond = Math.pow(0.5, dt / halfLife) * cyclesPerSecond + ln2 / halfLife * n
// which is the formula used in the function above.
// The other formula (during startup) is simpler. If cyclesPerSecond is the average
// cycle calls per second during the first t1 seconds, then multiplying it by t1 gives the count
// of cycle calls up to then. Adding numCycles gives the count up to now. Dividing by t2 gives
// the average per second up to now. So the first formula is the un-weighted average. The
// if statement switches between them as soon as the weight on numCycles for un-weighted
// drops below the weight for weighted.
