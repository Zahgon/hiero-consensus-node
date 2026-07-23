// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.NftID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Nft;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Provides read-only methods for interacting with the underlying data storage mechanisms for
 * working with Nfts.
 */
public interface ReadableNftStore {

    @Nullable
    default Nft get(@NonNull final TokenID id, final long serialNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets {@link Nft} data for a given {@link NftID}.
     * @param id the unique token id to look up
     * @return the {@link Nft} data for the given unique token id, {@code null} if the id doesn't exist
     */
    @Nullable
    Nft get(@NonNull NftID id);

    /**
     * Returns the number of nfts in the state.
     * @return the number of nfts in the state
     */
    long sizeOfState();

    default void warm(@NonNull final NftID nftID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
