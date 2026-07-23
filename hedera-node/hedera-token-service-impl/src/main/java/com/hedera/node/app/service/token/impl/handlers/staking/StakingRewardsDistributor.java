// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.service.token.impl.WritableAccountStore;
import com.hedera.node.app.service.token.impl.WritableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableStakingInfoStore;
import com.hedera.node.app.spi.workflows.record.DeleteCapableTransactionStreamBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Helper class for paying out staking rewards.
 * This is called for all accounts that are modified in state for the current transaction,
 * and are staking to a node
 */
@Singleton
public class StakingRewardsDistributor {

    private static final Logger log = LogManager.getLogger(StakingRewardsDistributor.class);

    private StakingRewardsHelper stakingRewardHelper;

    private StakeRewardCalculatorImpl rewardCalculator;

    /**
     * Default constructor for injection.
     * @param stakingRewardHelper the staking rewards helper
     * @param rewardCalculator the reward calculator
     */
    @Inject
    public StakingRewardsDistributor(@NonNull final StakingRewardsHelper stakingRewardHelper, @NonNull final StakeRewardCalculatorImpl rewardCalculator) {
        this.stakingRewardHelper = stakingRewardHelper;
        this.rewardCalculator = rewardCalculator;
    }

    public Map<AccountID, Long> payRewardsIfPending(@NonNull final Set<AccountID> possibleRewardReceivers, @NonNull final AccountID fundingAccountId, @NonNull final WritableAccountStore writableStore, @NonNull final WritableNetworkStakingRewardsStore stakingRewardsStore, @NonNull final WritableStakingInfoStore stakingInfoStore, @NonNull final Instant consensusNow, @NonNull final DeleteCapableTransactionStreamBuilder recordBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies the reward to the receiver. This is done by updating the receiver's balance.
     * @param reward The reward to apply.
     * @param receiver The account that will receive the reward.
     * @param writableStore The store to update the receiver's balance in.
     */
    private void applyReward(final long reward, final Account receiver, final WritableAccountStore writableStore) {
        final var finalBalance = receiver.tinybarBalance() + reward;
        final var copy = receiver.copyBuilder();
        copy.tinybarBalance(finalBalance);
        writableStore.put(copy.build());
    }
}
