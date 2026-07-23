// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.units.UnitConstants;
import com.swirlds.metrics.api.FloatFormats;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.MetricType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.EnumSet;
import java.util.Objects;

/**
 * Stores a single duration. The output unit is determined by configuration
 */
public interface DurationGauge extends Metric {

    @NonNull
    @Override
    default MetricType getMetricType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default EnumSet<ValueType> getValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default Double get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the current stored duration in nanoseconds
     */
    long getNanos();

    /**
     * Set the gauge to the value supplied
     *
     * @param duration the value to set the gauge to
     */
    void set(Duration duration);

    /**
     * Get the current value in units supplied in the constructor
     *
     * @return the current value
     */
    double get();

    /**
     * Configuration of a {@link DurationGauge}
     */
    final class Config extends PlatformMetricConfig<DurationGauge, Config> {

        private static final String UNSUPPORTED_TIME_UNIT = "Unsupported time unit: ";

        @NonNull
        private final ChronoUnit timeUnit;

        /**
         * Constructor of {@code DoubleGauge.Config}
         *
         * @param category the kind of metric (metrics are grouped or filtered by this)
         * @param name     a short name for the metric
         * @param timeUnit the time unit in which to display this duration
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name, @NonNull final ChronoUnit timeUnit) {
            super(category, name, name, getUnit(timeUnit), getFormat(timeUnit));
            this.timeUnit = timeUnit;
        }

        /**
         * Constructor of {@code DoubleGauge.Config}
         *
         * @param category the kind of metric (metrics are grouped or filtered by this)
         * @param name     a short name for the metric
         * @param description metric description
         * @param timeUnit the time unit in which to display this duration
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final ChronoUnit timeUnit) {
            super(category, name, description, getUnit(timeUnit), getFormat(timeUnit));
            // at this point, timeUnit was checked for null in getUnit() and getFormat()
            this.timeUnit = timeUnit;
        }

        @NonNull
        @Override
        public DurationGauge.Config withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public DurationGauge.Config withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public ChronoUnit getTimeUnit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<DurationGauge> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public DurationGauge create(@NonNull final PlatformMetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        private static String getFormat(@NonNull final ChronoUnit timeUnit) {
            Objects.requireNonNull(timeUnit, "timeUnit must not be null");
            return switch(timeUnit) {
                case NANOS, MICROS ->
                    FloatFormats.FORMAT_DECIMAL_0;
                case MILLIS, SECONDS ->
                    FloatFormats.FORMAT_DECIMAL_3;
                default ->
                    throw new IllegalArgumentException(UNSUPPORTED_TIME_UNIT + timeUnit);
            };
        }

        @NonNull
        private static String getUnit(final ChronoUnit timeUnit) {
            Objects.requireNonNull(timeUnit, "timeUnit must not be null");
            return switch(timeUnit) {
                case NANOS ->
                    UnitConstants.NANOSECOND_UNIT;
                case MICROS ->
                    UnitConstants.MICROSECOND_UNIT;
                case MILLIS ->
                    UnitConstants.MILLISECOND_UNIT;
                case SECONDS ->
                    UnitConstants.SECOND_UNIT;
                default ->
                    throw new IllegalArgumentException(UNSUPPORTED_TIME_UNIT + timeUnit);
            };
        }
    }
}
