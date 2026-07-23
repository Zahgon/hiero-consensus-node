// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics;

import static com.swirlds.metrics.api.Metric.ValueType.MAX;
import static com.swirlds.metrics.api.Metric.ValueType.MIN;
import static com.swirlds.metrics.api.Metric.ValueType.STD_DEV;
import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.FloatFormats;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.MetricType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.EnumSet;
import org.hiero.consensus.metrics.config.MetricsConfig;

/**
 * This class maintains a running average of some numeric value. It is exponentially weighted in time, with
 * a given half life. If it is always given the same value, then that value will be the average, regardless
 * of the timing.
 */
public interface RunningAverageMetric extends Metric {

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
    default EnumSet<ValueType> getValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @NonNull
    @Override
    Double get(@NonNull final ValueType valueType);

    /**
     * Getter of the {@code halfLife}
     *
     * @return the {@code halfLife}
     */
    double getHalfLife();

    /**
     * Incorporate "value" into the running average. If it is the same on every call, then the average will
     * equal it, no matter how those calls are timed. If it has various values on various calls, then the
     * running average will weight the more recent ones more heavily, with a half life of halfLife seconds,
     * where halfLife was passed in when this object was instantiated.
     * <p>
     * If this is called repeatedly with a value of X over a long period, then suddenly all calls start
     * having a value of Y, then after half-life seconds, the average will have moved halfway from X to Y,
     * regardless of how often update was called, as long as it is called at least once at the end of that
     * period.
     *
     * @param value
     * 		the value to incorporate into the running average
     */
    void update(final double value);

    /**
     * Get the average of recent calls to recordValue(). This is an exponentially-weighted average of recent
     * calls, with the weighting by time, not by number of calls to recordValue().
     *
     * @return the running average as of the last time recordValue was called
     */
    double get();

    /**
     * Configuration of a {@link RunningAverageMetric}
     */
    final class Config extends PlatformMetricConfig<RunningAverageMetric, Config> {

        private final double halfLife;

        private final boolean useDefaultHalfLife;

        /**
         * Constructor of {@code RunningAverageMetric.Config}
         *
         * The {@code useDefaultHalfLife} determines whether the default {@code halfLife} value
         * (see {@link MetricsConfig#halfLife()}) should be used during the creation of a metric based on
         * this configuration. If set to {@code false}, the specific {@code halfLife} defined in this configuration will
         * be used instead.
         *
         * @param category
         * 		the kind of metric (stats are grouped or filtered by this)
         * @param name
         * 		a short name for the statistic
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name) {
            super(category, name, FloatFormats.FORMAT_11_3);
            this.halfLife = -1;
            this.useDefaultHalfLife = true;
        }

        /**
         * Constructor of {@code RunningAverageMetric.Config}
         *
         * The {@code useDefaultHalfLife} determines whether the default {@code halfLife} value
         * (see {@link MetricsConfig#halfLife()}) should be used during the creation of a metric based on
         * this configuration. If set to {@code false}, the specific {@code halfLife} defined in this configuration will
         * be used instead.
         *
         * @param category
         * 		the kind of metric (stats are grouped or filtered by this)
         * @param name
         * 		a short name for the statistic
         * @param description metric description
         * @param unit metric unit
         * @param format metric format
         * @param halfLife metric halfLife
         * @param useDefaultHalfLife if a default should be used
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, final double halfLife, final boolean useDefaultHalfLife) {
            super(category, name, description, unit, format);
            this.halfLife = halfLife;
            this.useDefaultHalfLife = useDefaultHalfLife;
        }

        @NonNull
        @Override
        public RunningAverageMetric.Config withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public RunningAverageMetric.Config withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public RunningAverageMetric.Config withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getHalfLife() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isUseDefaultHalfLife() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public RunningAverageMetric.Config withHalfLife(final double halfLife) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<RunningAverageMetric> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public RunningAverageMetric create(@NonNull final PlatformMetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
