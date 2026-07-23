// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static com.hedera.node.app.service.token.api.AccountSummariesApi.SENTINEL_NODE_ID;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakeIdChangeType.FROM_ACCOUNT_TO_ACCOUNT;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingRewardsHelper.getAllRewardReceivers;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.NOT_REWARDED_SINCE_LAST_STAKING_META_CHANGE;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.hasStakeMetaChanges;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.roundedToHbar;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.totalStake;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.WritableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableStakingInfoStore;
import com.hedera.node.app.service.token.records.FinalizeContext;
import com.hedera.node.app.spi.workflows.record.DeleteCapableTransactionStreamBuilder;
import com.hedera.node.config.data.AccountsConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * This handler manages the paying staking rewards for the accounts.
 */
@Singleton
public class StakingRewardsHandlerImpl implements StakingRewardsHandler {

    private static final Logger log = LogManager.getLogger(StakingRewardsHandlerImpl.class);

    private final StakingRewardsDistributor rewardsPayer;

    private final StakePeriodManager stakePeriodManager;

    private final StakeInfoHelper stakeInfoHelper;

    private final EntityIdFactory entityIdFactory;

    /**
     * Default constructor for injection.
     * @param rewardsPayer the rewards payer
     * @param stakePeriodManager the stake period manager
     * @param stakeInfoHelper the stake info helper
     */
    @Inject
    public StakingRewardsHandlerImpl(@NonNull final StakingRewardsDistributor rewardsPayer, @NonNull final StakePeriodManager stakePeriodManager, @NonNull final StakeInfoHelper stakeInfoHelper, @NonNull final EntityIdFactory entityIdFactory) {
        this.rewardsPayer = requireNonNull(rewardsPayer);
        this.stakePeriodManager = requireNonNull(stakePeriodManager);
        this.stakeInfoHelper = requireNonNull(stakeInfoHelper);
        this.entityIdFactory = requireNonNull(entityIdFactory);
    }

