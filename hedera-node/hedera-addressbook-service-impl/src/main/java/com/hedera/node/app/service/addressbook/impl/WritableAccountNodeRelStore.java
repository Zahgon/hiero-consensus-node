// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.platform.state.NodeId;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Provides write methods for modifying underlying data storage mechanisms..
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 */
public class WritableAccountNodeRelStore extends ReadableAccountNodeRelStoreImpl {

    /**
     * Create a new {@link WritableAccountNodeRelStore} instance.
     *
     * @param states The state to use.
     */
    public WritableAccountNodeRelStore(@NonNull final WritableStates states) {
        super(states);
    }

    @Override
    protected WritableKVState<AccountID, NodeId> accountNodeRelState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(@NonNull final AccountID accountId, @NonNull Long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(@NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
