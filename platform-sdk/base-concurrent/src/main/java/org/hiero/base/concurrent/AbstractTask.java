// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A unit of work that is processed by a task scheduler.
 */
public abstract class AbstractTask extends ForkJoinTask<Void> {

    /**
     * Counts outstanding dependencies. When it reaches 0, the task is ready to run.
     */
    private final AtomicInteger dependencyCount;

    /**
     * The fork join pool that will execute this task.
     */
    private final ForkJoinPool pool;

    /**
     * Constructor.
     *
     * @param pool            the fork join pool that will execute this task
     * @param dependencyCount the number of dependencies that must be satisfied before this task is eligible for
     *                        execution
     */
    protected AbstractTask(@NonNull final ForkJoinPool pool, final int dependencyCount) {
        this.pool = pool;
        this.dependencyCount = dependencyCount > 0 ? new AtomicInteger(dependencyCount) : null;
    }

    @Override
    public final Void getRawResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final void setRawResult(Void value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void send() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final boolean exec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implement this method in subclasses to run this task. If an exception occurs while
     * running the task, use {@link #completeExceptionally(Throwable)} to report it.
     *
     * @return true if this task is known to have been completed normally
     */
    protected abstract boolean onExecute() throws Exception;

    @Override
    public final void completeExceptionally(final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onException(final Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
