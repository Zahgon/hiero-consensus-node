// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.deterministic;

import static org.hiero.base.CompareTo.isGreaterThanOrEqualTo;
import com.swirlds.base.time.Time;
import com.swirlds.component.framework.model.TraceableWiringModel;
import com.swirlds.component.framework.model.internal.standard.AbstractHeartbeatScheduler;
import com.swirlds.component.framework.model.internal.standard.HeartbeatTask;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/**
 * A deterministic implementation of a heartbeat scheduler.
 */
public class DeterministicHeartbeatScheduler extends AbstractHeartbeatScheduler {

    /**
     * This maps from the period of the heartbeat to the list of heartbeats that want to be notified with that period.
     */
    private final Map<Duration, List<HeartbeatTask>> heartbeatsByPeriod = new HashMap<>();

    /**
     * The timestamps of the previous heartbeats sent for each group of heartbeats that subscribe to the same period.
     */
    private final Map<Duration, Instant> previousHeartbeats = new HashMap<>();

    /**
     * Constructor.
     *
     * @param model the wiring model containing this heartbeat scheduler
     * @param time provides wall clock time
     */
    public DeterministicHeartbeatScheduler(@NonNull final TraceableWiringModel model, @NonNull final Time time) {
        super(model, time);
    }

    public void tick() {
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
}
