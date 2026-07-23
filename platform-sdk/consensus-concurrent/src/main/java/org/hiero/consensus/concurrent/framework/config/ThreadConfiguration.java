// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import java.util.concurrent.ThreadFactory;
import org.hiero.consensus.concurrent.framework.ThreadSeed;
import org.hiero.consensus.concurrent.manager.ThreadManager;

/**
 * This object is used to configure and build {@link Thread} instances.
 */
public class ThreadConfiguration extends AbstractThreadConfiguration<ThreadConfiguration> {

    /**
     * Build a new thread configuration with default values.
     *
     * @param threadManager
     * 		capable of building raw thread objects
     */
    public ThreadConfiguration(final ThreadManager threadManager) {
        super(threadManager);
    }

    /**
     * Copy constructor.
     *
     * @param that
     * 		the configuration to copy.
     */
    private ThreadConfiguration(final ThreadConfiguration that) {
        super(that);
    }

    @Override
    public ThreadConfiguration copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ThreadConfiguration captureThreadConfiguration(final ThreadManager threadManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ThreadConfiguration captureThreadConfiguration(final ThreadManager threadManager, final Thread thread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thread build(final boolean start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThreadFactory buildFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThreadSeed buildSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Runnable getRunnable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadConfiguration setRunnable(final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
