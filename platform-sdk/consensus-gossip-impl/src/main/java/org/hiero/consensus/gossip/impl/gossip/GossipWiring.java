// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip;

import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.wires.input.BindableInputWire;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.input.NoInput;
import com.swirlds.component.framework.wires.output.OutputWire;
import com.swirlds.component.framework.wires.output.StandardOutputWire;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import org.hiero.consensus.gossip.config.GossipWiringConfig;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.gossip.SyncProgress;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.status.PlatformStatus;

/**
 * Wiring for gossip.
 */
public class GossipWiring {

    /**
     * The wiring model for this node.
     */
    private final WiringModel model;

    /**
     * The task scheduler for the gossip component.
     */
    private final TaskScheduler<Void> scheduler;

    /**
     * Events to be gossiped are sent here.
     */
    private final BindableInputWire<PlatformEvent, Void> eventInput;

    /**
     * Event window updates are sent here.
     */
    private final BindableInputWire<EventWindow, Void> eventWindowInput;

    /**
     * Events received through gossip are sent out over this wire.
     */
    private final StandardOutputWire<PlatformEvent> eventOutput;

    /**
     * Average sync lag is reported over this wire
     */
    private final StandardOutputWire<SyncProgress> syncProgressOutput;

    /**
     * This wire is used to start gossip.
     */
    private final BindableInputWire<NoInput, Void> startInput;

    /**
     * This wire is used to stop gossip.
     */
    private final BindableInputWire<NoInput, Void> stopInput;

    /**
     * This wire is used to clear internal gossip state.
     */
    private final BindableInputWire<NoInput, Void> clearInput;

    /**
     * This wire is used to tell gossip the health of the system, carries the duration that the system has been in an
     * unhealthy state.
     */
    private final BindableInputWire<Duration, Void> systemHealthInput;

    /**
     * This wire is used to tell gossip the status of the platform.
     */
    private final BindableInputWire<PlatformStatus, Void> platformStatusInput;

    /**
     * This wire is used to pause gossip.
     */
    private final BindableInputWire<NoInput, Void> pauseInput;

    /**
     * This wire is used to resume gossip.
     */
    private final BindableInputWire<NoInput, Void> resumeInput;

    public GossipWiring(@NonNull final Configuration configuration, @NonNull final WiringModel model) {
        this.model = model;
        scheduler = model.<Void>schedulerBuilder("gossip").configure(configuration.getConfigData(GossipWiringConfig.class).gossip()).build();
        eventInput = scheduler.buildInputWire("events to gossip");
        eventWindowInput = scheduler.buildInputWire("event window");
        eventOutput = scheduler.buildSecondaryOutputWire();
        syncProgressOutput = scheduler.buildSecondaryOutputWire();
        startInput = scheduler.buildInputWire("start");
        stopInput = scheduler.buildInputWire("stop");
        clearInput = scheduler.buildInputWire("clear");
        systemHealthInput = scheduler.buildInputWire("health info");
        platformStatusInput = scheduler.buildInputWire("PlatformStatus");
        pauseInput = scheduler.buildInputWire("pause");
        resumeInput = scheduler.buildInputWire("resume");
    }

    public void bind(@NonNull final Gossip gossip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<PlatformEvent> getEventInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<EventWindow> getEventWindowInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public OutputWire<PlatformEvent> getEventOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OutputWire<SyncProgress> getSyncProgressOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<NoInput> getStartInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<NoInput> getStopInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<NoInput> pauseInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<NoInput> resumeInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<NoInput> getClearInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<Duration> getSystemHealthInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public InputWire<PlatformStatus> getPlatformStatusInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
