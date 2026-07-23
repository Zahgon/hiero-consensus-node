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
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.hiero.consensus.metrics.statistics.StatsBuffered;

/**
 * A very flexible implementation of Metric which behavior is mostly passed to it via lambdas.
 *
 * @deprecated This class will be removed. Use one of the specialized {@link Metric}-implementations instead.
 */
@Deprecated(forRemoval = true)
public interface StatEntry extends Metric {

    @NonNull
    @Override
    default MetricType getMetricType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default EnumSet<ValueType> getValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    default Object get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for {@code buffered}
     *
     * @return the {@link StatsBuffered}, if available, otherwise {@code null}
     */
    @Nullable
    StatsBuffered getBuffered();

    /**
     * Getter for {@code reset}, a lambda that resets the metric, using the given half life
     *
     * @return the reset-lambda, if available, otherwise {@code null}
     */
    @Nullable
    Consumer<Double> getReset();

    /**
     * Getter for {@code statsStringSupplier}, a lambda that returns the metric value
     *
     * @return the lambda
     */
    @NonNull
    Supplier<Object> getStatsStringSupplier();

    /**
     * Getter for {@code resetStatsStringSupplier}, a lambda that returns the statistic string
     * and resets it at the same time
     *
     * @return the lambda
     */
    @NonNull
    Supplier<Object> getResetStatsStringSupplier();

    /**
     * Configuration of a {@link StatEntry}.
     *
     * @param <T> the type of the value that will be contained in the {@code StatEntry}
     */
    final class Config<T> extends PlatformMetricConfig<StatEntry, Config<T>> {

        @NonNull
        private final Class<T> type;

        @Nullable
        private final StatsBuffered buffered;

        @Nullable
        private final Function<Double, StatsBuffered> init;

        @Nullable
        private final Consumer<Double> reset;

        @NonNull
        private final Supplier<T> statsStringSupplier;

        @NonNull
        private final Supplier<T> resetStatsStringSupplier;

        private final double halfLife;

        /**
         * stores all the parameters, which can be accessed directly
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @param type
         * 		the type of the values this {@code StatEntry} returns
         * @param statsStringSupplier
         * 		a lambda that returns the metric string
         * @throws IllegalArgumentException
         * 		if one of the parameters is {@code null} or consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name, @NonNull final Class<T> type, @NonNull final Supplier<T> statsStringSupplier) {
            super(category, name, FloatFormats.FORMAT_11_3);
            this.type = Objects.requireNonNull(type, "type must not be null");
            this.buffered = null;
            this.init = null;
            this.reset = null;
            this.statsStringSupplier = Objects.requireNonNull(statsStringSupplier, "statsStringSupplier must not be null");
            this.resetStatsStringSupplier = statsStringSupplier;
            this.halfLife = -1;
        }

        /**
         * stores all the parameters, which can be accessed directly
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @param type
         * 		the type of the values this {@code StatEntry} returns
         * @param statsStringSupplier
         * 		a lambda that returns the metric string
         * @throws IllegalArgumentException
         * 		if one of the parameters is {@code null} or consists only of whitespaces
         */
        @SuppressWarnings("java:S107")
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, @NonNull final Class<T> type, @Nullable final StatsBuffered buffered, @Nullable final Function<Double, StatsBuffered> init, @Nullable final Consumer<Double> reset, @NonNull final Supplier<T> statsStringSupplier, @NonNull final Supplier<T> resetStatsStringSupplier, final double halfLife) {
            super(category, name, description, unit, format);
            this.type = Objects.requireNonNull(type, "type must not be null");
            this.buffered = buffered;
            this.init = init;
            this.reset = reset;
            this.statsStringSupplier = Objects.requireNonNull(statsStringSupplier, "statsStringSupplier must not be null");
            this.resetStatsStringSupplier = Objects.requireNonNull(resetStatsStringSupplier, "resetStatsStringSupplier must not be null");
            this.halfLife = halfLife;
        }

        @NonNull
        @Override
        public StatEntry.Config<T> withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public StatEntry.Config<T> withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StatEntry.Config<T> withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Class<T> getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public StatsBuffered getBuffered() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StatEntry.Config<T> withBuffered(@Nullable final StatsBuffered buffered) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public Function<Double, StatsBuffered> getInit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StatEntry.Config<T> withInit(@Nullable final Function<Double, StatsBuffered> init) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public Consumer<Double> getReset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StatEntry.Config<T> withReset(@Nullable final Consumer<Double> reset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Supplier<T> getStatsStringSupplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Supplier<T> getResetStatsStringSupplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StatEntry.Config<T> withResetStatsStringSupplier(@NonNull final Supplier<T> resetStatsStringSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public Class<StatEntry> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StatEntry.Config<T> withHalfLife(final double halfLife) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getHalfLife() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public StatEntry create(@NonNull final PlatformMetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
