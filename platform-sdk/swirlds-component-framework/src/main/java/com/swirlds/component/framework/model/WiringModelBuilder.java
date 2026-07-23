// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model;

import com.swirlds.base.time.Time;
import com.swirlds.component.framework.WiringConfig;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.Thread.UncaughtExceptionHandler;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ForkJoinPool;

/**
 * Builds a {@link WiringModel}.
 */
public class WiringModelBuilder {

    private boolean deterministicModeEnabled;

    private ForkJoinPool defaultPool = ForkJoinPool.commonPool();

    private boolean healthMonitorEnabled = true;

    private boolean hardBackpressureEnabled = false;

    private boolean jvmAnchorEnabled = false;

    private int healthMonitorCapacity = 500;

    private Duration healthMonitorPeriod = Duration.ofMillis(100);

    private Duration healthLogThreshold = Duration.ofSeconds(5);

    private Duration healthLogPeriod = Duration.ofMinutes(10);

    private final Metrics metrics;

    private final Time time;

    private Duration healthyReportThreshold = Duration.ofSeconds(1);

    private UncaughtExceptionHandler taskSchedulerExceptionHandler = null;

    @NonNull
    public static WiringModelBuilder create(final Metrics metrics, final Time time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor.
     *
     * @param metrics the metrics
     * @param time the time
     */
    private WiringModelBuilder(@NonNull final Metrics metrics, @NonNull final Time time) {
        this.metrics = Objects.requireNonNull(metrics);
        this.time = Objects.requireNonNull(time);
    }

    @NonNull
    public WiringModelBuilder withDefaultPool(@NonNull final ForkJoinPool defaultPool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder deterministic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder disableHealthMonitor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder enableHardBackpressure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder enableJvmAnchor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withHealthMonitorCapacity(final int healthMonitorCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withHealthMonitorPeriod(@NonNull final Duration healthMonitorPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withHealthLogThreshold(@NonNull final Duration healthThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withHealthLogPeriod(@NonNull final Duration healthLogPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withHealthyReportThreshold(@NonNull final Duration healthyReportThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withUncaughtExceptionHandler(@NonNull final UncaughtExceptionHandler taskSchedulerExceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public WiringModelBuilder withWiringConfig(@NonNull final WiringConfig wiringConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @NonNull
    public <T extends WiringModel> T build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    ForkJoinPool getDefaultPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isHealthMonitorEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isHardBackpressureEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isJvmAnchorEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int getHealthMonitorCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Duration getHealthMonitorPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Duration getHealthLogThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    Duration getHealthLogPeriod() {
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
    Duration getHealthyReportThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    UncaughtExceptionHandler getTaskSchedulerExceptionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
