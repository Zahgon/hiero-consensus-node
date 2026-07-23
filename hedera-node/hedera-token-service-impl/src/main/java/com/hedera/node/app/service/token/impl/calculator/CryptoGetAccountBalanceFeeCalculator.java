// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.calculator;

import static org.hiero.hapi.fees.FeeScheduleUtils.lookupServiceFee;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.node.app.spi.fees.QueryFeeCalculator;
import com.hedera.node.app.spi.fees.SimpleFeeContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.hapi.fees.FeeResult;
import org.hiero.hapi.support.fees.FeeSchedule;
import org.hiero.hapi.support.fees.ServiceFeeDefinition;

/**
 * Fee calculator for {@link HederaFunctionality#CRYPTO_GET_ACCOUNT_BALANCE} queries.
 * <p>
 * Note: This is a free query (extends FreeQueryHandler), but we provide
 * a calculator for completeness in the simple fees system.
 */
public class CryptoGetAccountBalanceFeeCalculator implements QueryFeeCalculator {

    @Override
    public void accumulateNodePayment(@NonNull Query query, @NonNull SimpleFeeContext simpleFeeContext, @NonNull FeeResult feeResult, @NonNull FeeSchedule feeSchedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Query.QueryOneOfType getQueryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
