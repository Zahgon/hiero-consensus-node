// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pces.impl.replayer;

import static com.swirlds.component.framework.model.diagram.HyperlinkBuilder.platformCoreHyperlink;
import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.DIRECT;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.wires.input.BindableInputWire;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.input.NoInput;
import com.swirlds.component.framework.wires.output.OutputWire;
import com.swirlds.component.framework.wires.output.StandardOutputWire;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.io.IOIterator;
import org.hiero.consensus.model.event.PlatformEvent;

/**
 * The wiring for the {@link PcesReplayer}.
 *
 * @param pcesIteratorInputWire       the input wire for the iterator of events to replay
 * @param doneStreamingPcesOutputWire the output wire which indicates that PCES replay is complete
 * @param eventOutput                 the secondary output wire, for events to be passed into the intake pipeline during
 *                                    replay
 */
public record PcesReplayerWiring(@NonNull InputWire<IOIterator<PlatformEvent>> pcesIteratorInputWire, @NonNull OutputWire<NoInput> doneStreamingPcesOutputWire, @NonNull StandardOutputWire<PlatformEvent> eventOutput) {

    @NonNull
    public static PcesReplayerWiring create(@NonNull final WiringModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bind(@NonNull final PcesReplayer pcesReplayer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
