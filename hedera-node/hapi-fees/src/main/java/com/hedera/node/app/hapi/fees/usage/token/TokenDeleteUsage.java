// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import com.hedera.node.app.hapi.fees.usage.TxnUsageEstimator;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.TransactionBody;

public class TokenDeleteUsage extends TokenTxnUsage<TokenDeleteUsage> {

    public TokenDeleteUsage(TransactionBody tokenDeletionOp, TxnUsageEstimator usageEstimator) {
        super(tokenDeletionOp, usageEstimator);
    }

    public static TokenDeleteUsage newEstimate(TransactionBody tokenDeletionOp, TxnUsageEstimator usageEstimator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    TokenDeleteUsage self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
