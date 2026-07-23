// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.internal;

import com.swirlds.base.internal.impl.BaseExecutorFactoryImpl;
import com.swirlds.base.internal.impl.BaseScheduledExecutorService;
import com.swirlds.base.internal.observe.BaseExecutorObserver;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * This factory creates / provides executors for the base modules. The factory should only be used by code in the base
 * modules that highly needs an asynchronous executor. All executors that are created by this factory are daemon
 * threads and have a low priority.
 */
public interface BaseExecutorFactory {

    /**
     * Returns a {@link ScheduledExecutorService} that is based on a single thread.
     * Calling the method several times will always return the same instance.
     * @return the executor
     */
    @NonNull
    ScheduledExecutorService getScheduledExecutor();

    @NonNull
    default Future<Void> submit(@NonNull final Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default <V> Future<V> submit(@NonNull final Callable<V> task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default ScheduledFuture<Void> scheduleAtFixedRate(@NonNull final Runnable task, long initialDelay, long period, @NonNull final TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default ScheduledFuture<Void> schedule(@NonNull final Runnable command, final long delay, @NonNull final TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static ScheduledFuture<Void> wrap(@NonNull final ScheduledFuture<?> scheduledFuture) {
        return new ScheduledFuture<Void>() {

            @Override
            public long getDelay(TimeUnit unit) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int compareTo(Delayed o) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean cancel(boolean mayInterruptIfRunning) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isCancelled() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isDone() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Void get() throws InterruptedException, ExecutionException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Void get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    @NonNull
    static BaseExecutorFactory getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void addObserver(@NonNull final BaseExecutorObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void removeObserver(@NonNull final BaseExecutorObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
