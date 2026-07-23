// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import static java.util.concurrent.TimeUnit.NANOSECONDS;
import com.swirlds.base.utility.ToStringBuilder;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.hiero.base.concurrent.interrupt.InterruptableConsumer;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.consensus.concurrent.framework.QueueThread;
import org.hiero.consensus.concurrent.framework.StoppableThread;
import org.hiero.consensus.concurrent.framework.ThreadSeed;
import org.hiero.consensus.concurrent.framework.queue.AbstractBlockingQueue;

/**
 * Implements a thread that continuously takes elements from a queue and handles them.
 *
 * @param <T> the type of the item in the queue
 */
class QueueThreadImpl<T> extends AbstractBlockingQueue<T> implements QueueThread<T> {

    private final int bufferSize;

    private final List<T> buffer;

    private final InterruptableConsumer<T> handler;

    private final StoppableThread stoppableThread;

    private final AbstractQueueThreadConfiguration<?, T> configuration;

    /**
     * Incremented each time we timeout while waiting for work from the queue.
     */
    private final AtomicLong noWorkCount = new AtomicLong();

    /**
     * If not null, called periodically when the queue thread is idle.
     */
    private final InterruptableRunnable idleCallback;

    /**
     * If not null, called when a batch of work has been handled.
     */
    private final InterruptableRunnable batchHandledCallback;

    /**
     * The amount of time to wait for work.
     */
    private final Duration waitForWorkDuration;

    /**
     * <p>
     * All instances of this class should be created via the appropriate configuration object.
     * </p>
     *
     * <p>
     * Unlike previous iterations of this class, this constructor DOES NOT start the background handler thread. Call
     * {@link #start()} to start the handler thread.
     * </p>
     *
     * @param configuration the configuration object
     */
    public QueueThreadImpl(final AbstractQueueThreadConfiguration<?, T> configuration) {
        super(ThreadBuildingUtils.getOrBuildQueue(configuration));
        this.configuration = configuration;
        final int capacity = configuration.getCapacity();
        if (capacity > 0) {
            bufferSize = Math.min(capacity, configuration.getMaxBufferSize());
        } else {
            bufferSize = configuration.getMaxBufferSize();
        }
        buffer = new ArrayList<>(bufferSize);
        handler = configuration.getHandler();
        idleCallback = configuration.getIdleCallback();
        batchHandledCallback = configuration.getBatchHandledCallback();
        this.waitForWorkDuration = configuration.getWaitForWorkDuration();
        stoppableThread = configuration.setWork(this::doWork).setStopBehavior(configuration.getStopBehavior()).setFinalCycleWork(this::doFinalCycleWork).buildStoppableThread(false);
    }

    @SuppressWarnings("unchecked")
    public ThreadSeed buildSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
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
    public void join(final long millis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void join(final long millis, final int nanos) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean stop(final StopBehavior behavior) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean interrupt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Status getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHanging() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method is called over and over by the stoppable thread.
     */
    private void doWork() throws InterruptedException {
        drainTo(buffer, bufferSize);
        if (buffer.size() == 0) {
            final T item = waitForItem();
            if (item != null) {
                handler.accept(item);
                batchHandled();
            }
            return;
        }
        for (final T item : buffer) {
            handler.accept(item);
        }
        buffer.clear();
        batchHandled();
    }

    /**
     * This method is called whenever a batch of work is completed.
     */
    private void batchHandled() throws InterruptedException {
        if (batchHandledCallback != null) {
            batchHandledCallback.run();
        }
    }

    /**
     * Wait a while for the next item to become available and return it. If no item becomes available before a timeout
     * then return null.
     *
     * @throws InterruptedException if this method is interrupted during execution
     */
    private T waitForItem() throws InterruptedException {
        final T item = poll(waitForWorkDuration.toNanos(), NANOSECONDS);
        if (item == null) {
            noWorkCount.incrementAndGet();
            if (idleCallback != null) {
                idleCallback.run();
            }
        }
        return item;
    }

    @Override
    public void waitUntilNotBusy() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    private void doFinalCycleWork() throws InterruptedException {
        while (!isEmpty()) {
            drainTo(buffer, bufferSize);
            for (final T item : buffer) {
                handler.accept(item);
            }
            buffer.clear();
        }
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
