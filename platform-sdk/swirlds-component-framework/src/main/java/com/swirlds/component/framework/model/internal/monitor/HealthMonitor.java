// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.monitor;

import static java.util.Objects.isNull;
import static org.hiero.base.CompareTo.isGreaterThan;
import static org.hiero.base.CompareTo.isGreaterThanOrEqualTo;
import com.swirlds.base.time.Time;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerBuilder;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Monitors the health of a wiring model. A healthy wiring model is a model without too much work backed up in queues.
 * An unhealthy wiring model is a model with at least one queue that is backed up with too much work.
 */
public class HealthMonitor {

    /**
     * A list of task schedulers without unlimited capacities.
     */
    private final List<TaskScheduler<?>> schedulers;

    /**
     * Corresponds to the schedulers list. The instant at the index of a scheduler indicates the last timestamp at which
     * that scheduler was observed to be in a healthy state.
     */
    private final List<Instant> lastHealthyTimes = new ArrayList<>();

    /**
     * The previous value returned by {@link #checkSystemHealth(Instant)}. Used to avoid sending repeat output.
     */
    private Duration previouslyReportedDuration = Duration.ZERO;

    /**
     * Metrics for the health monitor.
     */
    private final HealthMonitorMetrics metrics;

    /**
     * Logs health issues.
     */
    private final HealthMonitorLogger logger;

    /**
     * The longest duration that any single scheduler has been concurrently unhealthy.
     */
    private final AtomicReference<Duration> longestUnhealthyDuration = new AtomicReference<>(Duration.ZERO);

    /**
     * How long between two consecutive reports when the system is healthy.
     */
    public final Duration healthyReportThreshold;

    /**
     * Marks the time of the last transition to a healthy state,
     *  It is used to continue reporting a health sate even if there are no changes in status.
     *  It gets reset to the current time every {@code healthyReportThreshold},
     *  if the health monitor continues to register a healthy state.
     */
    private Instant lastHealthyTransitionTime = null;

    /**
     * Constructor.
     *
     * @param metrics the metrics
     * @param time  the time
     * @param schedulers the task schedulers to monitor
     * @param healthLogThreshold the amount of time that must pass before we start logging health information
     * @param healthLogPeriod the period at which we log health information
     * @param healthyReportThreshold How long between two consecutive reports when the system is healthy.
     */
    public HealthMonitor(@NonNull final Metrics metrics, @NonNull final Time time, @NonNull final List<TaskScheduler<?>> schedulers, @NonNull final Duration healthLogThreshold, @NonNull final Duration healthLogPeriod, @NonNull final Duration healthyReportThreshold) {
        this.metrics = new HealthMonitorMetrics(metrics, healthLogThreshold);
        this.schedulers = new ArrayList<>();
        this.healthyReportThreshold = healthyReportThreshold;
        for (final TaskScheduler<?> scheduler : schedulers) {
            if (scheduler.getCapacity() != TaskSchedulerBuilder.UNLIMITED_CAPACITY) {
                this.schedulers.add(Objects.requireNonNull(scheduler));
                lastHealthyTimes.add(null);
            }
        }
        logger = new HealthMonitorLogger(time, this.schedulers, healthLogThreshold, healthLogPeriod);
    }

    @Nullable
    public Duration checkSystemHealth(@NonNull final Instant now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Duration getUnhealthyDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
