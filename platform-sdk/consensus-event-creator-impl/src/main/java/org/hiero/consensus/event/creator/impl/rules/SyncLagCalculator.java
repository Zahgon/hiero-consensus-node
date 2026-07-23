// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.rules;

import com.hedera.hapi.node.state.roster.Roster;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import org.hiero.consensus.model.node.NodeId;

// utility class to hold weight and lag in a map value
record WeightAndLag(long weight, long lag) {
}

/**
 * Utility class for calculating median lag compared to the current round reported by peers. Median is computed based on
 * the weights of the nodes.
 */
public class SyncLagCalculator {

    /**
     * Mapping of node to weight for all nodes
     */
    private final Map<NodeId, Long> weightMap = new HashMap<>();

    /**
     * Total weight of all nodes except for current node
     */
    private final long otherNodesTotalWeight;

    /**
     * Keep track of how much behind or ahead we are compared to peers based on the latestConsensusRound
     */
    private final Map<NodeId, WeightAndLag> consensusLag = new HashMap<>();

    /**
     * Current node id
     */
    private final NodeId selfId;

    /**
     * Constructs new lag calculator
     *
     * @param selfId current node id
     * @param roster roster of all the nodes in network
     */
    public SyncLagCalculator(final NodeId selfId, final Roster roster) {
        this.selfId = selfId;
        otherNodesTotalWeight = roster.rosterEntries().stream().peek(entry -> weightMap.put(NodeId.of(entry.nodeId()), entry.weight())).peek(entry -> {
            if (selfId.id() != entry.nodeId()) {
                consensusLag.put(NodeId.of(entry.nodeId()), new WeightAndLag(entry.weight(), 0));
            }
        }).mapToLong(entry -> {
            if (selfId.id() == entry.nodeId()) {
                return 0;
            } else {
                return entry.weight();
            }
        }).sum();
    }

    public void reportSyncLag(final NodeId nodeId, final long diff) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getSyncRoundLag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
