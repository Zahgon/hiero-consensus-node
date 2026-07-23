// SPDX-License-Identifier: Apache-2.0
package com.swirlds.metrics.api;

import com.swirlds.base.ArgumentUtils;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * An instance of {@code MetricConfig} contains all configuration parameters needed to create a {@link Metric}.
 * <p>
 * This class is abstract and contains only common parameters. If you want to define the configuration for a specific
 * {@code Metric}, there are special purpose configuration objects (e.g. {@link Counter.Config}).
 * <p>
 * A {@code MetricConfig} should be used with {@link Metrics#getOrCreate(MetricConfig)} to create a new {@code Metric}
 * <p>
 * This class is immutable, changing a parameter creates a new instance.
 *
 * @param <T> the {@code Class} for which the configuration is
 */
@SuppressWarnings("removal")
public abstract class MetricConfig<T extends Metric, C extends MetricConfig<T, C>> {

    private static final int MAX_DESCRIPTION_LENGTH = 255;

    @NonNull
    private final String category;

    @NonNull
    private final String name;

    @NonNull
    private final String description;

    @NonNull
    private final String unit;

    @NonNull
    private final String format;

    /**
     * Constructor of {@code MetricConfig}
     *
     * @param category the kind of metric (metrics are grouped or filtered by this)
     * @param name     a short name for the metric
     * @param format   a string that can be passed to String.format() to format the metric
     * @throws NullPointerException     if one of the parameters is {@code null}
     * @throws IllegalArgumentException if one of the parameters is consists only of whitespaces
     */
    protected MetricConfig(@NonNull final String category, @NonNull final String name, @NonNull final String description, @NonNull final String unit, @NonNull final String format) {
        this.category = ArgumentUtils.throwArgBlank(category, "category");
        this.name = ArgumentUtils.throwArgBlank(name, "name");
        this.description = ArgumentUtils.throwArgBlank(description, "description");
        if (description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException("Description has " + description.length() + " characters, must not be longer than " + MAX_DESCRIPTION_LENGTH + " characters: " + description);
        }
        this.unit = Objects.requireNonNull(unit, "unit must not be null");
        this.format = ArgumentUtils.throwArgBlank(format, "format must not be null");
    }

    /**
     * Constructor of {@code MetricConfig}
     *
     * @param category      the kind of metric (metrics are grouped or filtered by this)
     * @param name          a short name for the metric
     * @param defaultFormat a string that can be passed to String.format() to format the metric
     * @throws IllegalArgumentException if one of the parameters is {@code null} or consists only of whitespaces
     */
    protected MetricConfig(@NonNull final String category, @NonNull final String name, @NonNull final String defaultFormat) {
        this(category, name, name, "", defaultFormat);
    }

    @NonNull
    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the {@link Metric#getDescription() Metric.description} in fluent style.
     *
     * @param description the description
     * @return a new configuration-object with updated {@code description}
     * @throws IllegalArgumentException if {@code description} is {@code null}, too long or consists only of
     *                                  whitespaces
     */
    @NonNull
    public abstract C withDescription(final String description);

    @NonNull
    public String getUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the {@link Metric#getUnit() Metric.unit} in fluent style.
     *
     * @param unit the unit
     * @return a new configuration-object with updated {@code unit}
     * @throws IllegalArgumentException if {@code unit} is {@code null}
     */
    @NonNull
    public abstract C withUnit(final String unit);

    @NonNull
    public String getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Class of the {@code Metric} that this configuration is meant for
     *
     * @return the {@code Class}
     */
    @NonNull
    public abstract Class<T> getResultClass();

    /**
     * Create a {@code Metric} using the given {@link MetricsFactory}
     * <p>
     * Implementation note: we use the double-dispatch pattern when creating a {@link Metric}. More details can be found
     * at {@link Metrics#getOrCreate(MetricConfig)}.
     *
     * @param factory the {@code MetricFactory}
     * @return the new {@code Metric}-instance
     */
    @NonNull
    public abstract T create(final MetricsFactory factory);

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Metric.DataType mapDataType(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
