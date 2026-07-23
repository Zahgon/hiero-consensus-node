// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.crypto;

import static com.hedera.node.app.hapi.fees.usage.crypto.entities.CryptoEntitySizes.CRYPTO_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.getAccountKeyStorageSize;
import com.hedera.node.app.hapi.fees.usage.QueryUsage;
import com.hederahashgraph.api.proto.java.Key;
import com.hederahashgraph.api.proto.java.Query;
import java.nio.charset.StandardCharsets;

public final class CryptoGetInfoUsage extends QueryUsage {

    private CryptoGetInfoUsage(final Query query) {
        super(query.getCryptoGetInfo().getHeader().getResponseType());
        addTb(BASIC_ENTITY_ID_SIZE);
        addRb(CRYPTO_ENTITY_SIZES.fixedBytesInAccountRepr());
    }

    public static CryptoGetInfoUsage newEstimate(final Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetInfoUsage givenCurrentKey(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetInfoUsage givenCurrentMemo(final String memo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetInfoUsage givenCurrentTokenAssocs(final int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CryptoGetInfoUsage givenCurrentlyUsingProxy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
