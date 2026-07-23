// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.entityid.impl;

import static com.hedera.node.app.service.entityid.impl.schemas.V0490EntityIdSchema.ENTITY_ID_STATE_ID;
import static com.hedera.node.app.service.entityid.impl.schemas.V0590EntityIdSchema.ENTITY_COUNTS_STATE_ID;
import static com.hedera.node.app.service.entityid.impl.schemas.V0730EntityIdSchema.HIGHEST_NODE_ID_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.node.state.entity.EntityCounts;
import com.hedera.hapi.platform.state.NodeId;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityIdStore;
import com.swirlds.state.spi.WritableSingletonState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A writeable store for entity ids.
 */
public class WritableEntityIdStoreImpl extends ReadableEntityIdStoreImpl implements WritableEntityIdStore {

    /**
     * The underlying data storage class that holds the entity id data.
     */
    private final WritableSingletonState<EntityNumber> entityIdState;

    private final WritableSingletonState<EntityCounts> entityCountsState;

    private final WritableSingletonState<NodeId> nodeIdState;

    /**
     * Create a new {@link WritableEntityIdStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public WritableEntityIdStoreImpl(@NonNull final WritableStates states) {
        super(states);
        requireNonNull(states);
        this.entityIdState = states.getSingleton(ENTITY_ID_STATE_ID);
        this.entityCountsState = states.getSingleton(ENTITY_COUNTS_STATE_ID);
        this.nodeIdState = states.getSingleton(HIGHEST_NODE_ID_STATE_ID);
    }

    @Override
    public long incrementEntityNumAndGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long incrementHighestNodeIdAndGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void incrementEntityTypeCount(final EntityType entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void adjustEntityCount(final EntityType entityType, final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void decrementEntityTypeCounter(final EntityType entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateHighestNodeIdIfLarger(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
