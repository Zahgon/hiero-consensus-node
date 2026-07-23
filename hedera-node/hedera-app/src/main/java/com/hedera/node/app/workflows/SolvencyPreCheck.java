// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CALL;
import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_PAYER_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_TX_FEE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_TRANSACTION_BODY;
import static com.hedera.node.app.hapi.utils.fee.FeeBuilder.FEE_DIVISOR_FACTOR;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.OfferedFeeCheck;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.OfferedFeeCheck.CHECK_OFFERED_FEE;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.WorkflowCheck;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.WorkflowCheck.INGEST;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountAmount;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.SubType;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.node.app.fees.ExchangeRateManager;
import com.hedera.node.app.fees.FeeManager;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.authorization.Authorizer;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.workflows.InsufficientBalanceException;
import com.hedera.node.app.spi.workflows.InsufficientNetworkFeeException;
import com.hedera.node.app.spi.workflows.InsufficientNonFeeDebitsException;
import com.hedera.node.app.spi.workflows.InsufficientServiceFeeException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.store.ReadableStoreFactoryImpl;
import com.hedera.node.app.validation.ExpiryValidation;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Determines if the payer account set in the {@code TransactionID} is expected to be both willing and able to pay the
 * transaction fees.
 *
 * <p>For more details, please see
 * <a href="https://github.com/hashgraph/hedera-services/blob/master/docs/transaction-prechecks.md">...</a>
 */
@Singleton
public class SolvencyPreCheck {

    private final ExchangeRateManager exchangeRateManager;

    private final FeeManager feeManager;

    private final ExpiryValidation expiryValidation;

    private final Authorizer authorizer;

    @Inject
    public SolvencyPreCheck(@NonNull final ExchangeRateManager exchangeRateManager, @NonNull final FeeManager feeManager, @NonNull final ExpiryValidation expiryValidation, @NonNull final Authorizer authorizer) {
        this.exchangeRateManager = requireNonNull(exchangeRateManager, "exchangeRateManager must not be null");
        this.feeManager = requireNonNull(feeManager, "feeManager must not be null");
        this.expiryValidation = requireNonNull(expiryValidation, "expiryValidation must not be null");
        this.authorizer = requireNonNull(authorizer, "authorizer must not be null");
    }

    @NonNull
    public Account getPayerAccount(@NonNull final ReadableStoreFactory storeFactory, @NonNull final AccountID accountID) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkSolvency(@NonNull final TransactionInfo txInfo, @NonNull final Account account, @NonNull final Fees fees, // This is to match mono and pass HapiTest. Should reconsider later.
    // FUTURE ('#9550')
    @NonNull final WorkflowCheck workflowCheck) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkSolvency(@NonNull final TransactionBody txBody, @NonNull final AccountID payerID, @NonNull final HederaFunctionality functionality, @NonNull final Account account, @NonNull final Fees fees, // This is to match mono and pass HapiTest. Should reconsider later.
    // FUTURE ('#9550')
    @NonNull final WorkflowCheck workflowCheck, @NonNull OfferedFeeCheck offeredFeeCheck) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // FUTURE: This should be provided by the TransactionHandler:
    // https://github.com/hashgraph/hedera-services/issues/8354
    public long estimateAdditionalCosts(@NonNull final TransactionBody txBody, @NonNull final HederaFunctionality functionality, @NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long estimatedGasPriceInTinybars(@NonNull final HederaFunctionality functionality, @NonNull final Instant consensusTime) {
        final var feeData = feeManager.getFeeData(functionality, consensusTime, SubType.DEFAULT);
        final long priceInTinyCents = feeData.servicedataOrThrow().gas() / FEE_DIVISOR_FACTOR;
        final long priceInTinyBars = exchangeRateManager.getTinybarsFromTinycents(priceInTinyCents, consensusTime);
        return Math.max(priceInTinyBars, 1L);
    }
}
