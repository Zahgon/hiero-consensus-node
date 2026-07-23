// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.node;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.util.Objects;
import org.hiero.base.io.SelfSerializable;
import org.hiero.base.io.streams.SerializableDataInputStream;
import org.hiero.base.io.streams.SerializableDataOutputStream;

/**
 * A class that is used to uniquely identify a Swirlds Node.
 */
public class NodeId implements Comparable<NodeId>, SelfSerializable {

    /**
     * The class identifier for this class.
     */
    private static final long CLASS_ID = 0xea520dcf050bcaadL;

    /**
     * The class version for this class.
     */
    public static final class ClassVersion {

        /**
         * The original version of the class.
         *
         * @since 0.39.0
         */
        public static final int ORIGINAL = 1;
    }

    /**
     * The undefined NodeId.
     */
    public static final NodeId UNDEFINED_NODE_ID = null;

    /**
     * The first allowed Node ID.
     */
    public static final long LOWEST_NODE_NUMBER = 0L;

    /**
     * The first NodeId.
     */
    public static final NodeId FIRST_NODE_ID = NodeId.of(LOWEST_NODE_NUMBER);

    /**
     * The ID number.
     */
    private long id;

    public static NodeId of(final long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs an empty NodeId objects, used in deserialization only.
     */
    public NodeId() {
    }

    /**
     * Constructs a NodeId object with the given ID number.  The ID number must be non-negative.
     *
     * @param id the ID number
     * @throws IllegalArgumentException if the ID number is negative
     */
    protected NodeId(final long id) {
        if (id < LOWEST_NODE_NUMBER) {
            throw new IllegalArgumentException("id must be non-negative");
        }
        this.id = id;
    }

    @Override
    public long getClassId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMinimumSupportedVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeId getOffset(final long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(@NonNull final NodeId other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void serialize(SerializableDataOutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deserialize(SerializableDataInputStream in, int version) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeId deserializeLong(SerializableDataInputStream in, boolean allowNull) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
