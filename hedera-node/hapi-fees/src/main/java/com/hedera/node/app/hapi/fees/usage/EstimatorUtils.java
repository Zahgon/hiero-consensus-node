// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.fees.usage;

import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.BASIC_TX_BODY_SIZE;
import com.hederahashgraph.api.proto.java.FeeComponents;
import com.hederahashgraph.api.proto.java.FeeData;
import com.hederahashgraph.api.proto.java.SubType;
import com.hederahashgraph.api.proto.java.TransactionBody;

public interface EstimatorUtils {

    /* A century of seconds */
    long MAX_ENTITY_LIFETIME = 100L * 365L * 24L * 60L * 60L;

    default long baseBodyBytes(TransactionBody txn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long nonDegenerateDiv(long dividend, int divisor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long relativeLifetime(TransactionBody txn, long expiry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long relativeLifetime(long now, long expiry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default long changeInBsUsage(long oldB, long oldLifetimeSecs, long newB, long newLifetimeSecs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long baseNetworkRbs();

    FeeData withDefaultTxnPartitioning(FeeComponents usage, SubType subType, long networkRbh, int numPayerKeys);

    FeeData withDefaultQueryPartitioning(FeeComponents usage);

    UsageEstimate baseEstimate(TransactionBody txn, SigUsage sigUsage);
}
