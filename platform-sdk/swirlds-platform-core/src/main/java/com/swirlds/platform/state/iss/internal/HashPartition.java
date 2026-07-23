// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.iss.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.node.NodeId;

/**
 * A group of nodes in agreement about the hash for a particular round. If the network is ISS free then there should
 * be exactly one hash partition per round. If there has been an ISS then there will be multiple hash partitions.
 */
public class HashPartition {

    /**
     * The hash that this group of nodes agrees upon.
     */
    private final Hash hash;

    /**
     * The total weight of the nodes known to agree with a given hash.
     */
    private long totalWeight = 0;

    /**
     * The node IDs that are known to agree with this hash.
     */
    private final Set<NodeId> nodes = new HashSet<>();

    /**
     * Create an object that tracks a group of nodes that agree about the hash on the state.
     *
     * @param hash
     * 		the agreed upon hash
     */
    public HashPartition(final Hash hash) {
        this.hash = hash;
    }

    public void addNodeHash(@NonNull final NodeId nodeId, final long weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<NodeId> getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
