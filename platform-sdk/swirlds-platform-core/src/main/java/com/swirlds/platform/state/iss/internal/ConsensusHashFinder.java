// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.iss.internal;

import static org.hiero.base.utility.Threshold.MAJORITY;
import com.swirlds.platform.metrics.IssMetrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Mnemonics;
import org.hiero.consensus.model.node.NodeId;

/**
 * Tracks hash partitions for a particular round and determines the consensus hash.
 */
public class ConsensusHashFinder {

    /**
     * A map of known partitions.
     */
    private final Map<Hash, HashPartition> partitionMap = new HashMap<>();

    /**
     * Nodes that have already reported a hash for this round.
     */
    private final Set<NodeId> reportingNodes = new HashSet<>();

    /**
     * The total weight in the network.
     */
    private final long totalWeight;

    /**
     * The current round.
     */
    private final long round;

    private final IssMetrics issMetrics;

    /**
     * The total weight of nodes that have reported their hash for this round.
     */
    private long hashReportedWeight;

    /**
     * The partition with the largest weight.
     */
    private HashPartition largestPartition;

    /**
     * The current hash agreement status.
     */
    private ConsensusHashStatus status = ConsensusHashStatus.UNDECIDED;

    /**
     * The consensus hash. Null until known.
     */
    private Hash consensusHash;

    /**
     * Create a new object for tracking agreement on the hash of a particular round against the consensus hash
     *
     * @param round       the current round
     * @param totalWeight the total weight contained within the network for this round
     * @param issMetrics  iss related metrics
     */
    public ConsensusHashFinder(final long round, final long totalWeight, @NonNull final IssMetrics issMetrics) {
        this.round = round;
        this.totalWeight = totalWeight;
        this.issMetrics = Objects.requireNonNull(issMetrics);
    }

    public ConsensusHashStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getConsensusHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHash(@NonNull final NodeId nodeId, final long nodeWeight, @NonNull final Hash stateHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check to see if this node agrees with the consensus hash. If it does not agree then send a dispatch.
     *
     * @param nodeId
     * 		the ID of the node that disagrees with the consensus hash
     * @param stateHash
     * 		the wrong hash derived by the node
     */
    private void sendHashValidityDispatch(@NonNull final NodeId nodeId, @NonNull final Hash stateHash) {
        Objects.requireNonNull(nodeId, "nodeId must not be null");
        Objects.requireNonNull(stateHash, "stateHash must not be null");
        if (consensusHash != null) {
            issMetrics.stateHashValidityObserver(round, nodeId, stateHash, consensusHash);
        }
    }

    /**
     * For all nodes that have already reported, for every node that disagrees with the consensus hash send a dispatch.
     */
    private void sendHashValidityDispatchForAllNodes() {
        for (final HashPartition partition : partitionMap.values()) {
            for (final NodeId nodeId : partition.getNodes()) {
                sendHashValidityDispatch(nodeId, partition.getHash());
            }
        }
    }

    public Map<Hash, HashPartition> getPartitionMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDisagreement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getHashReportedWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writePartitionData(final StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
