// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.addressbook.Node;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityIdStore;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

/**
 * Provides write methods for modifying underlying data storage mechanisms for
 * working with Nodes.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 * This class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableNodeStore extends ReadableNodeStoreImpl {

    private final WritableEntityIdStore writableEntityIdStore;

    /**
     * Create a new {@link WritableNodeStore} instance.
     *
     * @param states The state to use.
     */
    public WritableNodeStore(@NonNull final WritableStates states, @NonNull final WritableEntityIdStore entityIdStore) {
        super(states, entityIdStore);
        this.writableEntityIdStore = entityIdStore;
    }

    @Override
    protected WritableKVState<EntityNumber, Node> nodesState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(@NonNull final Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrement(@NonNull final Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putWithExplicitId(@NonNull final Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(final long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<EntityNumber> modifiedNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
