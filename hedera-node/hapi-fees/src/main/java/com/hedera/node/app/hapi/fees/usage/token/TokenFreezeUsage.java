// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import com.hedera.node.app.hapi.fees.usage.TxnUsageEstimator;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.TransactionBody;

public class TokenFreezeUsage extends TokenTxnUsage<TokenFreezeUsage> {

    private TokenFreezeUsage(TransactionBody tokenFreezeOp, TxnUsageEstimator usageEstimator) {
        super(tokenFreezeOp, usageEstimator);
    }

    public static TokenFreezeUsage newEstimate(TransactionBody tokenFreezeOp, TxnUsageEstimator usageEstimator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    TokenFreezeUsage self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
