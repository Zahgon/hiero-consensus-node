// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.analysis;

import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.GROUP_COLOR;
import static com.swirlds.component.framework.model.internal.analysis.WiringFlowchart.TEXT_COLOR;
import com.swirlds.component.framework.schedulers.builders.TaskSchedulerType;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * A vertex that represents a nexted group of vertices.
 */
public class GroupVertex implements ModelVertex {

    /**
     * The name of the vertex.
     */
    private final String name;

    /**
     * The outgoing edges of this vertex.
     */
    private final Set<ModelEdge> outgoingEdges = new HashSet<>();

    /**
     * Vertices that are contained within this group.
     */
    private final List<ModelVertex> subVertices;

    private int depth;

    private final Set<String> substitutedInputs = new HashSet<>();

    public GroupVertex(@NonNull final String name, @NonNull final List<ModelVertex> subVertices) {
        this.name = Objects.requireNonNull(name);
        this.subVertices = Objects.requireNonNull(subVertices);
        for (final ModelVertex vertex : subVertices) {
            vertex.setDepth(1);
        }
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

    public List<ModelVertex> getSubVertices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDepth(final int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate the style for this vertex.
     *
     * @return the style for this vertex
     */
    @NonNull
    private String generateStyle() {
        final int baseRedValue = Integer.parseInt(String.valueOf(GROUP_COLOR.charAt(0)), 16);
        final int baseGreenValue = Integer.parseInt(String.valueOf(GROUP_COLOR.charAt(1)), 16);
        final int baseBlueValue = Integer.parseInt(String.valueOf(GROUP_COLOR.charAt(2)), 16);
        final int redValue = Math.min(0xF, baseRedValue + depth * 2);
        final int greenValue = Math.min(0xF, baseGreenValue + depth * 2);
        final int blueValue = Math.min(0xF, baseBlueValue + depth * 2);
        final String color = String.format("%X%X%X", redValue, greenValue, blueValue);
        return "fill:#" + color + ",stroke:#" + TEXT_COLOR + ",stroke-width:2px";
    }

    @Override
    public void render(@NonNull final StringBuilder sb, @NonNull final MermaidNameShortener nameProvider, @NonNull final MermaidStyleManager styleManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
