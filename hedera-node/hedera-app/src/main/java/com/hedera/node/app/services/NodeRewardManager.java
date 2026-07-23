// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.services;

import static com.hedera.hapi.util.HapiUtils.asInstant;
import static com.hedera.hapi.util.HapiUtils.asTimestamp;
import static com.hedera.node.app.hapi.fees.pricing.FeeSchedules.USD_TO_TINYCENTS;
import static com.hedera.node.app.service.token.impl.schemas.V0610TokenSchema.NODE_REWARDS_STATE_ID;
import static com.hedera.node.app.workflows.handle.steps.StakePeriodChanges.isNextStakingPeriod;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toCollection;
import static java.util.stream.Collectors.toMap;
import static org.hiero.consensus.platformstate.V0540PlatformStateSchema.PLATFORM_STATE_STATE_ID;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.addressbook.RegisteredServiceEndpoint;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.addressbook.RegisteredNode;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.hapi.node.state.token.NodeActivity;
import com.hedera.hapi.node.state.token.NodeRewards;
import com.hedera.hapi.platform.state.JudgeId;
import com.hedera.hapi.platform.state.PlatformState;
import com.hedera.node.app.fees.ExchangeRateManager;
import com.hedera.node.app.metrics.NodeMetrics;
import com.hedera.node.app.service.addressbook.AddressBookService;
import com.hedera.node.app.service.addressbook.impl.ReadableNodeStoreImpl;
import com.hedera.node.app.service.addressbook.impl.ReadableRegisteredNodeStoreImpl;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.entityid.EntityIdService;
import com.hedera.node.app.service.entityid.impl.ReadableEntityIdStoreImpl;
import com.hedera.node.app.service.roster.RosterService;
import com.hedera.node.app.service.token.NodeRewardActivity;
import com.hedera.node.app.service.token.NodeRewardAmounts;
import com.hedera.node.app.service.token.NodeRewardGroups;
import com.hedera.node.app.service.token.TokenService;
import com.hedera.node.app.service.token.impl.ReadableAccountStoreImpl;
import com.hedera.node.app.service.token.impl.ReadableNetworkStakingRewardsStoreImpl;
import com.hedera.node.app.service.token.impl.ReadableNodeRewardsStoreImpl;
import com.hedera.node.app.service.token.impl.WritableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableNodeRewardsStoreImpl;
import com.hedera.node.app.spi.info.NetworkInfo;
import com.hedera.node.app.workflows.handle.record.SystemTransactions;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.NodesConfig;
import com.hedera.node.config.data.StakingConfig;
import com.swirlds.state.State;
import com.swirlds.state.spi.CommittableWritableStates;
import com.swirlds.state.spi.ReadableStates;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.time.Instant;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.platformstate.PlatformStateService;
import org.hiero.consensus.roster.ReadableRosterStoreImpl;

/**
 * Manages the node rewards for the network. This includes tracking the number of rounds in the current staking
 * period, the number of missed judge rounds for each node, and the fees collected by all nodes in a staking period.
 * This class is responsible for updating the node rewards state at the end of each block and for paying
 * rewards to active nodes at the end of each staking period.
 */
@Singleton
public class NodeRewardManager {

    private static final Logger log = LogManager.getLogger(NodeRewardManager.class);

    private final ConfigProvider configProvider;

    private final EntityIdFactory entityIdFactory;

    private final ExchangeRateManager exchangeRateManager;

    private final NetworkInfo networkInfo;

    // The number of rounds so far in the staking period
    private long roundsThisStakingPeriod = 0;

    // The number of rounds each node missed creating judge. This is updated from state at the start of every round
    // and will be written back to state at the end of every block
    private final SortedMap<Long, Long> missedJudgeCounts = new TreeMap<>();

    private final NodeMetrics metrics;

    @Inject
    public NodeRewardManager(@NonNull final ConfigProvider configProvider, @NonNull final EntityIdFactory entityIdFactory, @NonNull final ExchangeRateManager exchangeRateManager, @NonNull final NetworkInfo networkInfo, @NonNull final NodeMetrics metrics) {
        this.configProvider = requireNonNull(configProvider);
        this.entityIdFactory = requireNonNull(entityIdFactory);
        this.exchangeRateManager = requireNonNull(exchangeRateManager);
        this.metrics = metrics;
        this.networkInfo = requireNonNull(networkInfo);
    }

