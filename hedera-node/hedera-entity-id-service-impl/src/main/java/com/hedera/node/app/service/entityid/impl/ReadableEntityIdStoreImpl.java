// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.entityid.impl;

import static com.hedera.node.app.service.entityid.impl.schemas.V0490EntityIdSchema.ENTITY_ID_STATE_ID;
import static com.hedera.node.app.service.entityid.impl.schemas.V0590EntityIdSchema.ENTITY_COUNTS_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.hapi.node.state.entity.EntityCounts;
import com.hedera.hapi.platform.state.NodeId;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.ReadableEntityIdStore;
import com.hedera.node.app.service.entityid.impl.schemas.V0730EntityIdSchema;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A writeable store for entity ids.
 */
public class ReadableEntityIdStoreImpl implements ReadableEntityIdStore {

    /**
     * The underlying data storage class that holds the entity id data.
     */
    private final ReadableSingletonState<EntityNumber> entityIdState;

    private final ReadableSingletonState<EntityCounts> entityCountsState;

    private final ReadableSingletonState<NodeId> nodeIdState;

    /**
     * Create a new {@link ReadableEntityIdStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public ReadableEntityIdStoreImpl(@NonNull final ReadableStates states) {
        requireNonNull(states);
        this.entityIdState = states.getSingleton(ENTITY_ID_STATE_ID);
        this.entityCountsState = states.getSingleton(ENTITY_COUNTS_STATE_ID);
        this.nodeIdState = states.getSingleton(V0730EntityIdSchema.HIGHEST_NODE_ID_STATE_ID);
    }

    @Override
    public long peekAtNextNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long peekAtNextNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add all getters for number of entities
    @Override
    public long numAccounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numTopics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numContractBytecodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numContractStorageSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numNfts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numTokenRelations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numSchedules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numAirdrops() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCounterFor(final EntityType entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
