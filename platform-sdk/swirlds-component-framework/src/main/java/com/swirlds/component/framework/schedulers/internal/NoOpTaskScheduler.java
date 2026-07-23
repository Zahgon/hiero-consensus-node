// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.schedulers.internal;

import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerBuilder.UNLIMITED_CAPACITY;
import com.swirlds.component.framework.model.TraceableWiringModel;
import com.swirlds.component.framework.schedulers.ExceptionHandlers;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.component.framework.wires.input.BindableInputWire;
import com.swirlds.component.framework.wires.input.NoOpInputWire;
import com.swirlds.component.framework.wires.output.NoOpOutputWire;
import com.swirlds.component.framework.wires.output.StandardOutputWire;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * A no-op task scheduler that does nothing.
 *
 * @param <OUT> the output type of the scheduler (use {@link Void} for a task scheduler with no output type). This is
 *              just to appease the compiler, as this scheduler never produces output.
 */
public class NoOpTaskScheduler<OUT> extends TaskScheduler<OUT> {

    private final TraceableWiringModel model;

    /**
     * Constructor.
     *
     * @param model             the wiring model containing this task scheduler
     * @param name              the name of the task scheduler
     * @param type              the type of task scheduler
     * @param flushEnabled      if true, then {@link #flush()} will be enabled, otherwise it will throw.
     * @param squelchingEnabled if true, then squelching will be enabled, otherwise trying to squelch will throw.
     */
    public NoOpTaskScheduler(@NonNull final TraceableWiringModel model, @NonNull final String name, @NonNull final TaskSchedulerType type, final boolean flushEnabled, final boolean squelchingEnabled) {
        super(model, name, type, ExceptionHandlers.NOOP_UNCAUGHT_EXCEPTION, flushEnabled, squelchingEnabled, false);
        this.model = Objects.requireNonNull(model);
    }

    @Override
    public long getUnprocessedTaskCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void put(@NonNull final Consumer<Object> handler, @NonNull final Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean offer(@NonNull final Consumer<Object> handler, @NonNull final Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void inject(@NonNull final Consumer<Object> handler, @NonNull final Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    protected StandardOutputWire<OUT> buildPrimaryOutputWire(@NonNull final TraceableWiringModel model, @NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> StandardOutputWire<T> buildSecondaryOutputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <I> BindableInputWire<I, OUT> buildInputWire(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
