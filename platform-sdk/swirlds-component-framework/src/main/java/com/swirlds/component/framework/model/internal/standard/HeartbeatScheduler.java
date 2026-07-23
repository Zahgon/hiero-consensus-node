// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.standard;

import com.swirlds.base.time.Time;
import com.swirlds.component.framework.model.StandardWiringModel;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.hiero.base.utility.InstantUtils;

/**
 * A scheduler that produces heartbeats at a specified rate.
 */
public class HeartbeatScheduler extends AbstractHeartbeatScheduler {

    private final ScheduledExecutorService timer = Executors.newSingleThreadScheduledExecutor();

    /**
     * Constructor.
     *
     * @param model the wiring model containing this heartbeat scheduler
     * @param time  provides wall clock time
     */
    public HeartbeatScheduler(@NonNull final StandardWiringModel model, @NonNull final Time time) {
        super(model, time);
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
