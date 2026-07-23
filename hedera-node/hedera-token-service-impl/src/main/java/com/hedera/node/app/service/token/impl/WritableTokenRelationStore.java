// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl;

import static com.hedera.node.app.service.token.impl.WritableAccountStore.requireNotDefault;
import static com.hedera.node.app.service.token.impl.WritableTokenStore.requireNotDefault;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.TokenID;
import com.hedera.hapi.node.state.common.EntityIDPair;
import com.hedera.hapi.node.state.token.TokenRelation;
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
 * working with TokenRelations.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 * This class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableTokenRelationStore extends ReadableTokenRelationStoreImpl {

    /**
     * The underlying data storage class that holds the token data.
     */
    private final WritableKVState<EntityIDPair, TokenRelation> tokenRelState;

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableTokenRelationStore} instance.
     *
     * @param states The state to use.
     */
    public WritableTokenRelationStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        this.tokenRelState = requireNonNull(states).get(V0490TokenSchema.TOKEN_RELS_STATE_ID);
        this.entityCounters = entityCounters;
    }

    public void put(@NonNull final TokenRelation tokenRelation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(@NonNull final TokenRelation tokenRelation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(@NonNull final TokenRelation tokenRelation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public TokenRelation getOriginalValue(@NonNull final AccountID accountId, @NonNull final TokenID tokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<EntityIDPair> modifiedTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
