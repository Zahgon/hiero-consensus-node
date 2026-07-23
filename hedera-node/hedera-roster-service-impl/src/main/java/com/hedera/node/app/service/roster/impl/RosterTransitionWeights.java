// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.roster.impl;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.stream.Stream;

/**
 * Represents the weights of the nodes in a roster transition.
 * @param sourceNodeWeights the weights of the nodes in the source roster
 * @param targetNodeWeights the weights of the nodes in the target roster
 * @param sourceWeightThreshold the weight required for at least 1/3 weight in the source roster
 * @param targetWeightThreshold the weight required for strictly more than 2/3 weight in the target roster
 */
public record RosterTransitionWeights(@NonNull SortedMap<Long, Long> sourceNodeWeights, @NonNull SortedMap<Long, Long> targetNodeWeights, long sourceWeightThreshold, long targetWeightThreshold) {

    public RosterTransitionWeights(@NonNull final SortedMap<Long, Long> sourceNodeWeights, @NonNull final SortedMap<Long, Long> targetNodeWeights) {
        this(requireNonNull(sourceNodeWeights), requireNonNull(targetNodeWeights), atLeastOneThirdOfTotal(sourceNodeWeights), moreThanTwoThirdsOfTotal(targetNodeWeights));
    }

    /**
     * Represents the weight of a node in a roster.
     * @param nodeId the ID of the node
     * @param weight the weight of the node
     */
    public record NodeWeight(long nodeId, long weight) implements Comparable<NodeWeight> {

        private static final Comparator<NodeWeight> NODE_ID_COMPARATOR = Comparator.comparingLong(NodeWeight::nodeId);

        @Override
        public int compareTo(@NonNull final NodeWeight that) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Set<Long> sourceNodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Long> targetNodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean sourceNodesHaveTargetThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<NodeWeight> orderedSourceWeights() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<NodeWeight> orderedTargetWeights() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long sourceWeightOf(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long totalSourceWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean targetIncludes(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long targetWeightOf(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int targetRosterSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numTargetNodesInSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numTargetNodesIn(@NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long atLeastOneThirdOfTotal(@NonNull final Map<Long, Long> weights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long atLeastOneThirdOfTotal(final long totalWeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long moreThanTwoThirdsOfTotal(@NonNull final Map<Long, Long> weights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long moreThanHalfOfTotal(@NonNull final Map<Long, Long> weights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long moreThanTwoThirdsOfTotal(final long totalWeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
