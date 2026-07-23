// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import static com.hedera.node.app.hapi.fees.usage.token.entities.NftEntitySizes.NFT_ENTITY_SIZES;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_ENTITY_ID_SIZE;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.INT_SIZE;
import com.google.protobuf.ByteString;
import com.hedera.node.app.hapi.fees.usage.QueryUsage;
import com.hederahashgraph.api.proto.java.Query;
import java.util.List;

public class TokenGetAccountNftInfosUsage extends QueryUsage {

    private static final long INT_SIZE_AS_LONG = INT_SIZE;

    public TokenGetAccountNftInfosUsage(final Query query) {
        super(query.getTokenGetAccountNftInfos().getHeader().getResponseType());
        addTb(BASIC_ENTITY_ID_SIZE);
        addTb(2 * INT_SIZE_AS_LONG);
    }

    public static TokenGetAccountNftInfosUsage newEstimate(final Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenGetAccountNftInfosUsage givenMetadata(final List<ByteString> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
