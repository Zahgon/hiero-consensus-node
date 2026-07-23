// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.api;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.hedera.node.app.service.token.TokenService;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.service.token.impl.ReadableAccountStoreImpl;
import com.hedera.node.app.service.token.impl.ReadableTokenRelationStoreImpl;
import com.hedera.node.app.service.token.impl.ReadableTokenStoreImpl;
import com.hedera.node.app.service.token.impl.handlers.transfer.CustomFeeAssessmentStep;
import com.hedera.node.app.spi.api.ServiceApiProvider;
import com.hedera.node.app.spi.fees.NodeFeeAccumulator;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Provides {@link TokenServiceApi} instances.
 */
public enum TokenServiceApiProvider implements ServiceApiProvider<TokenServiceApi> {

    /**
     * The singleton instance.
     */
    TOKEN_SERVICE_API_PROVIDER;

    @Override
    public String serviceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TokenServiceApi newInstance(@NonNull final Configuration configuration, @NonNull final WritableStates writableStates, @NonNull final WritableEntityCounters entityCounters, @NonNull final NodeFeeAccumulator nodeFeeAccumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
