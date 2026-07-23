// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.schedulers.builders.internal;

import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.DIRECT;
import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.DIRECT_THREADSAFE;
import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.NO_OP;
import com.swirlds.component.framework.counters.BackpressureObjectCounter;
import com.swirlds.component.framework.counters.MultiObjectCounter;
import com.swirlds.component.framework.counters.NoOpObjectCounter;
import com.swirlds.component.framework.counters.ObjectCounter;
import com.swirlds.component.framework.counters.StandardObjectCounter;
import com.swirlds.component.framework.model.TraceableWiringModel;
import com.swirlds.component.framework.schedulers.ExceptionHandlers;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerBuilder;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerConfiguration;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.lang.Thread.UncaughtExceptionHandler;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ForkJoinPool;
import java.util.function.ToLongFunction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A builder for {@link TaskScheduler}s.
 *
 * @param <OUT> the output type of the primary output wire for this task scheduler (use {@link Void} for a scheduler with
 *            no output)
 */
public abstract class AbstractTaskSchedulerBuilder<OUT> implements TaskSchedulerBuilder<OUT> {

    private static final Logger logger = LogManager.getLogger(AbstractTaskSchedulerBuilder.class);

    protected final TraceableWiringModel model;

    protected TaskSchedulerType type = TaskSchedulerType.SEQUENTIAL;

    protected final String name;

    protected long unhandledTaskCapacity = 1;

    protected boolean flushingEnabled = false;

    protected boolean squelchingEnabled = false;

    protected boolean externalBackPressure = false;

    protected ObjectCounter onRamp;

    protected ObjectCounter offRamp;

    protected ForkJoinPool pool;

    protected UncaughtExceptionHandler uncaughtExceptionHandler;

    protected String hyperlink;

    protected ToLongFunction<Object> dataCounter = data -> 1L;

    protected boolean unhandledTaskMetricEnabled = false;

    protected boolean inflightTaskMetricEnabled = false;

    protected boolean busyFractionMetricEnabled = false;

    protected Duration sleepDuration = Duration.ofNanos(100);

    protected final Metrics metrics;

    /**
     * Constructor.
     *
     * @param metrics the metrics
     * @param model           the wiring model
     * @param name            the name of the task scheduler. Used for metrics and debugging. Must be unique. Must only
     *                        contain alphanumeric characters and underscores.
     * @param defaultPool     the default fork join pool, if none is provided then this pool will be used
     */
    public AbstractTaskSchedulerBuilder(@NonNull final Metrics metrics, @NonNull final TraceableWiringModel model, @NonNull final String name, @NonNull final ForkJoinPool defaultPool) {
        this.metrics = Objects.requireNonNull(metrics);
        this.model = Objects.requireNonNull(model);
        // The reason why wire names have a restricted character set is because downstream consumers of metrics
        // are very fussy about what characters are allowed in metric names.
        if (!name.matches("^[a-zA-Z0-9_]*$")) {
            throw new IllegalArgumentException("Illegal name: \"" + name + "\". Task Schedulers name must only contain alphanumeric characters and underscores");
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("TaskScheduler name must not be empty");
        }
        this.name = name;
        this.pool = Objects.requireNonNull(defaultPool);
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> configure(@NonNull final TaskSchedulerConfiguration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withType(@NonNull final TaskSchedulerType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withUnhandledTaskCapacity(final long unhandledTaskCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withFlushingEnabled(final boolean requireFlushCapability) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withSquelchingEnabled(final boolean squelchingEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withOnRamp(@NonNull final ObjectCounter onRamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withOffRamp(@NonNull final ObjectCounter offRamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withExternalBackPressure(final boolean externalBackPressure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withSleepDuration(@NonNull final Duration backpressureSleepDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withUnhandledTaskMetricEnabled(final boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withInflightTaskMetricEnabled(final boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withBusyFractionMetricsEnabled(final boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withPool(@NonNull final ForkJoinPool pool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withUncaughtExceptionHandler(@NonNull final UncaughtExceptionHandler uncaughtExceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withHyperlink(@Nullable final String hyperlink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractTaskSchedulerBuilder<OUT> withDataCounter(@NonNull ToLongFunction<Object> counter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected UncaughtExceptionHandler buildUncaughtExceptionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected UncaughtExceptionHandler uncaughtExceptionHandlerOr(@NonNull final UncaughtExceptionHandler or) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected record Counters(@NonNull ObjectCounter onRamp, @NonNull ObjectCounter offRamp) {
    }

    @NonNull
    protected static ObjectCounter combineCounters(@Nullable final ObjectCounter innerCounter, @Nullable final ObjectCounter outerCounter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected Counters buildCounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
