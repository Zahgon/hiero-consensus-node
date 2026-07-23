// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema.STAKING_NETWORK_REWARDS_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.token.NetworkStakingRewards;
import com.hedera.node.app.service.token.ReadableNetworkStakingRewardsStore;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Default implementation of {@link ReadableNetworkStakingRewardsStore}.
 */
public class ReadableNetworkStakingRewardsStoreImpl implements ReadableNetworkStakingRewardsStore {

    /**
     * The underlying data storage class that holds staking reward data for all nodes.
     */
    private final ReadableSingletonState<NetworkStakingRewards> stakingRewardsState;

    /**
     * Create a new {@link ReadableNetworkStakingRewardsStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public ReadableNetworkStakingRewardsStoreImpl(@NonNull final ReadableStates states) {
        this.stakingRewardsState = requireNonNull(states).getSingleton(STAKING_NETWORK_REWARDS_STATE_ID);
    }

    @Override
    public boolean isStakingRewardsActivated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long totalStakeRewardStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long totalStakedStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long pendingRewards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NetworkStakingRewards get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
