// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli;

import com.swirlds.base.time.Time;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.model.WiringModelBuilder;
import com.swirlds.component.framework.model.diagram.ModelEdgeSubstitution;
import com.swirlds.component.framework.model.diagram.ModelGroup;
import com.swirlds.component.framework.model.diagram.ModelManualLink;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.component.framework.wires.SolderType;
import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Set;
import org.hiero.consensus.metrics.noop.NoOpMetrics;
import picocli.CommandLine;

@CommandLine.Command(name = "legend", mixinStandardHelpOptions = true, description = "Generate a legend for the mermaid style diagrams of platform wiring.")
@SubcommandOf(DiagramCommand.class)
public final class DiagramLegendCommand extends AbstractCommand {

    private DiagramLegendCommand() {
    }

    @Override
    public Integer call() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
