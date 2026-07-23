// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics;

import static com.swirlds.metrics.api.Metric.ValueType.VALUE;
import com.swirlds.base.utility.ToStringBuilder;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.MetricType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.IntBinaryOperator;
import java.util.function.IntSupplier;

/**
 * An {@code IntegerPairAccumulator} accumulates two {@code int}-values, which can be updated atomically.
 * <p>
 * When reading the value of an {@code IntegerPairAccumulator}, both {@code ints} are combined.
 * <p>
 * An {@code IntegerAccumulator} is reset in regular intervals. The exact timing depends on the implementation.
 *
 * @param <T> The type of the combined value
 */
public interface IntegerPairAccumulator<T> extends Metric {

    BiFunction<Integer, Integer, Double> AVERAGE = (sum, count) -> {
        if (count == 0) {
            // avoid division by 0
            return 0.0;
        }
        return ((double) sum) / count;
    };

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
    @NonNull
    T get();

    /**
     * Returns the left {@code int}-value
     *
     * @return the left value
     */
    int getLeft();

    /**
     * Returns the right {@code int}-value
     *
     * @return the right value
     */
    int getRight();

    /**
     * Atomically updates the current values with the results of applying the {@code accumulators} of this
     * {@code IntegerPairAccumulator} to the current and given values.
     * <p>
     * The function is applied with the current values as their first argument, and the provided {@code leftValue} and
     * {@code rightValue }as the second arguments.
     *
     * @param leftValue  the value combined with the left {@code int}
     * @param rightValue the value combined with the right {@code int}
     */
    void update(final int leftValue, final int rightValue);

    /**
     * Configuration of a {@link IntegerPairAccumulator}
     */
    final class Config<T> extends PlatformMetricConfig<IntegerPairAccumulator<T>, Config<T>> {

        @NonNull
        private final Class<T> type;

        @NonNull
        private final BiFunction<Integer, Integer, T> resultFunction;

        @NonNull
        private final IntBinaryOperator leftAccumulator;

        @NonNull
        private final IntBinaryOperator rightAccumulator;

        @NonNull
        private final IntSupplier leftInitializer;

        @NonNull
        private final IntSupplier rightInitializer;

        private static final IntSupplier DEFAULT_INITIALIZER = () -> 0;

        /**
         * Constructor of {@code IntegerPairAccumulator.Config}
         * <p>
         * The accumulators are by default set to {@code Integer::sum}.
         *
         * @param category       the kind of metric (metrics are grouped or filtered by this)
         * @param name           a short name for the metric
         * @param type           the type of the values this {@code IntegerPairAccumulator} returns
         * @param resultFunction the function that is used to calculate the {@code IntegerAccumulator}'s value.
         * @throws IllegalArgumentException if one of the parameters is {@code null} or consists only of whitespaces
         */
        public Config(@NonNull final String category, @NonNull final String name, @NonNull final Class<T> type, @NonNull final BiFunction<Integer, Integer, T> resultFunction) {
            super(category, name, "%s");
            this.type = Objects.requireNonNull(type, "type must not be null");
            this.resultFunction = Objects.requireNonNull(resultFunction, "resultFunction must not be null");
            this.leftAccumulator = Integer::sum;
            this.rightAccumulator = Integer::sum;
            this.leftInitializer = DEFAULT_INITIALIZER;
            this.rightInitializer = DEFAULT_INITIALIZER;
        }

        /**
         * Constructor of {@code IntegerPairAccumulator.Config}
         * <p>
         * The accumulators are by default set to {@code Integer::sum}.
         *
         * @param category       the kind of metric (metrics are grouped or filtered by this)
         * @param name           a short name for the metric
         * @param description metric description
         * @param unit the unit for metric
         * @param format the format for metric
         * @param type           the type of the values this {@code IntegerPairAccumulator} returns
         * @param resultFunction the function that is used to calculate the {@code IntegerAccumulator}'s value.
         * @param leftAccumulator the leftAccumulator for metric
         * @param rightAccumulator the rightAccumulator for metric
         * @param leftInitializer the leftInitializer for metric
         * @param rightInitializer the rightInitializer for metric
         * @throws NullPointerException     if one of the parameters is {@code null}
         * @throws IllegalArgumentException if one of the parameters consists only of whitespaces
         */
        private Config(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format, @NonNull final Class<T> type, @NonNull final BiFunction<Integer, Integer, T> resultFunction, @NonNull final IntBinaryOperator leftAccumulator, @NonNull final IntBinaryOperator rightAccumulator, @NonNull final IntSupplier leftInitializer, @NonNull final IntSupplier rightInitializer) {
            super(category, name, description, unit, format);
            this.type = Objects.requireNonNull(type, "type");
            this.resultFunction = Objects.requireNonNull(resultFunction, "resultFunction must not be null");
            this.leftAccumulator = Objects.requireNonNull(leftAccumulator, "leftAccumulator must not be null");
            this.rightAccumulator = Objects.requireNonNull(rightAccumulator, "rightAccumulator must not be null");
            this.leftInitializer = Objects.requireNonNull(leftInitializer, "leftInitializer must not be null");
            this.rightInitializer = Objects.requireNonNull(rightInitializer, "rightInitializer must not be null");
        }

        @NonNull
        @Override
        public IntegerPairAccumulator.Config<T> withDescription(@NonNull final String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @Override
        public IntegerPairAccumulator.Config<T> withUnit(@NonNull final String unit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withFormat(@NonNull final String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Class<T> getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public BiFunction<Integer, Integer, T> getResultFunction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntBinaryOperator getLeftAccumulator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withLeftAccumulator(@NonNull final IntBinaryOperator leftAccumulator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntBinaryOperator getRightAccumulator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withRightAccumulator(@NonNull final IntBinaryOperator rightAccumulator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntSupplier getLeftInitializer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withLeftInitializer(@NonNull final IntSupplier leftInitializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withLeftInitialValue(final int leftInitialValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntSupplier getRightInitializer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withRightInitializer(@NonNull final IntSupplier rightInitializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public IntegerPairAccumulator.Config<T> withRightInitialValue(final int rightInitialValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        @SuppressWarnings("unchecked")
        @Override
        public Class<IntegerPairAccumulator<T>> getResultClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @NonNull
        public IntegerPairAccumulator<T> create(@NonNull final PlatformMetricsFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
