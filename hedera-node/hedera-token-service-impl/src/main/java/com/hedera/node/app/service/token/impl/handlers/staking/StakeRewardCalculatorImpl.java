// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.StakingNodeInfo;
import com.hedera.node.app.service.token.ReadableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.api.StakingRewardsApi;
import com.hedera.node.app.service.token.impl.WritableStakingInfoStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class manages calculations of staking rewards.
 */
@Singleton
public class StakeRewardCalculatorImpl implements StakeRewardCalculator {

    private final StakePeriodManager stakePeriodManager;

    /**
     * Default constructor for injection.
     * @param stakePeriodManager the stake period manager
     */
    @Inject
    public StakeRewardCalculatorImpl(@NonNull final StakePeriodManager stakePeriodManager) {
        this.stakePeriodManager = stakePeriodManager;
    }

    @Override
    public long computePendingReward(@NonNull final Account account, @NonNull final WritableStakingInfoStore stakingInfoStore, @NonNull final ReadableNetworkStakingRewardsStore rewardsStore, @NonNull final Instant consensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long estimatePendingRewards(@NonNull final Account account, @Nullable final StakingNodeInfo nodeStakingInfo, @NonNull final ReadableNetworkStakingRewardsStore rewardsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long epochSecondAtStartOfPeriod(final long stakePeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static long computeRewardFromDetails(@NonNull final Account account, @Nullable final StakingNodeInfo nodeStakingInfo, final long currentStakePeriod, final long effectiveStart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
