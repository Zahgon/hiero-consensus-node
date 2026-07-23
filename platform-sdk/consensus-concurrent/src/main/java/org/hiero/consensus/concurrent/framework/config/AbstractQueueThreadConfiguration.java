// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.hiero.base.concurrent.interrupt.InterruptableConsumer;
import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.consensus.concurrent.framework.QueueThread;
import org.hiero.consensus.concurrent.framework.Stoppable;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * Boilerplate getters, setters, and configuration for queue thread configuration.
 *
 * @param <C> the type of the class extending this class
 * @param <T> the type of the objects in the queue
 */
public abstract class AbstractQueueThreadConfiguration<C extends AbstractQueueThreadConfiguration<C, T>, T> extends AbstractStoppableThreadConfiguration<C, InterruptableRunnable> {

    public static final int DEFAULT_CAPACITY = 100;

    public static final int DEFAULT_MAX_BUFFER_SIZE = 10_000;

    public static final int UNLIMITED_CAPACITY = -1;

    /**
     * The maximum capacity of the queue. If -1 then there is no maximum capacity.
     */
    private int capacity = DEFAULT_CAPACITY;

    /**
     * The maximum size of the buffer used to drain the queue.
     */
    private int maxBufferSize = DEFAULT_MAX_BUFFER_SIZE;

    /**
     * The method used to handle items from the queue.
     */
    private InterruptableConsumer<T> handler;

    /**
     * An initialized queue to use.
     */
    private BlockingQueue<T> queue;

    private QueueThreadMetricsConfiguration metricsConfiguration;

    /**
     * The callback to run periodically when the queue is idle.
     */
    private InterruptableRunnable idleCallback;

    /**
     * The callback to run whenever a batch of elements has been handled. No callback is called if the callback is
     * null.
     */
    private InterruptableRunnable batchHandledCallback;

    /**
     * When waiting for work, the amount of time to block.
     */
    private Duration waitForWorkDuration = Duration.ofMillis(10);

    protected AbstractQueueThreadConfiguration(final ThreadManager threadManager) {
        super(threadManager);
        // Queue threads are not interruptable by default
        setStopBehavior(Stoppable.StopBehavior.BLOCKING);
    }

    /**
     * Copy constructor.
     *
     * @param that the configuration to copy
     */
    protected AbstractQueueThreadConfiguration(final AbstractQueueThreadConfiguration<C, T> that) {
        super(that);
        this.capacity = that.capacity;
        this.maxBufferSize = that.maxBufferSize;
        this.handler = that.handler;
        this.queue = that.queue;
        this.metricsConfiguration = that.metricsConfiguration;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public abstract AbstractQueueThreadConfiguration<C, T> copy();

    public QueueThread<T> buildQueueThread(final boolean start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setCapacity(final int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setUnlimitedCapacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setMaxBufferSize(final int maxBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InterruptableConsumer<T> getHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setHandler(final InterruptableConsumer<T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setIdleCallback(@Nullable final InterruptableRunnable idleCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public InterruptableRunnable getIdleCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public InterruptableRunnable getBatchHandledCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setBatchHandledCallback(@Nullable final InterruptableRunnable batchHandledCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Duration getWaitForWorkDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setWaitForWorkDuration(@NonNull final Duration waitForWorkDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockingQueue<T> getQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setQueue(final BlockingQueue<T> queue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThreadMetricsConfiguration getMetricsConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public C setMetricsConfiguration(final QueueThreadMetricsConfiguration metricsConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
