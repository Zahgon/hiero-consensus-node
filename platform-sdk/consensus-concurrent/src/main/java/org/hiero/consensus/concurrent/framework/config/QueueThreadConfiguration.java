// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import org.hiero.base.concurrent.interrupt.InterruptableConsumer;
import org.hiero.consensus.concurrent.framework.QueueThread;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * An object used to configure and build {@link QueueThread}s.
 *
 * @param <T>
 * 		the type held by the queue
 */
public class QueueThreadConfiguration<T> extends AbstractQueueThreadConfiguration<QueueThreadConfiguration<T>, T> {

    /**
     * Build a new queue thread configuration with default values.
     *
     * @param threadManager
     * 		responsible for the creation and management of the thread used by this object
     */
    public QueueThreadConfiguration(final ThreadManager threadManager) {
        super(threadManager);
    }

    /**
     * Copy constructor.
     *
     * @param that
     * 		the configuration to copy.
     */
    public QueueThreadConfiguration(final QueueThreadConfiguration<T> that) {
        super(that);
    }

    @Override
    public QueueThreadConfiguration<T> copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThread<T> build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueThread<T> build(final boolean start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueueThreadConfiguration<T> setHandler(final InterruptableConsumer<T> handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InterruptableConsumer<T> getHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
