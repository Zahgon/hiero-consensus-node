// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import com.google.common.annotations.VisibleForTesting;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.service.token.ReadableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.api.StakingRewardsApi;
import com.hedera.node.config.ConfigProvider;
import com.hedera.node.config.data.StakingConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.time.InstantSource;
import java.time.ZoneId;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class manages the current stake period and the previous stake period.
 */
@Singleton
public class StakePeriodManager {

    /**
     * The UTC time zone.
     */
    public static final ZoneId ZONE_UTC = ZoneId.of("UTC");

    /**
     * The default staking period in minutes.
     */
    public static final long DEFAULT_STAKING_PERIOD_MINS = 1440L;

    private final int numStoredPeriods;

    private final long stakingPeriodMins;

    private final InstantSource instantSource;

    private long currentStakePeriod;

    private long prevConsensusSecs;

    /**
     * Default constructor for injection.
     * @param configProvider the configuration provider
     */
    @Inject
    public StakePeriodManager(@NonNull final ConfigProvider configProvider, @NonNull final InstantSource instantSource) {
        final var config = configProvider.getConfiguration().getConfigData(StakingConfig.class);
        numStoredPeriods = config.rewardHistoryNumStoredPeriods();
        stakingPeriodMins = config.periodMins();
        this.instantSource = Objects.requireNonNull(instantSource);
    }

    public long epochSecondAtStartOfPeriod(final long stakePeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCurrentStakePeriodFor(@NonNull final Instant consensusNow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long currentStakePeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRewardable(final long stakePeriodStart, @NonNull final ReadableNetworkStakingRewardsStore networkRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long firstNonRewardableStakePeriod(@NonNull final ReadableNetworkStakingRewardsStore rewardsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long effectivePeriod(final long stakePeriodStart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ----------------------- estimated stake periods ----------------------- */
    public long estimatedCurrentStakePeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long estimatedFirstNonRewardableStakePeriod(@NonNull final ReadableNetworkStakingRewardsStore networkRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEstimatedRewardable(final long stakePeriodStart, @NonNull final ReadableNetworkStakingRewardsStore networkRewards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long startUpdateFor(@Nullable final Account originalAccount, @NonNull final Account modifiedAccount, final boolean rewarded, final boolean stakeMetaChanged) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public long getPrevConsensusSecs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
