// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.extensions;

import static com.swirlds.base.ArgumentUtils.throwArgBlank;
import com.swirlds.base.time.IntegerEpochTime;
import com.swirlds.base.time.Time;
import com.swirlds.base.units.UnitConstants;
import com.swirlds.metrics.api.FloatFormats;
import com.swirlds.metrics.api.Metrics;
import java.util.Objects;
import org.hiero.consensus.metrics.IntegerPairAccumulator;

/**
 * Platform-implementation of {@link CountPerSecond}. The granularity of this metric is a millisecond. This metric needs
 * to be reset once every 25 days in order to remain accurate. If not reset at this interval, it will no longer provide
 * accurate data. Every time a snapshot is taken (which is way more frequent than 25 days) the value is reset, because
 * of this, it is highly unlikely to get inaccurate data.
 */
public class CountPerSecond {

    /**
     * An instance that provides the current time
     */
    private final IntegerEpochTime time;

    /**
     * Used to atomically update and reset the time and count
     */
    private final IntegerPairAccumulator<Double> accumulator;

    /**
     * The default constructor, uses the {@link Time#getCurrent()}
     *
     * @param config the configuration for this metric
     */
    public CountPerSecond(final Metrics metrics, final CountPerSecond.Config config) {
        this(metrics, config, new IntegerEpochTime(Time.getCurrent()));
    }

    /**
     * A constructor where a custom {@link Time} instance could be supplied
     *
     * @param config the configuration for this metric
     * @param time   provides the current time
     */
    public CountPerSecond(final Metrics metrics, final CountPerSecond.Config config, final IntegerEpochTime time) {
        this.time = time;
        this.accumulator = metrics.getOrCreate(new IntegerPairAccumulator.Config<>(config.getCategory(), config.getName(), Double.class, this::perSecond).withDescription(config.getDescription()).withUnit(config.getUnit()).withFormat(config.getFormat()).withLeftAccumulator(CountPerSecond::noChangeAccumulator).withRightAccumulator(Integer::sum).withLeftInitializer(this.time::getMilliTime).withRightInitialValue(0));
    }

    public static int noChangeAccumulator(final int currentValue, final int ignored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void count(final int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the count per second from the time provided time until now
     *
     * @param startTime the time at which we started counting
     * @param count     the count
     * @return the count per second
     */
    private double perSecond(final int startTime, final int count) {
        int millisElapsed = time.millisElapsed(startTime);
        if (millisElapsed == 0) {
            // theoretically this is infinity, but we will say that 1 millisecond of time passed because some time has
            // to have passed
            millisElapsed = 1;
        }
        return count / (millisElapsed * UnitConstants.MILLISECONDS_TO_SECONDS);
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configuration of a {@link com.swirlds.metrics.api.LongAccumulator}
     */
    public static final class Config {

        private final String category;

        private final String name;

        private final String description;

        private final String unit;

        private final String format;

        /**
         * Constructor of {@link CountPerSecond.Config}
         *
         * @param category the kind of metric (metrics are grouped or filtered by this)
         * @param name     a short name for the metric
         */
        public Config(final String category, final String name) {
            this(category, name, name, "Hz", FloatFormats.FORMAT_10_2);
        }

        private Config(final String category, final String name, final String description, final String unit, final String format) {
            this.category = throwArgBlank(category, "category");
            this.name = throwArgBlank(name, "name");
            this.description = throwArgBlank(description, "description");
            this.unit = Objects.requireNonNull(unit, "unit must not be null");
            this.format = throwArgBlank(format, "format");
        }

        public String getCategory() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getDescription() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CountPerSecond.Config withDescription(final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getUnit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CountPerSecond.Config withUnit(final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getFormat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CountPerSecond.Config withFormat(final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
