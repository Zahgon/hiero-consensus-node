// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.manager;

import com.swirlds.base.state.LifecyclePhase;
import java.util.concurrent.ThreadFactory;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;

/**
 * A standard implementation of a {@link ThreadManager}. Will not permit threads to be created
 * until {@link #start()} is called.
 */
public class StandardThreadManager implements ThreadManager {

    private LifecyclePhase phase = LifecyclePhase.NOT_STARTED;

    @Override
    public Thread createThread(final ThreadGroup threadGroup, final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadFactory createThreadFactory(final String component, final String threadName) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public LifecyclePhase getLifecyclePhase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
