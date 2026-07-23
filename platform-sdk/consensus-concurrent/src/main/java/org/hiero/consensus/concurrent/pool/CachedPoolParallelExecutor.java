// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.pool;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.hiero.base.concurrent.ThrowingRunnable;
import org.hiero.consensus.concurrent.framework.Stoppable;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * An implementation that uses a CachedThreadPool to execute parallel tasks
 */
public class CachedPoolParallelExecutor implements ParallelExecutor, Stoppable {

    private static final Runnable NOOP = () -> {
    };

    /**
     * The thread pool used by this class.
     */
    private ExecutorService threadPool;

    private boolean immutable = false;

    private final ThreadFactory factory;

    /**
     * @param threadManager responsible for managing thread lifecycles
     * @param name          the name given to the threads in the pool
     */
    public CachedPoolParallelExecutor(@NonNull final ThreadManager threadManager, final String name) {
        factory = threadManager.createThreadFactory("parallel-executor", name);
    }

    @Override
    public boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean stop(StopBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void join() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void join(long millis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void join(long millis, int nanos) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T doParallelWithHandler(final Runnable errorHandler, final Callable<T> foregroundTask, final ThrowingRunnable... backgroundTasks) throws ParallelExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
