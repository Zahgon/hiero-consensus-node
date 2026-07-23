// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.model.internal.analysis;

import static org.hiero.base.utility.NonCryptographicHashing.hash32;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;

/**
 * A directed edge between to vertices.
 */
public class ModelEdge implements Comparable<ModelEdge> {

    private ModelVertex source;

    private ModelVertex destination;

    private final String label;

    private final boolean insertionIsBlocking;

    private final boolean manual;

    /**
     * Constructor.
     *
     * @param source              the source vertex
     * @param destination         the destination vertex
     * @param label               the label of the edge, if a label is not needed for an edge then holds the value ""
     * @param insertionIsBlocking true if the insertion of this edge may block until capacity is available
     * @param manual              true if this edge has been manually added to the diagram, false if this edge
     *                            represents something tracked by the wiring framework
     */
    public ModelEdge(@NonNull final ModelVertex source, @NonNull final ModelVertex destination, @NonNull final String label, final boolean insertionIsBlocking, final boolean manual) {
        this.source = Objects.requireNonNull(source);
        this.destination = Objects.requireNonNull(destination);
        this.label = Objects.requireNonNull(label);
        this.insertionIsBlocking = insertionIsBlocking;
        this.manual = manual;
    }

    @NonNull
    public ModelVertex getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSource(@NonNull final StandardVertex source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ModelVertex getDestination() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDestination(@NonNull final StandardVertex destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInsertionIsBlocking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(@Nullable final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(@NonNull final ModelEdge that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the character for the outgoing end of this edge.
     */
    @NonNull
    private String getArrowCharacter() {
        if (manual) {
            return "o";
        } else {
            return ">";
        }
    }

    public void render(@NonNull final StringBuilder sb, @NonNull final MermaidNameShortener nameProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