    @Override
    public Map<AccountID, Long> applyStakingRewards(@NonNull final FinalizeContext context, @NonNull final Set<AccountID> explicitRewardReceivers, @NonNull final Map<AccountID, Long> prePaidRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void adjustStakedToMeForAccountStakees(@NonNull final WritableAccountStore writableStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<AccountID> getStakedToMeRewardReceivers(@NonNull final WritableAccountStore writableStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates specialRewardReceivers set with the stakedAccountId of the account, when the stakedAccountId is
     * staked to a node.
     * @param specialRewardReceivers the set of special reward receivers
     * @param account the account to check
     * @param accountStore the account store
     * @return the updated special reward receivers
     */
    @NonNull
    private Set<AccountID> updateSpecialRewardReceivers(@Nullable Set<AccountID> specialRewardReceivers, @NonNull final Account account, @NonNull final WritableAccountStore accountStore) {
        // Always trigger a reward situation for the new stakee when they are
        // gaining an indirect staker, even if it doesn't change their total stake
        var updatedSpecialRewardReceivers = (specialRewardReceivers == null ? new LinkedHashSet<AccountID>() : specialRewardReceivers);
        final var stakedAccountId = account.stakedAccountId();
        final var stakedAccount = accountStore.getOriginalValue(stakedAccountId);
        // if the special reward receiver account is not staked to a node, it will not need to receive reward
        if (stakedAccount != null && stakedAccount.hasStakedNodeId()) {
            updatedSpecialRewardReceivers.add(stakedAccountId);
        }
        return updatedSpecialRewardReceivers;
    }

    /**
     * If the account is updated to be staking to a node or withdraws staking from node, adjusts the stakes for those
     * nodes. It also updates stakeAtStartOfLastRewardedPeriod and stakePeriodStart for accounts.
     *
     * @param writableStore      writable account store
     * @param stakingInfoStore   writable staking info store
     * @param stakingRewardStore writable staking reward store
     * @param consensusNow       consensus time
     * @param paidRewards        map of account to rewards paid
     * @param rewardReceivers   set of reward receivers
     */
    private void adjustStakeMetadata(final WritableAccountStore writableStore, final WritableStakingInfoStore stakingInfoStore, final WritableNetworkStakingRewardsStore stakingRewardStore, final Instant consensusNow, final Map<AccountID, Long> paidRewards, final Set<AccountID> rewardReceivers) {
        // We need to assess all the accounts modified in state and also possible rewardReceivers
        Set<AccountID> accountsToBeReviewed = writableStore.modifiedAccountsInState();
        if (!writableStore.modifiedAccountsInState().containsAll(rewardReceivers)) {
            accountsToBeReviewed = new LinkedHashSet<>(writableStore.modifiedAccountsInState());
            accountsToBeReviewed.addAll(rewardReceivers);
        }
        for (final var id : accountsToBeReviewed) {
            final var originalAccount = writableStore.getOriginalValue(id);
            var modifiedAccount = writableStore.get(id);
            final var scenario = StakeIdChangeType.forCase(originalAccount, modifiedAccount);
            final var containStakeMetaChanges = hasStakeMetaChanges(originalAccount, modifiedAccount);
            // If this scenario is changing StakedId from a node or to a node, change stake of those nodes
            if ((scenario.withdrawsFromNode() || scenario.awardsToNode())) {
                adjustNodeStakes(scenario, originalAccount, modifiedAccount, stakingInfoStore, stakingRewardStore, containStakeMetaChanges, consensusNow);
            }
            // If the account is rewarded. The reward can also be zero, if the account has zero stake
            final var rewardSituation = paidRewards.containsKey(id);
            final var reward = paidRewards.getOrDefault(id, 0L);
            // If account chose to change decline reward field or stakeId field, we don't need
            // to update stakeAtStartOfLastRewardedPeriod because it is not rewarded for that period
            // Check if the stakeAtStartOfLastRewardedPeriod needs to be updated
            // If the account is autoCreated containStakeMetaChanges will not be true
            if (containStakeMetaChanges) {
                // If there are any stake metadata changes, we need to reset stakeAtStartOfLastRewardedPeriod
                final var copy = modifiedAccount.copyBuilder();
                copy.stakeAtStartOfLastRewardedPeriod(NOT_REWARDED_SINCE_LAST_STAKING_META_CHANGE);
                writableStore.put(copy.build());
            } else if (shouldUpdateStakeAtStartOfLastRewardPeriod(originalAccount, rewardSituation, reward, stakingRewardStore, consensusNow)) {
                final var copy = modifiedAccount.copyBuilder();
                copy.stakeAtStartOfLastRewardedPeriod(roundedToHbar(totalStake(originalAccount)));
                writableStore.put(copy.build());
            }
            // Get latest account from store again since it is modified before
            modifiedAccount = writableStore.get(id);
            // Update stakePeriodStart if account is rewarded or if reward is zero and account has zero stake
            // If the account is autoCreated it will not be rewarded
            final var wasRewarded = rewardSituation && (reward > 0 || (reward == 0 && earnedZeroRewardsBecauseOfZeroStake(originalAccount, stakingRewardStore, consensusNow)));
            final var stakePeriodStart = stakePeriodManager.startUpdateFor(originalAccount, modifiedAccount, wasRewarded, containStakeMetaChanges);
            if (stakePeriodStart != -1) {
                final var copy = modifiedAccount.copyBuilder();
                copy.stakePeriodStart(stakePeriodStart);
                writableStore.put(copy.build());
            }
        }
    }

    /**
     * Given an existing account that was in a reward situation and earned zero rewards, checks if
     * this was because the account had effective stake of zero whole hbars during the rewardable
     * periods. (The alternative is that it had zero rewardable periods; i.e., it started staking
     * this period, or the last.)
     *
     * <p>This distinction matters because in the case of zero stake, we still want to update the
     * account's {@code stakePeriodStart} and {@code stakeAtStartOfLastRewardedPeriod}. Otherwise,
     * we don't want to update {@code stakePeriodStart}; and only want to update {@code
     * stakeAtStartOfLastRewardedPeriod} if the account began staking in exactly the last period.
     *
     * @param account an account presumed to have just earned zero rewards
     * @return whether the zero rewards were due to having zero stake
     */
    private boolean earnedZeroRewardsBecauseOfZeroStake(@NonNull final Account account, @NonNull final ReadableNetworkStakingRewardsStore stakingRewardStore, @NonNull final Instant consensusNow) {
        return Objects.requireNonNull(account).stakePeriodStart() < stakePeriodManager.firstNonRewardableStakePeriod(stakingRewardStore);
    }

    private void adjustNodeStakes(final StakeIdChangeType scenario, final Account originalAccount, final Account modifiedAccount, final WritableStakingInfoStore stakingInfoStore, final WritableNetworkStakingRewardsStore stakingRewardStore, final boolean containStakeMetaChanges, final Instant consensusNow) {
        if (scenario.withdrawsFromNode()) {
            final var currentStakedNodeId = originalAccount.stakedNodeId();
            // SENTINEL_NODE_ID is a special value to remove the account's staked node ID.
            if (currentStakedNodeId != SENTINEL_NODE_ID) {
                stakeInfoHelper.withdrawStake(currentStakedNodeId, originalAccount, stakingInfoStore);
                if (containStakeMetaChanges) {
                    // Pending rewards are calculated midnight each day for every account.
                    // If this account has changed to a different stakeId or choose to decline reward
                    // in mid of the day, it will not receive rewards for that day.
                    // So, it will be leaving some rewards from its current node unclaimed.
                    // We need to record that, so we don't include them in the pendingRewards
                    // calculation later
                    final var effectiveStakeRewardStart = rewardableStakeStartFor(stakingRewardStore.isStakingRewardsActivated(), originalAccount);
                    stakeInfoHelper.increaseUnclaimedStakeRewards(currentStakedNodeId, effectiveStakeRewardStart, stakingInfoStore);
                }
            }
        }
        // If account chose to stake to a node, the new node's stake will be increased
        // by the account's stake amount
        if (scenario.awardsToNode() && !modifiedAccount.deleted()) {
            final var modifiedStakedNodeId = modifiedAccount.stakedNodeId();
            // We need the latest updates to balance and stakedToMe for the account in modifications also
            // to be reflected in stake awarded. So use the modifiedAccount instead of originalAccount
            if (modifiedStakedNodeId != SENTINEL_NODE_ID) {
                stakeInfoHelper.awardStake(modifiedStakedNodeId, modifiedAccount, stakingInfoStore);
            }
        }
    }

    public boolean shouldUpdateStakeAtStartOfLastRewardPeriod(@Nullable final Account account, final boolean isRewarded, final long reward, @NonNull final ReadableNetworkStakingRewardsStore stakingRewardStore, @NonNull final Instant consensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long rewardableStakeStartFor(final boolean rewardsActivated, @NonNull final Account account) {
        if (!rewardsActivated || account.declineReward()) {
            return 0;
        }
        final var startPeriod = account.stakePeriodStart();
        final var currentPeriod = stakePeriodManager.currentStakePeriod();
        if (startPeriod >= currentPeriod) {
            return 0;
        } else {
            if (isRewardedSinceLastStakeMetaChange(account) && (startPeriod == currentPeriod - 1)) {
                // Special case---this account was already rewarded today, so its current stake
                // has almost certainly changed from what it was at the start of the day
                return account.stakeAtStartOfLastRewardedPeriod();
            } else {
                return roundedToHbar(totalStake(account));
            }
        }
    }

    private void decreaseStakeRewardAccountBalance(final Map<AccountID, Long> rewardsPaid, final AccountID stakingRewardAccountId, final WritableAccountStore writableAccountStore) {
        if (!rewardsPaid.isEmpty()) {
            long totalPaidRewards = 0L;
            for (final var value : rewardsPaid.values()) {
                totalPaidRewards += value;
            }
            if (totalPaidRewards > 0) {
                final var stakingRewardAccount = writableAccountStore.get(stakingRewardAccountId);
                final var finalBalance = stakingRewardAccount.tinybarBalance() - totalPaidRewards;
                final var copy = stakingRewardAccount.copyBuilder();
                copy.tinybarBalance(finalBalance);
                writableAccountStore.put(copy.build());
            }
        }
    }

    private void updateStakedToMeFor(@Nullable final AccountID stakeeId, final long roundedFinalBalance, @NonNull final WritableAccountStore writableStore) {
        // stakeeId is null when SENTINEL_ACCOUNT_ID sent as staked_account_id in update crypto transaction
        if (stakeeId != null) {
            final var stakee = writableStore.get(stakeeId);
            if (stakee == null) {
                // This should be impossible, we try to enforce staking only to existing accounts; but
                // it doesn't justify failing a user transaction, so we just log it
                log.error("Stakee account {} not found in the store", stakeeId);
                return;
            }
            final var initialStakedToMe = stakee.stakedToMe();
            final var finalStakedToMe = initialStakedToMe + roundedFinalBalance;
            if (finalStakedToMe < 0) {
                log.error("StakedToMe for account {} is negative after reward distribution, set it to 0", stakeeId);
            }
            final var copy = stakee.copyBuilder().stakedToMe(finalStakedToMe < 0 ? 0 : finalStakedToMe).build();
            writableStore.put(copy);
        }
    }
}
