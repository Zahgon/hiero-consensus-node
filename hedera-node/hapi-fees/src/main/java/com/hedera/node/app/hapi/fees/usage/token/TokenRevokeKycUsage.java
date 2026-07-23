// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage.token;

import com.hedera.node.app.hapi.fees.usage.TxnUsageEstimator;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.TransactionBody;

public class TokenRevokeKycUsage extends TokenTxnUsage<TokenRevokeKycUsage> {

    private TokenRevokeKycUsage(TransactionBody tokenRevokeKycOp, TxnUsageEstimator usageEstimator) {
        super(tokenRevokeKycOp, usageEstimator);
    }

    public static TokenRevokeKycUsage newEstimate(TransactionBody tokenRevokeKycOp, TxnUsageEstimator usageEstimator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    TokenRevokeKycUsage self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FeeData get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
