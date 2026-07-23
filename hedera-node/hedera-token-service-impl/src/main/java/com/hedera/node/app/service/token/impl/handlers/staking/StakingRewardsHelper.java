// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static com.hedera.node.app.hapi.utils.CommonUtils.clampedAdd;
import static com.hedera.node.app.service.token.api.AccountSummariesApi.SENTINEL_NODE_ID;
import static com.hedera.node.app.service.token.impl.TokenServiceImpl.HBARS_TO_TINYBARS;
import static com.hedera.node.app.service.token.impl.comparator.TokenComparators.ACCOUNT_AMOUNT_COMPARATOR;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.hasStakeMetaChanges;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.StakingNodeInfo;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.WritableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableStakingInfoStore;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.StakingConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Helper class for staking reward calculations.
 */
@Singleton
public class StakingRewardsHelper {

    private static final Logger log = LogManager.getLogger(StakingRewardsHelper.class);

    /**
     * The maximum pending rewards that can be paid out in a single staking period, which is 50B hbar.
     */
    public static final long MAX_PENDING_REWARDS = 50_000_000_000L * HBARS_TO_TINYBARS;

    private final boolean assumeContiguousPeriods;

    /**
     * Default constructor for injection.
     */
    @Inject
    public StakingRewardsHelper(@NonNull final ConfigProvider configProvider) {
        requireNonNull(configProvider);
        this.assumeContiguousPeriods = configProvider.getConfiguration().getConfigData(StakingConfig.class).assumeContiguousPeriods();
    }

    public static Set<AccountID> getAllRewardReceivers(final WritableAccountStore writableAccountStore, final Set<AccountID> stakeToMeRewardReceivers, @NonNull final Set<AccountID> explicitRewardReceivers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private enum FilterType {

        IS_CANONICAL_REWARD_SITUATION, IS_STAKED_TO_NODE
    }

    private static void addIdsInRewardSituation(@NonNull final WritableAccountStore writableAccountStore, @NonNull final Collection<AccountID> ids, @NonNull final Set<AccountID> possibleRewardReceivers, @NonNull final FilterType filterType) {
        for (final AccountID id : ids) {
            if (filterType == FilterType.IS_CANONICAL_REWARD_SITUATION) {
                final var modifiedAcct = requireNonNull(writableAccountStore.get(id));
                final var originalAcct = writableAccountStore.getOriginalValue(id);
                if (isRewardSituation(modifiedAcct, originalAcct)) {
                    possibleRewardReceivers.add(id);
                }
            } else {
                if (isCurrentlyStakedToNode(writableAccountStore.get(id))) {
                    possibleRewardReceivers.add(id);
                }
            }
        }
    }

    /**
     * Returns true if the account is staked to a node and the current transaction modified the stakedToMe field
     * (by changing balance of the current account or the account which is staking to current account) or
     * declineReward or the stakedId field.
     *
     * @param modifiedAccount the account which is modified in the current transaction and is in modifications
     * @param originalAccount the account before the current transaction
     * @return true if the account is staked to a node and the current transaction modified the stakedToMe field
     */
    private static boolean isRewardSituation(@NonNull final Account modifiedAccount, @Nullable final Account originalAccount) {
        requireNonNull(modifiedAccount);
        if (originalAccount == null || originalAccount.stakedNodeIdOrElse(SENTINEL_NODE_ID) == SENTINEL_NODE_ID) {
            return false;
        }
        // No need to check for stakeMetaChanges again here, since they are captured in possibleRewardReceivers
        // in previous step
        final var hasBalanceChange = modifiedAccount.tinybarBalance() != originalAccount.tinybarBalance();
        final var hasStakeMetaChanges = hasStakeMetaChanges(originalAccount, modifiedAccount);
        return hasBalanceChange || hasStakeMetaChanges;
    }

    public static boolean requiresExternalization(@NonNull final Map<AccountID, Long> rewardsPaid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void decreasePendingRewardsBy(@NonNull final WritableStakingInfoStore stakingInfoStore, @NonNull final WritableNetworkStakingRewardsStore stakingRewardsStore, final long amount, @NonNull final Long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StakingNodeInfo increasePendingRewardsBy(@NonNull final WritableNetworkStakingRewardsStore stakingRewardsStore, final long amount, @NonNull final StakingNodeInfo currStakingInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<AccountAmount> asAccountAmounts(@NonNull final Map<AccountID, Long> balanceAdjustments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isCurrentlyStakedToNode(@Nullable final Account account) {
        // Null check here because it's possible for the contract service to naively
        // list the id of an account that doesn't exist in the store, but was created
        // and then reverted inside an overall successful transaction
        return account != null && account.stakedNodeIdOrElse(SENTINEL_NODE_ID) != SENTINEL_NODE_ID;
    }
}
