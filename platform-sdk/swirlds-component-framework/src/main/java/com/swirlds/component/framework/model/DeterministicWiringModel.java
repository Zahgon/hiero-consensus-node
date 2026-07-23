// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model;

import com.swirlds.base.time.Time;
import com.swirlds.component.framework.model.internal.deterministic.DeterministicHeartbeatScheduler;
import com.swirlds.component.framework.model.internal.deterministic.DeterministicTaskSchedulerBuilder;
import com.swirlds.component.framework.schedulers.ExceptionHandlers;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerBuilder;
import com.swirlds.component.framework.wires.output.NoOpOutputWire;
import com.swirlds.component.framework.wires.output.OutputWire;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.lang.Thread.UncaughtExceptionHandler;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * A deterministic implementation of a wiring model. Suitable for testing, not intended for production use cases.
 */
public class DeterministicWiringModel extends TraceableWiringModel {

    /**
     * Metrics instance used to report status.
     */
    private final Metrics metrics;

    /**
     * Work that we will perform in the current cycle.
     */
    private List<Runnable> currentCycleWork = new ArrayList<>();

    /**
     * Work that we will perform in the next cycle.
     */
    private List<Runnable> nextCycleWork = new ArrayList<>();

    private final DeterministicHeartbeatScheduler heartbeatScheduler;

    private final UncaughtExceptionHandler taskSchedulerExceptionHandler;

    private boolean isRunning = false;

    /**
     * Constructor.
     *
     * @param metrics the metrics
     * @param time the time
     * @param taskSchedulerExceptionHandler the global {@link UncaughtExceptionHandler}
     */
    DeterministicWiringModel(@NonNull final Metrics metrics, @NonNull final Time time, @Nullable final UncaughtExceptionHandler taskSchedulerExceptionHandler) {
        super(false);
        this.metrics = Objects.requireNonNull(metrics);
        this.heartbeatScheduler = new DeterministicHeartbeatScheduler(this, time);
        this.taskSchedulerExceptionHandler = taskSchedulerExceptionHandler;
    }

    public void tick() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Submit a unit of work to be performed.
     *
     * @param work the work to be performed
     */
    private void submitWork(@NonNull final Runnable work) {
        // Work is never handled in the same cycle as when it is submitted.
        nextCycleWork.add(work);
    }

    @NonNull
    @Override
    public <O> TaskSchedulerBuilder<O> schedulerBuilder(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public OutputWire<Instant> buildHeartbeatWire(@NonNull final Duration period) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public OutputWire<Duration> getHealthMonitorWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Duration getUnhealthyDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the uncaught exception handler for task schedulers if it has been set, otherwise return a default
     *
     * @return the uncaught exception handler
     */
    @NonNull
    private UncaughtExceptionHandler getUncaughtExceptionHandler() {
        return Optional.ofNullable(taskSchedulerExceptionHandler).orElse(ExceptionHandlers.RETHROW_UNCAUGHT_EXCEPTION);
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPendingWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doAllWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
