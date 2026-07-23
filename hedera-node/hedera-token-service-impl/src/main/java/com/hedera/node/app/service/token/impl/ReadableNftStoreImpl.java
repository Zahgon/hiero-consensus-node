// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.ReadableEntityCounters;
import com.hedera.node.app.service.token.ReadableNftStore;
import com.hedera.node.app.service.token.ReadableTokenStore;
import com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Default implementation of {@link ReadableTokenStore}.
 */
public class ReadableNftStoreImpl implements ReadableNftStore {

    /**
     * The underlying data storage class that holds the token data.
     */
    private final ReadableKVState<NftID, Nft> nftState;

    private final ReadableEntityCounters entityCounters;

    /**
     * Create a new {@link ReadableNftStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public ReadableNftStoreImpl(@NonNull final ReadableStates states, @NonNull final ReadableEntityCounters entityCounters) {
        requireNonNull(states);
        this.entityCounters = requireNonNull(entityCounters);
        this.nftState = states.get(V0490TokenSchema.NFTS_STATE_ID);
    }

    @Override
    @Nullable
    public Nft get(@NonNull final NftID nftId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long sizeOfState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void warm(@NonNull final NftID nftID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
