// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import org.hiero.base.concurrent.interrupt.InterruptableRunnable;
import org.hiero.consensus.concurrent.framework.StoppableThread;
import org.hiero.consensus.concurrent.framework.TypedStoppableThread;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * An object responsible for configuring and constructing {@link StoppableThread}s.
 *
 * @param <T>
 * 		the type of instance that will do work
 */
public class StoppableThreadConfiguration<T extends InterruptableRunnable> extends AbstractStoppableThreadConfiguration<StoppableThreadConfiguration<T>, T> {

    /**
     * Build a new stoppable thread configuration with default values.
     *
     * @param threadManager
     * 		responsible for creating threads
     */
    public StoppableThreadConfiguration(final ThreadManager threadManager) {
        super(threadManager);
    }

    /**
     * Copy constructor.
     *
     * @param that
     * 		the configuration to copy.
     */
    private StoppableThreadConfiguration(final StoppableThreadConfiguration<T> that) {
        super(that);
    }

    public StoppableThreadConfiguration<T> copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypedStoppableThread<T> build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypedStoppableThread<T> build(final boolean start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StoppableThreadConfiguration<T> setWork(final T work) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InterruptableRunnable getFinalCycleWork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StoppableThreadConfiguration<T> setFinalCycleWork(final InterruptableRunnable finalCycleWork) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
