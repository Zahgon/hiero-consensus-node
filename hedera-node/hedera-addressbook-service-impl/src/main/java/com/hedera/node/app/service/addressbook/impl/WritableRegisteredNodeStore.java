// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.addressbook.RegisteredNode;
import com.hedera.hapi.node.state.common.EntityNumber;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityIdStore;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Writable store for registered nodes.
 */
public class WritableRegisteredNodeStore extends ReadableRegisteredNodeStoreImpl {

    private final WritableEntityIdStore writableEntityIdStore;

    public WritableRegisteredNodeStore(@NonNull final WritableStates states, @NonNull final WritableEntityIdStore writableEntityIdStore) {
        super(states, writableEntityIdStore);
        this.writableEntityIdStore = requireNonNull(writableEntityIdStore);
    }

    @Override
    protected WritableKVState<EntityNumber, RegisteredNode> registeredNodesState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(@NonNull final RegisteredNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrement(@NonNull final RegisteredNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(final long registeredNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
