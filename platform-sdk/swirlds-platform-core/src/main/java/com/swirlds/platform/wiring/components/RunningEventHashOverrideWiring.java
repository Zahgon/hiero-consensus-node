// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.wiring.components;

import static com.swirlds.component.framework.model.diagram.HyperlinkBuilder.platformCoreHyperlink;
import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.DIRECT_THREADSAFE;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.wires.input.BindableInputWire;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.output.OutputWire;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.stream.RunningEventHashOverride;

/**
 * A wiring object for distributing {@link RunningEventHashOverride}s
 *
 * @param runningHashUpdateInput  the input wire for running hash updates to be distributed
 * @param runningHashUpdateOutput the output wire for running hash updates to be distributed
 */
public record RunningEventHashOverrideWiring(@NonNull InputWire<RunningEventHashOverride> runningHashUpdateInput, @NonNull OutputWire<RunningEventHashOverride> runningHashUpdateOutput) {

    @NonNull
    public static RunningEventHashOverrideWiring create(@NonNull final WiringModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
