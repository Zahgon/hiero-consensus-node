// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.futures;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static org.hiero.base.StackTrace.getStackTrace;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * A lightweight implementation of a {@link Future}.
 *
 * @param <T>
 * 		the object type returned by the Future
 */
public class StandardFuture<T> implements Future<T> {

    private static final Logger logger = LogManager.getLogger(StandardFuture.class);

    private final CountDownLatch latch;

    private final CompletionCallback<T> completionCallback;

    private final CancellationCallback cancellationCallback;

    private T value;

    private boolean cancelled;

    private Throwable exception;

    /**
     * A callback for when the future has been completed.
     *
     * @param <T>
     * 		the type of object held by the future
     */
    @FunctionalInterface
    public interface CompletionCallback<T> {

        void futureIsComplete(final T value);
    }

    /**
     * A callback for when the future is cancelled.
     */
    @FunctionalInterface
    public interface CancellationCallback {

        /**
         * This method is called when a future is cancelled.
         *
         * @param interrupt
         * 		if there is a thread computing the value of the future,
         * 		this specifies if that thread should be interrupted
         * @param exception
         * 		the exception that caused this future to be cancelled,
         * 		or null if this future was cancelled without an exception.
         */
        void futureIsCancelled(final boolean interrupt, final Throwable exception);
    }

    /**
     * Create a new {@link Future}.
     */
    public StandardFuture() {
        latch = new CountDownLatch(1);
        cancellationCallback = null;
        completionCallback = null;
    }

    /**
     * Create a new future that is instantly completed. More efficient than creating a future and then calling
     * complete if the completion value is already known.
     *
     * @param value
     * 		the computed result
     */
    public StandardFuture(final T value) {
        latch = null;
        cancellationCallback = null;
        completionCallback = null;
        this.value = value;
    }

    /**
     * Create a new {@link Future}.
     *
     * @param cancellationCallback
     * 		if not null, this method will be called if the future is cancelled
     */
    public StandardFuture(final CancellationCallback cancellationCallback) {
        this(null, cancellationCallback);
    }

    /**
     * Create a new {@link Future}.
     *
     * @param completionCallback
     * 		if not null, this method will be called if the future is completed
     */
    public StandardFuture(final CompletionCallback<T> completionCallback) {
        this(completionCallback, null);
    }

    /**
     * Create a new {@link Future}.
     *
     * @param completionCallback
     * 		if not null, this method will be called if the future is completed
     * @param cancellationCallback
     * 		if not null, this method will be called if the future is cancelled
     */
    public StandardFuture(final CompletionCallback<T> completionCallback, final CancellationCallback cancellationCallback) {
        this.latch = new CountDownLatch(1);
        this.cancellationCallback = cancellationCallback;
        this.completionCallback = completionCallback;
    }

    @Override
    public synchronized boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getAndRethrow() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("NullableProblems")
    @Override
    public T get(final long timeout, final TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getAndRethrow(final long timeout, final TimeUnit unit) throws InterruptedException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected T getRawValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void complete(final T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized boolean cancel(final boolean mayInterruptIfRunning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cancelWithError(final Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void cancelWithError(final boolean mayInterruptIfRunning, final Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
