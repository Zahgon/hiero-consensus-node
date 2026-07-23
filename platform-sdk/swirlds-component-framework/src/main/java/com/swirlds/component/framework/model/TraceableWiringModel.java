// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model;

import static com.swirlds.component.framework.model.internal.analysis.ModelVertexMetaType.SCHEDULER;
import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.DIRECT;
import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerType.DIRECT_THREADSAFE;
import com.swirlds.component.framework.model.diagram.ModelEdgeSubstitution;
import com.swirlds.component.framework.model.diagram.ModelGroup;
import com.swirlds.component.framework.model.diagram.ModelManualLink;
import com.swirlds.component.framework.model.internal.analysis.CycleFinder;
import com.swirlds.component.framework.model.internal.analysis.DirectSchedulerChecks;
import com.swirlds.component.framework.model.internal.analysis.InputWireChecks;
import com.swirlds.component.framework.model.internal.analysis.InputWireDescriptor;
import com.swirlds.component.framework.model.internal.analysis.ModelEdge;
import com.swirlds.component.framework.model.internal.analysis.ModelVertex;
import com.swirlds.component.framework.model.internal.analysis.StandardVertex;
import com.swirlds.component.framework.model.internal.analysis.WiringFlowchart;
import com.swirlds.component.framework.schedulers.TaskScheduler;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import com.swirlds.component.framework.wires.SolderType;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Common functionality for wiring model implementations. Has methods for registering information about the topology of
 * wiring that is appropriate for internal use by the framework, but should not be exposed to the end users of the
 * wiring framework.
 */
public abstract class TraceableWiringModel implements WiringModel {

    /**
     * A map of vertex names to vertices.
     */
    private final Map<String, ModelVertex> vertices = new HashMap<>();

    /**
     * A set of all edges in the model.
     */
    private final Set<ModelEdge> edges = new HashSet<>();

    /**
     * Input wires that have been created.
     */
    private final Set<InputWireDescriptor> inputWires = new HashSet<>();

    /**
     * Input wires that have been bound to a handler.
     */
    private final Set<InputWireDescriptor> boundInputWires = new HashSet<>();

    /**
     * Input wires with at least one thing soldered to them.
     */
    private final Set<InputWireDescriptor> solderedInputWires = new HashSet<>();

    /**
     * All task schedulers in the model.
     */
    protected final List<TaskScheduler<?>> schedulers = new ArrayList<>();

    /**
     * True if start() has been called.
     */
    private boolean started = false;

    /**
     * True if backpressure is enabled.
     */
    private final boolean backpressureEnabled;

    /**
     * Constructor.
     *
     * @param backpressureEnabled true if backpressure is enabled
     */
    TraceableWiringModel(final boolean backpressureEnabled) {
        this.backpressureEnabled = backpressureEnabled;
    }

    public boolean isBackpressureEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean checkForCyclicalBackpressure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean checkForIllegalDirectSchedulerUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean checkForUnboundInputWires() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String generateWiringDiagram(@NonNull final List<ModelGroup> groups, @NonNull final List<ModelEdgeSubstitution> substitutions, @NonNull final List<ModelManualLink> manualLinks, final boolean moreMystery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a special vertex for all unsoldered input wires.
     */
    private void addVertexForUnsolderedInputWires(final boolean moreMystery) {
        final Set<InputWireDescriptor> unsolderedInputWires = new HashSet<>(inputWires);
        unsolderedInputWires.removeAll(solderedInputWires);
        if (unsolderedInputWires.isEmpty()) {
            return;
        }
        final ModelVertex unsolderedDataSource = new StandardVertex("Mystery Input", DIRECT_THREADSAFE, SCHEDULER, null, true);
        vertices.put(unsolderedDataSource.getName(), unsolderedDataSource);
        for (final InputWireDescriptor unsolderedInputWire : unsolderedInputWires) {
            final ModelVertex destination = getVertex(unsolderedInputWire.taskSchedulerName());
            final String edgeDescription = moreMystery ? "mystery data" : unsolderedInputWire.name();
            final ModelEdge edge = new ModelEdge(unsolderedDataSource, destination, edgeDescription, true, true);
            unsolderedDataSource.getOutgoingEdges().add(edge);
        }
    }

    public void registerScheduler(@NonNull final TaskScheduler<?> scheduler, @Nullable final String hyperlink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerVertex(@NonNull final String vertexName, @NonNull final TaskSchedulerType type, @Nullable final String hyperlink, final boolean insertionIsBlocking) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerEdge(@NonNull final String originVertex, @NonNull final String destinationVertex, @NonNull final String label, @NonNull final SolderType solderType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerInputWireCreation(@NonNull final String taskSchedulerName, @NonNull final String inputWireName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerInputWireBinding(@NonNull final String taskSchedulerName, @NonNull final String inputWireName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void throwIfStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void throwIfNotStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void markAsStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find an existing vertex
     *
     * @param vertexName the name of the vertex
     * @return the vertex
     */
    @NonNull
    private ModelVertex getVertex(@NonNull final String vertexName) {
        final ModelVertex vertex = vertices.get(vertexName);
        if (vertex != null) {
            return vertex;
        }
        // Create an ad hoc vertex.
        final StandardVertex adHocVertex = new StandardVertex(vertexName, DIRECT, SCHEDULER, null, true);
        vertices.put(vertexName, adHocVertex);
        return adHocVertex;
    }
}
