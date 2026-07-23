// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Nft;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.hedera.node.app.service.token.impl.schemas.V0490TokenSchema;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;
import java.util.Set;

/**
 * Provides write methods for modifying underlying data storage mechanisms for
 * working with NFTs.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 * This class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableNftStore extends ReadableNftStoreImpl {

    /**
     * The underlying data storage class that holds the NFT data.
     */
    private final WritableKVState<NftID, Nft> nftState;

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableNftStore} instance.
     *
     * @param states The state to use.
     */
    public WritableNftStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        this.nftState = states.get(V0490TokenSchema.NFTS_STATE_ID);
        this.entityCounters = entityCounters;
    }

    public void put(@NonNull final Nft nft) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(@NonNull final Nft nft) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<NftID> modifiedNfts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(@NonNull final NftID serialNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(@NonNull final TokenID tokenId, final long serialNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Nft getOriginalValue(@NonNull final NftID nftId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void requireNotDefault(@NonNull final NftID nftId) {
        if (nftId.equals(NftID.DEFAULT)) {
            throw new IllegalArgumentException("Nft ID cannot be default");
        }
    }
}
