// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.token.Token;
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
 * working with Tokens.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 * This class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableTokenStore extends ReadableTokenStoreImpl {

    /**
     * The underlying data storage class that holds the token data.
     */
    private final WritableKVState<TokenID, Token> tokenState;

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableTokenStore} instance.
     *
     * @param states The state to use.
     */
    public WritableTokenStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        this.tokenState = states.get(V0490TokenSchema.TOKENS_STATE_ID);
        this.entityCounters = entityCounters;
    }

    public void put(@NonNull final Token token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(@NonNull final Token token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long sizeOfState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<TokenID> modifiedTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Token getOriginalValue(@NonNull final TokenID tokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void requireNotDefault(@NonNull final TokenID tokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
