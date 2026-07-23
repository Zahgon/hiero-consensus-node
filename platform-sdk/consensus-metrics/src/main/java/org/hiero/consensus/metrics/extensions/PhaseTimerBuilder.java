// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.extensions;

import static com.swirlds.base.units.TimeUnit.UNIT_MICROSECONDS;
import com.swirlds.base.time.Time;
import com.swirlds.base.units.TimeUnit;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/**
 * A fluent style builder for a {@link PhaseTimer}.
 */
public class PhaseTimerBuilder<T extends Enum<T>> {

    private final Metrics metrics;

    private final Time time;

    private final Class<T> clazz;

    private final Set<T> phases;

    private final String metricsCategory;

    private String metricsNamePrefix;

    private T initialPhase;

    private boolean fractionMetricsEnabled = false;

    private boolean absoluteTimeMetricsEnabled = false;

    private TimeUnit absoluteUnit = UNIT_MICROSECONDS;

    /**
     * Create a new {@link PhaseTimerBuilder} instance.
     *
     * @param metrics         the metrics provider
     * @param time            the time provider
     * @param metricsCategory the metrics category
     * @param clazz           the enum class that describes the phases
     */
    public PhaseTimerBuilder(@NonNull final Metrics metrics, @NonNull final Time time, @NonNull final String metricsCategory, @NonNull final Class<T> clazz) {
        this.clazz = Objects.requireNonNull(clazz);
        this.metrics = Objects.requireNonNull(metrics);
        this.time = Objects.requireNonNull(time);
        this.metricsCategory = Objects.requireNonNull(metricsCategory);
        this.phases = EnumSet.allOf(Objects.requireNonNull(clazz));
        if (phases.isEmpty()) {
            throw new IllegalArgumentException("The enum class " + clazz.getName() + " has zero values.");
        }
        this.initialPhase = phases.iterator().next();
    }

    @NonNull
    public PhaseTimer<T> build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PhaseTimerBuilder<T> setMetricsNamePrefix(@NonNull final String metricsNamePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PhaseTimerBuilder<T> setInitialPhase(@NonNull final T initialPhase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PhaseTimerBuilder<T> enableFractionalMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PhaseTimerBuilder<T> enableAbsoluteTimeMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PhaseTimerBuilder<T> setAbsoluteUnit(@NonNull final TimeUnit absoluteUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Metrics getMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Time getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Set<T> getPhases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    String getMetricsCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    String getMetricsNamePrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    T getInitialPhase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean areFractionMetricsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean areAbsoluteTimeMetricsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    TimeUnit getAbsoluteUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
