// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.wires.input;

import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * An object that can insert work to be handled by a {@link TaskScheduler}.
 *
 * @param <IN> the type of data that passes into the wire
 */
public abstract class InputWire<IN> {

    private final TaskSchedulerInput<?> taskSchedulerInput;

    private Consumer<Object> handler;

    private final String name;

    private final String taskSchedulerName;

    private final TaskSchedulerType taskSchedulerType;

    /**
     * Constructor.
     *
     * @param taskScheduler the scheduler to insert data into
     * @param name          the name of the input wire
     */
    protected InputWire(@NonNull final TaskScheduler<?> taskScheduler, @NonNull final String name) {
        this.taskSchedulerInput = Objects.requireNonNull(taskScheduler);
        this.name = Objects.requireNonNull(name);
        this.taskSchedulerName = taskScheduler.getName();
        this.taskSchedulerType = taskScheduler.getType();
    }

    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String getTaskSchedulerName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TaskSchedulerType getTaskSchedulerType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(@NonNull final IN data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean offer(@NonNull final IN data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void inject(@NonNull final IN data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setHandler(@NonNull final Consumer<Object> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
