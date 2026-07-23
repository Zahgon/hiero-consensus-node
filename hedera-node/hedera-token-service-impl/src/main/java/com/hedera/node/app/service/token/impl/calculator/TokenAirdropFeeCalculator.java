// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.token.impl.calculator;

import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import com.hedera.hapi.node.token.CryptoTransferTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.fees.SimpleFeeContext;
import com.hedera.node.config.data.TokensConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.hapi.fees.FeeResult;
import org.hiero.hapi.support.fees.FeeSchedule;

public class TokenAirdropFeeCalculator extends CryptoTransferFeeCalculator {

    @Override
    public void accumulateServiceFee(@NonNull final TransactionBody txnBody, @NonNull final SimpleFeeContext simpleFeeContext, @NonNull final FeeResult feeResult, @NonNull final FeeSchedule feeSchedule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransactionBody.DataOneOfType getTransactionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
