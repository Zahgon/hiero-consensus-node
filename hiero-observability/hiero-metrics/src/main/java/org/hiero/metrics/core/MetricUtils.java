// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.function.DoubleSupplier;
import java.util.function.LongSupplier;
import java.util.regex.Pattern;

/**
 * Utility class for metrics-related operations.
 */
public final class MetricUtils {

    /**
     * Regex for validating metric name, unit and label names.
     */
    public static final String NAME_UNIT_LABEL_REGEX = "^[a-zA-Z][a-zA-Z0-9_]*$";

    private static final Pattern NAME_UNIT_LABEL_PATTERN = Pattern.compile(NAME_UNIT_LABEL_REGEX);

    public static final DoubleSupplier DOUBLE_ZERO_INIT = () -> 0.0;

    public static final LongSupplier LONG_ZERO_INIT = () -> 0L;

    private MetricUtils() {
    }

    public static String validateMetricNameCharacters(String metricName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String validateUnitNameCharacters(String unitName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String validateLabelNameCharacters(String labelName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String validateNameCharacters(Pattern pattern, String name) {
        MetricUtils.throwArgBlank(name, "name");
        if (!pattern.matcher(name).matches()) {
            throw new IllegalArgumentException("Name contains illegal character: " + name + ". Required pattern is " + pattern.pattern());
        }
        return name;
    }

    public static <T> List<T> load(Class<T> serviceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String throwArgBlank(@NonNull final String argument, @NonNull final String argumentName) throws NullPointerException, IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static LongSupplier asSupplier(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static DoubleSupplier asSupplier(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
