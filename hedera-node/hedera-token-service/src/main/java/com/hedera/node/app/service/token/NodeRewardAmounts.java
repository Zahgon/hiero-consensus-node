// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token;

import static com.hedera.hapi.util.HapiUtils.ACCOUNT_ID_COMPARATOR;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TransferList;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Encapsulates per-node reward amounts for distribution.
 * This class serves as a self-contained data structure that carries per-node reward amounts,
 * the payer account, and can produce the final TransferList for dispatch.
 */
public class NodeRewardAmounts {

    /**
     * Represents a single reward amount for a specific node.
     */
    public record NodeRewardAmount(long nodeId, AccountID accountId, long amount, RewardType type, boolean active) {
    }

    /**
     * Types of rewards that can be distributed to nodes.
     */
    public enum RewardType {

        CONSENSUS_NODE, BLOCK_NODE
    }

    /**
     * Map of all node rewards, keyed by nodeId.
     */
    private final Map<Long, List<NodeRewardAmount>> nodeRewards = new TreeMap<>();

    /**
     * The account that will pay for the rewards.
     */
    private final AccountID payerId;

    /**
     * Creates a new NodeRewardAmounts instance.
     *
     * @param payerId the account that will pay for the rewards
     * @throws NullPointerException if payerId is null
     */
    public NodeRewardAmounts(@NonNull final AccountID payerId) {
        this.payerId = requireNonNull(payerId, "payerId must not be null");
    }

    public void addConsensusNodeReward(final long nodeId, @NonNull final AccountID accountId, final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBlockNodeReward(final long nodeId, @NonNull final AccountID accountId, final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInactiveConsensusNodeReward(final long nodeId, @NonNull final AccountID accountId, final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a reward for a specific node.
     *
     * @param nodeId the ID of the node
     * @param accountId the account that will receive the reward
     * @param amount the reward amount
     * @param type the type of reward
     * @param active whether this is an active or inactive node reward
     */
    private void addReward(final long nodeId, final AccountID accountId, final long amount, final RewardType type, final boolean active) {
        if (amount < 0) {
            throw new IllegalArgumentException("reward amount must not be negative");
        }
        if (amount == 0) {
            return;
        }
        nodeRewards.computeIfAbsent(nodeId, k -> new ArrayList<>()).add(new NodeRewardAmount(nodeId, accountId, amount, type, active));
    }

    public long activeTotalAmount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long inactiveTotalAmount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long totalAmount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransferList toTransferList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeRewardAmounts onlyActiveNodeRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeRewardAmounts withCappedInactiveRewards(final long inactiveBudget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NodeRewardAmount> allNodeRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NodeRewardAmount> rewardsForNodes(@NonNull final Set<Long> nodeIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Long> nodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NodeRewardAmount> activeNodeRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int activeNodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int inactiveNodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void appendGroups(@NonNull final StringBuilder builder, @NonNull final String label, @NonNull final Map<Map<RewardType, Long>, List<Long>> groups) {
        if (groups.isEmpty()) {
            return;
        }
        builder.append("\n  ").append(label).append("=[");
        for (final var group : groups.entrySet()) {
            builder.append("\n    Nodes").append(group.getValue()).append(':');
            // TreeMap gives deterministic enum-declaration order (CONSENSUS_NODE before BLOCK_NODE)
            new TreeMap<>(group.getKey()).forEach((type, amount) -> builder.append(' ').append(type).append('=').append(amount));
        }
        builder.append("\n  ]");
    }

    /**
     * Helper method to sum rewards based on active status.
     */
    private long sumRewards(final boolean active) {
        return nodeRewards.values().stream().flatMap(List::stream).filter(r -> r.active() == active).mapToLong(NodeRewardAmount::amount).sum();
    }
}
