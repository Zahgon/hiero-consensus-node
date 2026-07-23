// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.manager;

import com.swirlds.base.state.LifecyclePhase;
import java.util.concurrent.ThreadFactory;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;

/**
 * A simple resource manager. The goal of this implementation is to create threads without complaining about lifecycle.
 * Eventually, this implementation should not be used in production code.
 */
public final class AdHocThreadManager implements ThreadManager {

    private static final AdHocThreadManager STATIC_THREAD_MANAGER = new AdHocThreadManager();

    public static ThreadManager getStaticThreadManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AdHocThreadManager() {
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Thread createThread(final ThreadGroup threadGroup, final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadFactory createThreadFactory(final String component, final String threadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LifecyclePhase getLifecyclePhase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
