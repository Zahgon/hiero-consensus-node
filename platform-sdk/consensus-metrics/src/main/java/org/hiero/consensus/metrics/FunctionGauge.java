// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.MetricType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * A {@code FunctionGauge} maintains a single value.
 * <p>
 * Unlike the other gauges, the value of a {@code FunctionGauge} is not explicitly set. Instead,
 * a {@link java.util.function.Supplier} has to be specified, which reads the current value of this gauge.
 * <p>
 * Only the current value is stored, no history or distribution is kept.
 *
 * @param <T> the type of the contained value
 */
public interface FunctionGauge<T> extends Metric {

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
    default T get(@NonNull final ValueType valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current value
     *
     * @return the current value
     */
    T get();

    /**
     * Configuration of a {@link FunctionGauge}
     *
     * @param <T> the type of the value that will be contained in the {@code FunctionGauge}
     */
    final class Config<T> extends PlatformMetricConfig<FunctionGauge<T>, Config<T>> {

        private final Class<T> type;

        private final Supplier<T> supplier;

        /**
         * Constructor of {@code FunctionGauge.Config}
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @param type
         * 		the type of the values this {@code FunctionGauge} returns
         * @param supplier
         * 		the {@code Supplier} of the value of this {@code Gauge}
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name, @NonNull final Class<T> type, @NonNull final Supplier<T> supplier) {
            super(category, name, "%s");
            this.type = Objects.requireNonNull(type, "type must not be null");
            this.supplier = Objects.requireNonNull(supplier, "supplier must not be null");
        }

        /**
         * Constructor of {@code FunctionGauge.Config}
         *
         * @param category
         * 		the kind of metric (metrics are grouped or filtered by this)
         * @param name
         * 		a short name for the metric
         * @param description metric description
         * @param unit the unit for metric
         * @param format the format for metric
         * @param type
         * 		the type of the values this {@code FunctionGauge} returns
         * @param supplier the format for metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, @NonNull final Class<T> type, @NonNull final Supplier<T> supplier) {
            super(category, name, description, unit, format);
            this.type = Objects.requireNonNull(type, "type must not be null");
            this.supplier = Objects.requireNonNull(supplier, "supplier must not be null");
        }

        @NonNull
        @Override
        public FunctionGauge.Config<T> withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public FunctionGauge.Config<T> withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public FunctionGauge.Config<T> withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Class<T> getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Supplier<T> getSupplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @SuppressWarnings("unchecked")
        @Override
        public Class<FunctionGauge<T>> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public FunctionGauge<T> create(@NonNull final PlatformMetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
