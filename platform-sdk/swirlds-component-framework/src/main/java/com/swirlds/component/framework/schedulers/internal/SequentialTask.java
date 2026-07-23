// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.schedulers.internal;

import com.swirlds.component.framework.counters.ObjectCounter;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Consumer;
import org.hiero.base.concurrent.AbstractTask;
import org.hiero.consensus.metrics.extensions.FractionalTimer;

/**
 * A task in a {@link SequentialTaskScheduler}.
 */
class SequentialTask extends AbstractTask {

    private Consumer<Object> handler;

    private Object data;

    private SequentialTask nextTask;

    private final ObjectCounter offRamp;

    private final FractionalTimer busyTimer;

    private final UncaughtExceptionHandler uncaughtExceptionHandler;

    /**
     * Constructor.
     *
     * @param pool                     the fork join pool that will execute tasks on this task scheduler
     * @param offRamp                  an object counter that is decremented when data is removed from the task
     *                                 scheduler
     * @param busyTimer                a timer that tracks the amount of time the task scheduler is busy
     * @param uncaughtExceptionHandler the uncaught exception handler
     * @param firstTask                true if this is the first task in the scheduler, false otherwise
     */
    SequentialTask(@NonNull final ForkJoinPool pool, @NonNull final ObjectCounter offRamp, @NonNull final FractionalTimer busyTimer, @NonNull final UncaughtExceptionHandler uncaughtExceptionHandler, final boolean firstTask) {
        super(pool, firstTask ? 1 : 2);
        this.offRamp = offRamp;
        this.busyTimer = busyTimer;
        this.uncaughtExceptionHandler = uncaughtExceptionHandler;
    }

    void send(@NonNull final SequentialTask nextTask, @NonNull final Consumer<Object> handler, @Nullable final Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean onExecute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onException(final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
