// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics.cycle;

import com.swirlds.metrics.api.FloatFormats;
import com.swirlds.metrics.api.Metrics;
import java.util.Objects;
import java.util.function.BiFunction;
import org.hiero.consensus.metrics.IntegerPairAccumulator;

/**
 * A metric that is used to output a percentage 0-100%
 */
public class PercentageMetric {

    private static final String APPENDIX = " (%)";

    private static final int PERCENT = 100;

    private final IntegerPairAccumulator<Double> container;

    /**
     * @throws NullPointerException in case {@code name} parameter is {@code null}
     */
    protected PercentageMetric(final Metrics metrics, final String category, final String name, final String description, final BiFunction<Integer, Integer, Double> resultFunction) {
        Objects.requireNonNull(name, "name must not be null");
        container = metrics.getOrCreate(new IntegerPairAccumulator.Config<>(category, name + APPENDIX, Double.class, resultFunction).withDescription(description).withFormat(FloatFormats.FORMAT_3_1));
    }

    protected PercentageMetric(final Metrics metrics, final String category, final String name, final String description) {
        this(metrics, category, name, description, PercentageMetric::calculatePercentage);
    }

    protected void update(final int leftValue, final int rightValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double calculatePercentage(final int total, final int part) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
