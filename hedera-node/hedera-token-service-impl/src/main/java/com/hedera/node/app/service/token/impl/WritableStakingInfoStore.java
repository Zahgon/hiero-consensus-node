// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.node.state.token.StakingNodeInfo;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityIdStore;
import com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Provides write methods for modifying underlying data storage mechanisms for working with
 * a node's staking information.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 */
public class WritableStakingInfoStore extends ReadableStakingInfoStoreImpl {

    /**
     * The underlying data storage class that holds the staking data.
     */
    private final WritableKVState<EntityNumber, StakingNodeInfo> stakingInfoState;

    private final WritableEntityIdStore entityCounters;

    /**
     * Create a new {@link WritableStakingInfoStore} instance.
     *
     * @param states         The state to use
     * @param entityCounters
     */
    public WritableStakingInfoStore(@NonNull final WritableStates states, final WritableEntityIdStore entityCounters) {
        super(states, entityCounters);
        requireNonNull(states);
        this.stakingInfoState = states.get(V0490TokenSchema.STAKING_INFOS_STATE_ID);
        this.entityCounters = requireNonNull(entityCounters);
    }

    public void put(final long nodeId, @NonNull final StakingNodeInfo stakingNodeInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(final long nodeId, @NonNull final StakingNodeInfo stakingNodeInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public StakingNodeInfo getOriginalValue(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
