// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.handlers.staking;

import static com.hedera.node.app.service.token.impl.handlers.staking.EndOfStakingPeriodUtils.asStakingRewardBuilder;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.roundedToHbar;
import static com.hedera.node.app.service.token.impl.handlers.staking.StakingUtilities.totalStake;
import static java.util.Collections.nCopies;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.state.token.NetworkStakingRewards;
import com.hedera.hapi.node.state.token.StakingNodeInfo;
import com.hedera.node.app.service.token.impl.WritableNetworkStakingRewardsStore;
import com.hedera.node.app.service.token.impl.WritableStakingInfoStore;
import com.hedera.node.app.spi.info.NetworkInfo;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.StakingConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Helper class for mutating staking info in the {@link WritableStakingInfoStore}.
 */
@Singleton
public class StakeInfoHelper {

    private static final Logger log = LogManager.getLogger(StakeInfoHelper.class);

    private static final String POST_UPGRADE_MEMO = "Post upgrade stake adjustment record";

    /**
     * Default constructor for injection.
     */
    @Inject
    public StakeInfoHelper() {
        // Needed for Dagger injection
    }

    public void increaseUnclaimedStakeRewards(@NonNull final Long nodeId, final long amount, @NonNull final WritableStakingInfoStore stakingInfoStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void awardStake(@NonNull final Long nodeId, @NonNull final Account account, @NonNull final WritableStakingInfoStore stakingInfoStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void withdrawStake(@NonNull final Long nodeId, @NonNull final Account account, @NonNull final WritableStakingInfoStore stakingInfoStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void adjustPostUpgradeStakes(@NonNull final NetworkInfo networkInfo, @NonNull final Configuration config, @NonNull final WritableStakingInfoStore infoStore, @NonNull final WritableNetworkStakingRewardsStore rewardsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void completeUpdateFromNewAddressBook(@NonNull final WritableStakingInfoStore store, @NonNull final List<NodeInfo> nodeInfos, @NonNull final Configuration config) {
        final var stakingConfig = config.getConfigData(StakingConfig.class);
        final var numRewardHistoryStoredPeriods = stakingConfig.rewardHistoryNumStoredPeriods();
        final long maxStakePerNode = stakingConfig.maxStake();
        for (final var nodeId : nodeInfos) {
            final var stakingInfo = store.get(nodeId.nodeId());
            if (stakingInfo != null) {
                if (stakingInfo.maxStake() != maxStakePerNode) {
                    store.put(nodeId.nodeId(), stakingInfo.copyBuilder().maxStake(maxStakePerNode).build());
                }
            } else {
                final var newNodeStakingInfo = StakingNodeInfo.newBuilder().nodeNumber(nodeId.nodeId()).maxStake(maxStakePerNode).minStake(stakingConfig.minStake()).rewardSumHistory(nCopies(numRewardHistoryStoredPeriods + 1, 0L).toArray(Long[]::new)).weight(0).build();
                store.putAndIncrementCount(nodeId.nodeId(), newNodeStakingInfo);
            }
        }
    }
}
