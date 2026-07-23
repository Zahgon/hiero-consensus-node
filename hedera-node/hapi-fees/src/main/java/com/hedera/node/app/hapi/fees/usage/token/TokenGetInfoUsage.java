// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import static com.hedera.node.app.hapi.fees.usage.token.entities.TokenEntitySizes.TOKEN_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import com.hedera.node.app.hapi.fees.usage.QueryUsage;
import com.hedera.node.app.hapi.utils.fee.FeeBuilder;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.Query;
import java.util.Optional;

public class TokenGetInfoUsage extends QueryUsage {

    private TokenGetInfoUsage(final Query query) {
        super(query.getTokenGetInfo().getHeader().getResponseType());
        addTb(BASIC_ENTITY_ID_SIZE);
        addRb(TOKEN_ENTITY_SIZES.fixedBytesInTokenRepr());
    }

    public static TokenGetInfoUsage newEstimate(final Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentAdminKey(final Optional<Key> adminKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentWipeKey(final Optional<Key> wipeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentSupplyKey(final Optional<Key> supplyKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentFreezeKey(final Optional<Key> freezeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentKycKey(final Optional<Key> kycKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentPauseKey(final Optional<Key> pauseKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentMetadataKey(final Optional<Key> metadataKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentMemo(final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentName(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentSymbol(final String symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentlyUsingAutoRenewAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetInfoUsage givenCurrentMetadata(final String metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
