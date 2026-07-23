// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.stream.internal;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import java.util.Queue;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.RunningHashable;
import org.hiero.consensus.concurrent.framework.QueueThread;
import org.hiero.consensus.event.stream.LinkedObjectStream;

/**
 * An object stream that takes all of its items and puts them into another object stream in an asynchronous thread.
 *
 * @param <T>
 * 		type of the objects
 */
public class QueueThreadObjectStream<T extends RunningHashable> implements LinkedObjectStream<T> {

    /**
     * use this for all logging, as controlled by the optional data/log4j2.xml file
     */
    private static final Logger logger = LogManager.getLogger(QueueThreadObjectStream.class);

    /**
     * the next stream in the flow
     */
    private final LinkedObjectStream<T> nextStream;

    private final QueueThread<T> queueThread;

    /**
     * This constructor is intentionally package private. All instances of this class should be created via
     * {@link QueueThreadObjectStreamConfiguration#build()}.
     *
     * @param configuration
     * 		the configuration object
     */
    QueueThreadObjectStream(final QueueThreadObjectStreamConfiguration<T> configuration) {
        this.nextStream = configuration.getForwardTo();
        queueThread = configuration.getQueueThreadConfiguration().setHandler(this::handle).build();
    }

    @Override
    public void setRunningHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handle the next item in the queue.
     */
    private final void handle(final T item) {
        nextStream.addObject(item);
    }

    @Override
    public void addObject(final T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pause() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void join() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void join(long millis) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void join(long millis, int nanos) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void interrupt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Queue<T> getQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
