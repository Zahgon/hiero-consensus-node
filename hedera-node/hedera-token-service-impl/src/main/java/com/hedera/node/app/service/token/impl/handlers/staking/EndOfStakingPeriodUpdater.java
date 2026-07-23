// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static com.hedera.hapi.node.base.HederaFunctionality.NODE_STAKE_UPDATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.service.token.impl.TokenServiceImpl.HBARS_TO_TINYBARS;
import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.asStakingRewardBuilder;
import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.computeExtendedRewardSumHistory;
import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.computeNewStakes;
import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.lastInstantOfPreviousPeriodFor;
import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.newNodeStakeUpdateBuilder;
import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.readableNonZeroHistory;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.signedTxWith;
import static java.util.Objects.requireNonNull;
import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.transaction.ExchangeRateSet;
import com.hedera.hapi.node.transaction.NodeStake;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.ReadableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableStakingInfoStore;
import com.hedera.node.app.service.token.records.NodeStakeUpdateStreamBuilder;
import com.hedera.node.app.service.token.records.TokenContext;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.StakingConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Updates the stake and reward values for all nodes at the end of a staking period.
 */
@Singleton
public class EndOfStakingPeriodUpdater {

    private static final Logger log = LogManager.getLogger(EndOfStakingPeriodUpdater.class);

    // The exact choice of precision will not have a large effect on the per-hbar reward rate
    private static final MathContext MATH_CONTEXT = new MathContext(8, RoundingMode.DOWN);

    private final AccountsConfig accountsConfig;

    private final StakingRewardsHelper stakeRewardsHelper;

    private final EntityIdFactory entityIdFactory;

    public static final String END_OF_PERIOD_MEMO = "End of staking period calculation record";

    /**
     * Constructs an {@link EndOfStakingPeriodUpdater} instance.
     *
     * @param stakeRewardsHelper the staking rewards helper
     */
    @Inject
    public EndOfStakingPeriodUpdater(@NonNull final StakingRewardsHelper stakeRewardsHelper, @NonNull final ConfigProvider configProvider, @NonNull final EntityIdFactory entityIdFactory) {
        this.stakeRewardsHelper = stakeRewardsHelper;
        final var config = configProvider.getConfiguration();
        this.accountsConfig = config.getConfigData(AccountsConfig.class);
        this.entityIdFactory = entityIdFactory;
    }

    @Nullable
    public StreamBuilder updateNodes(@NonNull final TokenContext context, @NonNull final ExchangeRateSet exchangeRates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given the amount that was staked to reward at the start of the period that is now ending, returns
     * the effective per-hbar reward rate for the period.
     *
     * @param stakedToReward the amount of hbars staked to reward at the start of the ending period
     * @return the effective per-hbar reward rate for the period
     */
    private long rewardRateGiven(final long stakedToReward, @NonNull final ReadableAccountStore accountStore, @NonNull final ReadableNetworkStakingRewardsStore networkRewardsStore, @NonNull final StakingConfig stakingConfig) {
        // The balance that will be left in the rewards account after paying all pending rewards
        final var unreservedBalance = getRewardsBalance(accountStore) - networkRewardsStore.pendingRewards();
        // A number proportional to the unreserved balance, from 0 for empty, up to 1 at the threshold
        final var balanceRatio = ratioOf(unreservedBalance, stakingConfig.rewardBalanceThreshold());
        final var rewardRate = rescaledPerHbarRewardRate(balanceRatio, stakedToReward, stakingConfig.perHbarRewardRate(), stakingConfig.maxStakeRewarded());
        return stakedToReward < HBARS_TO_TINYBARS ? 0 : rewardRate;
    }

    /**
     * Given the {@code 0.0.800} unreserved balance and its threshold setting, returns the ratio of the balance to the
     * threshold, from 0 for empty, up to 1 at the threshold.
     *
     * @param unreservedBalance the balance in {@code 0.0.800} minus the pending rewards
     * @param thresholdBalance  the threshold balance setting
     * @return the ratio of the balance to the threshold, from 0 for empty, up to 1 at the threshold
     */
    private BigDecimal ratioOf(final long unreservedBalance, final long thresholdBalance) {
        return thresholdBalance > 0L ? BigDecimal.valueOf(Math.min(unreservedBalance, thresholdBalance)).divide(BigDecimal.valueOf(thresholdBalance), MATH_CONTEXT) : BigDecimal.ONE;
    }

    @VisibleForTesting
    long rescaledPerHbarRewardRate(@NonNull final BigDecimal balanceRatio, final long stakedToReward, final long maxRewardRate, final long maxStakeRewarded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getRewardsBalance(@NonNull final ReadableAccountStore accountStore) {
        return requireNonNull(accountStore.getAccountById(entityIdFactory.newAccountId(accountsConfig.stakingRewardAccount()))).tinybarBalance();
    }
}
