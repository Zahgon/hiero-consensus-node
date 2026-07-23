// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics.internal;

import static com.swirlds.base.units.UnitConstants.NANOSECONDS_TO_SECONDS;
import com.swirlds.base.time.Time;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

/**
 * Keep a running history of a double value vs. time. History is divided into at most maxbins different bins. It records
 * the min and max value, and the min and max time, for each bin.
 * <p>
 * There are many class variables. Other classes should only read, not write, those variables and the elements of their
 * arrays. This is not thread safe. There must never be one thread reading these variables while another thread is
 * calling any of the methods.
 */
public class StatsBuffer {

    /**
     * if the value is less than max, return value + 1; else return this value
     */
    private static final IntBinaryOperator INC_BY_ONE_WITHIN_MAX = (value, max) -> {
        if (value < max) {
            return value + 1;
        } else {
            return value;
        }
    };

    /**
     * return half of an int value
     */
    private static final IntUnaryOperator DIVIDE_NUM_BY_TWO = value -> value / 2;

    private final Time time;

    /**
     * the time record() was first called, in seconds
     */
    private double start = -1;

    /**
     * record() will ignore all inputs for startDelay seconds, starting from the first time it's called
     */
    private final double startDelay;

    /**
     * 0 if storing all of history. Else store only recent history where each bin covers binSeconds seconds.
     */
    private final double binSeconds;

    /**
     * store at most this many bins in the history
     */
    private final int maxBins;

    /**
     * min of the all x values in each bin
     */
    private final double[] xMins;

    /**
     * max of the all x values in each bin
     */
    private final double[] xMaxs;

    /**
     * min of the all y values in each bin
     */
    private final double[] yMins;

    /**
     * max of the all y values in each bin
     */
    private final double[] yMaxs;

    /**
     * average of all the y values in each bin
     */
    private final double[] yAvgs;

    /**
     * variance of all the y values in each bin (squared standard deviation, NOT Bessel corrected)
     */
    private final double[] yVars;

    /**
     * number of bins currently stored in all the arrays
     */
    private final AtomicInteger numBins;

    /**
     * index in all arrays of the bin with the oldest data
     */
    private int firstBin = 0;

    /**
     * index in all arrays of the bin currently being added to (-1 if no bins exist)
     */
    private int currBin = -1;

    /**
     * if binSeconds==0, then this is the number of samples in each bin other than the last
     */
    private long numPerBin = 1;

    /**
     * if binSeconds==0, then this is number of samples in the last bin
     */
    private long numLastBin = 0;

    /**
     * Store a history of samples combined into at most maxBins bins. If recentSeconds is zero, then all of history is
     * stored, with an equal number of samples in each bin. Otherwise, only the last recentSeconds seconds of history is
     * stored, with maxBins different bins each covering an equal fraction of that period.
     * <p>
     * If recentSeconds &gt; 0, then empty bins are not stored, so some of the older bins (more than recentSeconds old)
     * can continue to exist until enough newer bins are collected to discard them.
     * <p>
     * The maxBins must be even. If it's odd, it will be incremented, so passing in 99 is the same as passing in 100.
     *
     * @param maxBins       the maximum number of bins to store (must be even)
     * @param recentSeconds the max period of time covered by all the stored data, in seconds (or 0 if covering all of
     *                      history)
     * @param startDelay    record() will ignore all inputs for the first startDelay seconds, starting from the first
     *                      time it's called
     */
    public StatsBuffer(final int maxBins, final double recentSeconds, final double startDelay) {
        this(maxBins, recentSeconds, startDelay, Time.getCurrent());
    }

    public StatsBuffer(final int maxBins, final double recentSeconds, final double startDelay, final Time time) {
        this.time = time;
        // add 1 if necessary to make it even
        this.maxBins = maxBins + (maxBins % 2);
        this.binSeconds = recentSeconds / maxBins;
        this.startDelay = startDelay;
        xMins = new double[this.maxBins];
        xMaxs = new double[this.maxBins];
        yMins = new double[this.maxBins];
        yMaxs = new double[this.maxBins];
        yAvgs = new double[this.maxBins];
        yVars = new double[this.maxBins];
        numBins = new AtomicInteger();
    }

    public int numBins() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double xAvg(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yAvg(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double xMin(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yMin(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double xMax(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yMax(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yStd(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yStdMostRecent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yMinMostRecent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yMaxMostRecent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double xMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double xMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double yMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double xNow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Merge the given (age,value) into the latest existing bin.
     *
     * @param x the x value to store (time in seconds)
     * @param y the y value to store
     */
    private void addToBin(final double x, final double y) {
        numLastBin++;
        final long n = numLastBin;
        xMins[currBin] = Math.min(xMins[currBin], x);
        xMaxs[currBin] = Math.max(xMaxs[currBin], x);
        yMins[currBin] = Math.min(yMins[currBin], y);
        yMaxs[currBin] = Math.max(yMaxs[currBin], y);
        yAvgs[currBin] = yAvgs[currBin] * (n - 1) / n + y / n;
        final double d = y - yAvgs[currBin];
        yVars[currBin] = yVars[currBin] * (n - 1) / n + d * d / (n - 1);
    }

    public void createBin(final double x, final double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordValue(final double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
