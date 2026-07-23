// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.api;

import static com.hedera.node.app.service.token.Units.HBARS_TO_TINYBARS;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.event.stream.LinkedObjectStreamUtilities.getPeriod;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.StakingNodeInfo;
import com.hedera.node.app.service.token.ReadableStakingInfoStore;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Methods for computing an account's pending staking rewards.
 */
public interface StakingRewardsApi {

    /**
     * Logger for this interface.
     */
    Logger log = LogManager.getLogger(StakingRewardsApi.class);

    /**
     * Constant for time conversion from minutes to seconds.
     */
    int MINUTES_TO_SECONDS = 60;

    /**
     * Constant for time conversion from minutes to milliseconds.
     */
    long MINUTES_TO_MILLISECONDS = 60_000L;

    /**
     * Constant for daily staking period in minutes.
     */
    long DAILY_STAKING_PERIOD_MINS = 1440L;

    /**
     * Constant for UTC time zone.
     */
    ZoneId ZONE_UTC = ZoneId.of("UTC");

    static long computeRewardFromDetails(@NonNull final Account account, @Nullable final StakingNodeInfo nodeStakingInfo, final long currentStakePeriod, final long stakePeriodStart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long estimatePendingReward(final int numStoredPeriods, final long stakePeriodMins, final boolean areRewardsActive, @NonNull final Account account, @NonNull final ReadableStakingInfoStore readableStakingInfoStore, @NonNull final Instant estimatedConsensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isEstimatedRewardable(final long stakePeriodMins, final long stakePeriodStart, final boolean areRewardsActive, @NonNull final Instant estimatedConsensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long estimatedCurrentStakePeriod(final long stakingPeriodMins, @NonNull final Instant estimatedConsensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long stakePeriodAt(@NonNull final Instant then, final long stakePeriodMins) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long epochSecondAtStartOfPeriod(final long stakePeriod, final long stakePeriodMins) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long clampedStakePeriodStart(final long stakePeriodStart, final long currentStakePeriod, final int numStoredPeriods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long rewardFor(@NonNull final Account account, @NonNull final List<Long> rewardSumHistory, final long currentStakePeriod, final long effectiveStart) {
        final var rewardFrom = (int) (currentStakePeriod - 1 - effectiveStart);
        if (rewardFrom <= 0) {
            return 0;
        }
        final var firstRewardSum = rewardSumHistory.getFirst();
        final var rewardFromSum = rewardSumHistory.get(rewardFrom);
        if (account.stakeAtStartOfLastRewardedPeriod() != -1) {
            final var rewardFromMinus1Sum = rewardSumHistory.get(rewardFrom - 1);
            // Two-step computation; first, the reward from the last period the account changed its
            // stake in...
            return account.stakeAtStartOfLastRewardedPeriod() / HBARS_TO_TINYBARS * (rewardFromMinus1Sum - rewardFromSum) + // ...and second, the reward for all following periods
            totalStake(account) / HBARS_TO_TINYBARS * (firstRewardSum - rewardFromMinus1Sum);
        } else {
            return totalStake(account) / HBARS_TO_TINYBARS * (firstRewardSum - rewardFromSum);
        }
    }

    private static long totalStake(@NonNull final Account account) {
        return account.tinybarBalance() + account.stakedToMe();
    }

    private static long estimatedFirstNonRewardableStakePeriod(final long stakingPeriodMins, final boolean stakingRewardsActive, @NonNull final Instant estimatedConsensusNow) {
        return stakingRewardsActive ? estimatedCurrentStakePeriod(stakingPeriodMins, estimatedConsensusNow) - 1 : Long.MIN_VALUE;
    }
}
