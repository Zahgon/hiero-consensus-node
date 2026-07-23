// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.schedulers.internal;

import com.swirlds.base.state.Startable;
import com.swirlds.base.state.Stoppable;
import com.swirlds.component.framework.counters.ObjectCounter;
import com.swirlds.component.framework.model.TraceableWiringModel;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Consumer;
import java.util.function.ToLongFunction;
import org.hiero.consensus.metrics.extensions.FractionalTimer;

/**
 * A scheduler that performs work sequentially on a dedicated thread. This class has very similar semantics to
 * {@link DirectTaskScheduler}, except that work is done on a thread instead of on a fork join pool.
 *
 * @param <OUT> the type of the primary output wire
 */
public class SequentialThreadTaskScheduler<OUT> extends TaskScheduler<OUT> implements Startable, Stoppable {

    /**
     * This task is meant to unblock tasks list take() operation in case the stop signal is received.
     */
    private static final SequentialThreadTask POISON_PILL = new SequentialThreadTask(o -> {
    }, new Object());

    public static final String THREAD_NAME_PREFIX = "<scheduler ";

    public static final String THREAD_NAME_SUFFIX = ">";

    private final ObjectCounter onRamp;

    private final ObjectCounter offRamp;

    private final ToLongFunction<Object> dataCounter;

    private final FractionalTimer busyTimer;

    private final long capacity;

    private final BlockingQueue<SequentialThreadTask> tasks = new LinkedBlockingQueue<>();

    private static final int BUFFER_SIZE = 1024;

    private volatile boolean alive = true;

    private final Thread thread;

    /**
     * Constructor.
     *
     * @param model                    the wiring model containing this task scheduler
     * @param name                     the name of the task scheduler
     * @param uncaughtExceptionHandler the handler to call when an exception is thrown by a task.
     *                                   In this scheduler, the handler is executed immediately after the task that throws the exception.
     * @param onRamp                   the counter to increment when a task is added to the queue
     * @param offRamp                  the counter to decrement when a task is removed from the queue
     * @param dataCounter              the function to weight input data objects for health monitoring
     * @param busyTimer                the timer to activate when a task is being handled
     * @param capacity                 the maximum desired capacity for this task scheduler
     * @param flushEnabled             if true, then {@link #flush()} will be enabled, otherwise it will throw.
     * @param squelchingEnabled        if true, then squelching will be enabled, otherwise trying to squelch will throw
     * @param insertionIsBlocking      when data is inserted into this task scheduler, will it block until capacity is
     *                                 available?
     */
    public SequentialThreadTaskScheduler(@NonNull final TraceableWiringModel model, @NonNull final String name, @NonNull final UncaughtExceptionHandler uncaughtExceptionHandler, @NonNull final ObjectCounter onRamp, @NonNull final ObjectCounter offRamp, @NonNull final ToLongFunction<Object> dataCounter, @NonNull final FractionalTimer busyTimer, final long capacity, final boolean flushEnabled, final boolean squelchingEnabled, final boolean insertionIsBlocking) {
        super(model, name, TaskSchedulerType.SEQUENTIAL_THREAD, uncaughtExceptionHandler, flushEnabled, squelchingEnabled, insertionIsBlocking);
        this.onRamp = Objects.requireNonNull(onRamp);
        this.offRamp = Objects.requireNonNull(offRamp);
        this.dataCounter = dataCounter;
        this.busyTimer = Objects.requireNonNull(busyTimer);
        this.capacity = capacity;
        thread = new Thread(this::run, THREAD_NAME_PREFIX + name + THREAD_NAME_SUFFIX);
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

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Take work off of the queue and handle it.
     */
    private void run() {
        final List<SequentialThreadTask> buffer = new ArrayList<>(BUFFER_SIZE);
        while (alive) {
            if (tasks.drainTo(buffer, BUFFER_SIZE) == 0) {
                try {
                    final SequentialThreadTask task = tasks.take();
                    buffer.add(task);
                } catch (final InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            busyTimer.activate();
            for (final SequentialThreadTask task : buffer) {
                if (!alive) {
                    break;
                }
                try {
                    task.handle();
                } catch (final Throwable t) {
                    getUncaughtExceptionHandler().uncaughtException(thread, t);
                } finally {
                    offRamp.offRamp(dataCounter.applyAsLong(task.data()));
                }
            }
            busyTimer.deactivate();
            buffer.clear();
        }
    }
}