    public void onOpenBlock(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onCloseBlock(@NonNull final State state, final long nodeFeesCollected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateJudgesOnEndRound(State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetNodeRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The possible times at which the last time node rewards were paid.
     */
    private enum LastNodeRewardsPaymentTime {

        /**
         * Node rewards have never been paid. In the genesis edge case, we don't need to pay rewards.
         */
        NEVER,
        /**
         * The last time node rewards were paid was in the previous staking period.
         */
        PREVIOUS_PERIOD,
        /**
         * The last time node rewards were paid was in the current staking period.
         */
        CURRENT_PERIOD
    }

    /**
     * Checks if the last time node rewards were paid was a different staking period.
     *
     * @param state the state
     * @param now   the current time
     * @return whether the last time node rewards were paid was a different staking period
     */
    private LastNodeRewardsPaymentTime classifyLastNodeRewardsPaymentTime(@NonNull final State state, @NonNull final Instant now) {
        final var networkRewardsStore = new ReadableNetworkStakingRewardsStoreImpl(state.getReadableStates(TokenService.NAME));
        final var lastPaidTime = networkRewardsStore.get().lastNodeRewardPaymentsTime();
        if (lastPaidTime == null) {
            return LastNodeRewardsPaymentTime.NEVER;
        }
        final long stakePeriodMins = configProvider.getConfiguration().getConfigData(StakingConfig.class).periodMins();
        final boolean isNextPeriod = isNextStakingPeriod(now, asInstant(lastPaidTime), stakePeriodMins);
        return isNextPeriod ? LastNodeRewardsPaymentTime.PREVIOUS_PERIOD : LastNodeRewardsPaymentTime.CURRENT_PERIOD;
    }

    public boolean maybeRewardActiveNodes(@NonNull final State state, @NonNull final Instant now, final SystemTransactions systemTransactions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateRewardLastPaymentTime(@NonNull final Instant now, final WritableStates writableStates) {
        final var rewardsStore = new WritableNetworkStakingRewardsStore(writableStates);
        rewardsStore.put(rewardsStore.get().copyBuilder().lastNodeRewardPaymentsTime(asTimestamp(now)).build());
    }

    private void resetStakingPeriodRewards(final WritableNodeRewardsStoreImpl nodeRewardStore) {
        nodeRewardStore.resetForNewStakingPeriod();
        resetNodeRewards();
    }

    @NonNull
    private static List<RosterEntry> getRosterEntries(@NonNull State state) {
        final var rosterStore = new ReadableRosterStoreImpl(state.getReadableStates(RosterService.NAME));
        return requireNonNull(rosterStore.getActiveRoster()).rosterEntries();
    }

    private void updateNodeMetrics(@NonNull final Collection<NodeRewardActivity> activities) {
        final var nodeIds = activities.stream().map(NodeRewardActivity::nodeId).collect(toCollection(HashSet::new));
        metrics.registerNodeMetrics(nodeIds);
        activities.forEach(activity -> metrics.updateNodeActiveMetrics(activity.nodeId(), activity.activePercent()));
    }

    /**
     * Gets the node reward info state from the given state.
     *
     * @param state the state
     * @return the node reward info state
     */
    @NonNull
    private NodeRewards nodeRewardInfoFrom(@NonNull final State state) {
        final var nodeRewardInfoState = state.getReadableStates(TokenService.NAME).<NodeRewards>getSingleton(NODE_REWARDS_STATE_ID);
        return Optional.ofNullable(nodeRewardInfoState.get()).orElse(NodeRewards.DEFAULT);
    }

    /**
     * Updates the node reward state in the given state. This method will be called at the end of every block.
     * <p>
     * This method updates the number of rounds in the staking period and the number of missed judge rounds for
     * each node.
     *
     * @param state             the state to update
     * @param nodeFeesCollected the fees collected into reward-eligible node accounts
     */
    private void updateNodeRewardState(@NonNull final State state, final long nodeFeesCollected) {
        final var writableTokenState = state.getWritableStates(TokenService.NAME);
        final var nodeRewardsState = writableTokenState.<NodeRewards>getSingleton(NODE_REWARDS_STATE_ID);
        final var nodeActivities = missedJudgeCounts.entrySet().stream().map(entry -> NodeActivity.newBuilder().nodeId(entry.getKey()).numMissedJudgeRounds(entry.getValue()).build()).toList();
        final long newNodeFeesCollected = requireNonNull(nodeRewardsState.get()).nodeFeesCollected() + nodeFeesCollected;
        nodeRewardsState.put(NodeRewards.newBuilder().nodeActivities(nodeActivities).numRoundsInStakingPeriod(roundsThisStakingPeriod).nodeFeesCollected(newNodeFeesCollected).build());
        ((CommittableWritableStates) writableTokenState).commit();
    }

    /**
     * Returns the IDs of the nodes that did not create a judge in the current round.
     *
     * @param state the state
     * @return the IDs of the nodes that did not create a judge in the current round
     */
    private List<Long> missingJudgesInLastRoundOf(@NonNull final State state) {
        final var readablePlatformState = state.getReadableStates(PlatformStateService.NAME).<PlatformState>getSingleton(PLATFORM_STATE_STATE_ID);
        final var rosterStore = new ReadableRosterStoreImpl(state.getReadableStates(RosterService.NAME));
        final var consensusSnapshot = requireNonNull(readablePlatformState.get()).consensusSnapshot();
        final var judges = requireNonNull(consensusSnapshot).judgeIds().stream().map(JudgeId::creatorId).collect(toCollection(HashSet::new));
        return requireNonNull(rosterStore.getActiveRoster()).rosterEntries().stream().map(RosterEntry::nodeId).filter(nodeId -> !judges.contains(nodeId)).toList();
    }

    @VisibleForTesting
    List<NodeRewardActivity> buildNodeActivities(@NonNull final List<RosterEntry> rosterEntries, @NonNull final NodeRewards nodeRewards, final int minJudgeRoundPercentage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    List<NodeRewardActivity> excludeNodesDecliningRewards(@NonNull final List<NodeRewardActivity> activities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    NodeRewardAmounts calculateRewardAmounts(@NonNull final NodeRewardGroups nodeGroups, @NonNull final RewardBudget budget, @NonNull final NodesConfig nodesConfig, @NonNull final Instant now, @NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    void computeActiveConsensusNodeRewards(@NonNull final Collection<NodeRewardActivity> activities, @NonNull final NodesConfig nodesConfig, @NonNull final Instant now, final long prePaidRewards, final long minNodeReward, @NonNull final NodeRewardAmounts rewardAmounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    void computeActiveBlockNodeRewards(@NonNull final Collection<NodeRewardActivity> activities, @NonNull final Set<Long> blockNodeEligibleNodeIds, @NonNull final NodesConfig nodesConfig, @NonNull final Instant now, @NonNull final NodeRewardAmounts rewardAmounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    Set<Long> findBlockNodeEligibleNodeIds(@NonNull final State state, @NonNull final Collection<NodeRewardActivity> activities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the given registered node has at least one Block Node service endpoint
     * with a {@link RegisteredServiceEndpoint.BlockNodeEndpoint.BlockNodeApi#PUBLISH PUBLISH} API.
     */
    private static boolean isBlockNodeType(@NonNull final RegisteredNode registeredNode) {
        return registeredNode.serviceEndpoint().stream().anyMatch(endpoint -> endpoint.hasBlockNode() && endpoint.blockNodeOrThrow().endpointApi().contains(RegisteredServiceEndpoint.BlockNodeEndpoint.BlockNodeApi.PUBLISH));
    }

    @VisibleForTesting
    void computeInactiveConsensusNodeRewards(@NonNull final Collection<NodeRewardActivity> activities, final long amount, @NonNull final NodeRewardAmounts rewardAmounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the account ID of the node rewards account, derived from configuration.
     */
    private AccountID rewardsAccountId() {
        return entityIdFactory.newAccountId(configProvider.getConfiguration().getConfigData(AccountsConfig.class).nodeRewardAccount());
    }

    @VisibleForTesting
    NodeRewardAmounts applyBudgetConstraints(@NonNull final NodeRewardAmounts desiredAmounts, final long availableBalance, @NonNull final AccountID payerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the tinybar balance of the rewards account.
     */
    private long getRewardAccountBalance(@NonNull final State state, @NonNull final ReadableStates tokenStates) {
        final var rewardsAccountId = rewardsAccountId();
        final var entityCounters = new ReadableEntityIdStoreImpl(state.getReadableStates(EntityIdService.NAME));
        final var accountStore = new ReadableAccountStoreImpl(tokenStates, entityCounters);
        return requireNonNull(accountStore.getAccountById(rewardsAccountId)).tinybarBalance();
    }

    /**
     * Computes the minimum per-node reward in tinybars for the given period, converting the value in USD
     * to tinybars.
     */
    private long computeMinNodeReward(@NonNull final NodesConfig nodesConfig, @NonNull final Instant now) {
        final long usdAsTinycents = BigInteger.valueOf(nodesConfig.minPerPeriodNodeRewardUsd()).multiply(USD_TO_TINYCENTS.toBigInteger()).longValue();
        final long minTinycents = Math.max(0L, usdAsTinycents);
        return exchangeRateManager.getTinybarsFromTinycents(minTinycents, now);
    }

    /**
     * Counts the number of unique active nodes with rewards.
     */
    private long countActiveNodes(@NonNull final NodeRewardAmounts amounts) {
        return amounts.activeNodeCount();
    }

    /**
     * Distributes the given amount equally among all active nodes.
     */
    private void distributeEquallyAmongActiveNodes(@NonNull final NodeRewardAmounts source, @NonNull final NodeRewardAmounts destination, final long perNodeAmount) {
        // set to prevent duplicate node rewards, as now we are paying each node just once.
        final var seenNodes = new HashSet<Long>();
        for (final var reward : source.activeNodeRewards()) {
            if (seenNodes.add(reward.nodeId())) {
                destination.addConsensusNodeReward(reward.nodeId(), reward.accountId(), perNodeAmount);
            }
        }
    }

    @VisibleForTesting
    public long getRoundsThisStakingPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public SortedMap<Long, Long> getMissedJudgeCounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Encapsulates the budget inputs for {@link #calculateRewardAmounts}: the available tinybar balance in the rewards
     * account and the per-node amount already pre-paid via collected node fees.
     */
    record RewardBudget(long accountBalance, long prePaidRewards) {
    }
}
