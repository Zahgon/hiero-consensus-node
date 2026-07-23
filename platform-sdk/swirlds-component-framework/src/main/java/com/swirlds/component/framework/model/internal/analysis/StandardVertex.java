// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.analysis;

import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.DIRECT_SCHEDULER_COLOR;
import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.GROUP_COLOR;
import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.SCHEDULER_COLOR;
import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.SUBSTITUTION_COLOR;
import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.TEXT_COLOR;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A standard vertex in a wiring model. Does not contain sub-vertices.
 */
public class StandardVertex implements ModelVertex {

    /**
     * The name of the vertex.
     */
    private final String name;

    /**
     * When tasks are inserted into this vertex, is this component capable of applying back pressure?
     */
    private final boolean insertionIsBlocking;

    /**
     * The task scheduler type that corresponds to this vertex.
     */
    private final TaskSchedulerType type;

    /**
     * The meta-type of this vertex. Used by the wiring diagram, ignored by other use cases.
     */
    private final ModelVertexMetaType metaType;

    /**
     * The outgoing edges of this vertex.
     */
    private final Set<ModelEdge> outgoingEdges = new HashSet<>();

    /**
     * Used to track inputs that have been substituted during diagram generation.
     */
    private final Set<String> substitutedInputs = new HashSet<>();

    /**
     * The link to the documentation for this vertex. If null, no hyperlink will be generated.
     */
    private final String hyperlink;

    /**
     * Constructor.
     *
     * @param name                the name of the vertex
     * @param type                the type of task scheduler that corresponds to this vertex
     * @param metaType            the meta-type of this vertex, used to generate a wiring diagram
     * @param hyperlink           the link to the documentation for this vertex, ignored if null
     * @param insertionIsBlocking true if the insertion of this vertex may block until capacity is available
     */
    public StandardVertex(@NonNull final String name, @NonNull final TaskSchedulerType type, @NonNull final ModelVertexMetaType metaType, @Nullable final String hyperlink, final boolean insertionIsBlocking) {
        this.name = Objects.requireNonNull(name);
        this.type = Objects.requireNonNull(type);
        this.metaType = Objects.requireNonNull(metaType);
        this.hyperlink = hyperlink;
        this.insertionIsBlocking = insertionIsBlocking;
    }

    @NonNull
    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public TaskSchedulerType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public String getHyperlink() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInsertionIsBlocking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<ModelEdge> getOutgoingEdges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<String> getSubstitutedInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(@Nullable final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate the style for this vertex.
     *
     * @return the style for this vertex
     */
    @NonNull
    private String generateStyle() {
        final String color = switch(metaType) {
            case SUBSTITUTION ->
                SUBSTITUTION_COLOR;
            case GROUP ->
                GROUP_COLOR;
            case SCHEDULER ->
                switch(type) {
                    case DIRECT ->
                        DIRECT_SCHEDULER_COLOR;
                    case DIRECT_THREADSAFE ->
                        DIRECT_SCHEDULER_COLOR;
                    default ->
                        SCHEDULER_COLOR;
                };
        };
        final StringBuilder sb = new StringBuilder();
        sb.append("fill:#").append(color).append(",stroke:#").append(TEXT_COLOR).append(",stroke-width:2px");
        return sb.toString();
    }

    @Override
    public void render(@NonNull final StringBuilder sb, @NonNull final MermaidNameShortener nameProvider, @NonNull final MermaidStyleManager styleManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDepth(final int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
