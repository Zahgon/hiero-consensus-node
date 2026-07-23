// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static com.hedera.node.app.service.token.impl.TokenServiceImpl.HBARS_TO_TINYBARS;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Fraction;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.token.NetworkStakingRewards;
import com.hedera.hapi.node.state.token.StakingNodeInfo;
import com.hedera.hapi.node.transaction.NodeStake;
import com.hedera.hapi.node.transaction.NodeStakeUpdateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.token.ReadableNetworkStakingRewardsStore;
import com.hedera.node.config.data.StakingConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

/**
 * This class includes utility methods for dealing with staking period calculations (the updates to
 * staking performed at the end of each staking period). That said, <b>these methods should NOT
 * update any state</b> (e.g. by passing in a writable store)
 */
public final class EndOfStakingPeriodUtils {

    private EndOfStakingPeriodUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static String readableNonZeroHistory(@NonNull final List<Long> rewardSumHistory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeStake fromStakingInfo(final long rewardRate, @NonNull final StakingNodeInfo stakingNodeInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NetworkStakingRewards.Builder asStakingRewardBuilder(@NonNull final ReadableNetworkStakingRewardsStore networkRewardsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransactionBody.Builder newNodeStakeUpdateBuilder(@NonNull final Timestamp stakingPeriodEnd, @NonNull final List<NodeStake> nodeStakes, @NonNull final StakingConfig stakingConfig, final long totalStakedRewardStart, final long maxPerHbarRewardRate, final long reservedStakingRewards, final long unreservedStakingRewardBalance, @NonNull final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeStakeUpdateTransactionBody newNodeStakeUpdate(@NonNull final Timestamp stakingPeriodEnd, @NonNull final List<NodeStake> nodeStakes, @NonNull final StakingConfig stakingConfig, final long totalStakedRewardStart, final long maxPerHbarRewardRate, final long reservedStakingRewards, final long unreservedStakingRewardBalance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timestamp lastInstantOfPreviousPeriodFor(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Stores both the new reward sum history and the new per-hbar reward rate for a node.
     */
    public record RewardSumHistory(List<Long> rewardSumHistory, long pendingRewardRate) {
    }

    public static RewardSumHistory computeExtendedRewardSumHistory(@NonNull final StakingNodeInfo currentInfo, final long perHbarRate, final long maxPerHbarRate, final boolean requireMinStakeToReward) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Stores both the new stake and the new stakeRewardStart for a node.
     */
    public record StakeResult(long stake, long stakeRewardStart) {
    }

    @NonNull
    public static StakeResult computeNewStakes(@NonNull final StakingNodeInfo stakingInfo, @NonNull final StakingConfig stakingConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
