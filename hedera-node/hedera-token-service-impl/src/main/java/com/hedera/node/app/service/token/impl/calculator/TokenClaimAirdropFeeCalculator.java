// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.calculator;

import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static org.hiero.hapi.fees.FeeScheduleUtils.lookupServiceFee;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.fees.ServiceFeeCalculator;
import com.hedera.node.app.spi.fees.SimpleFeeContext;
import com.hedera.node.config.data.TokensConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.hapi.fees.FeeResult;
import org.hiero.hapi.support.fees.FeeSchedule;
import org.hiero.hapi.support.fees.ServiceFeeDefinition;

public class TokenClaimAirdropFeeCalculator implements ServiceFeeCalculator {

    @Override
    public void accumulateServiceFee(@NonNull final TransactionBody txnBody, @NonNull SimpleFeeContext simpleFeeContext, @NonNull final FeeResult feeResult, @NonNull final FeeSchedule feeSchedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody.DataOneOfType getTransactionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
