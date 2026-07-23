// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.standard;

import static com.swirlds.component.framework.model.diagram.HyperlinkBuilder.platformCommonHyperlink;
import com.swirlds.base.time.Time;
import com.swirlds.component.framework.model.TraceableWiringModel;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.component.framework.wires.output.OutputWire;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.Thread.UncaughtExceptionHandler;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hiero.base.utility.InstantUtils;

/**
 * A scheduler that produces heartbeats at a specified rate.
 */
public abstract class AbstractHeartbeatScheduler {

    /**
     * Name used by the heartbeat task scheduler
     */
    public static final String HEARTBEAT_SCHEDULER_NAME = "Heartbeat";

    private final TraceableWiringModel model;

    protected final Time time;

    protected final List<HeartbeatTask> tasks = new ArrayList<>();

    protected boolean started;

    /**
     * Constructor.
     *
     * @param model the wiring model containing this heartbeat scheduler
     * @param time  provides wall clock time
     */
    public AbstractHeartbeatScheduler(@NonNull final TraceableWiringModel model, @NonNull final Time time) {
        this.model = Objects.requireNonNull(model);
        this.time = Objects.requireNonNull(time);
        model.registerVertex(HEARTBEAT_SCHEDULER_NAME, TaskSchedulerType.SEQUENTIAL, platformCommonHyperlink(AbstractHeartbeatScheduler.class), false);
    }

    @NonNull
    public OutputWire<Instant> buildHeartbeatWire(@NonNull final Duration period, @NonNull final UncaughtExceptionHandler exceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Start the heartbeats.
     */
    public abstract void start();

    /**
     * Stop the heartbeats.
     */
    public abstract void stop();
}
