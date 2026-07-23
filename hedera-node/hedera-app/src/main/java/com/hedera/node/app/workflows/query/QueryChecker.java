// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.query;

import static com.hedera.hapi.node.base.HederaFunctionality.CRYPTO_TRANSFER;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_ID_DOES_NOT_EXIST;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_PAYER_BALANCE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_TX_FEE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_AMOUNTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_RECEIVING_NODE_ACCOUNT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.NOT_SUPPORTED;
import static com.hedera.node.app.hapi.utils.CommonPbjConverters.fromPbj;
import static com.hedera.node.app.spi.fees.util.FeeUtils.feeResultToFees;
import static com.hedera.node.app.workflows.handle.dispatch.DispatchValidator.WorkflowCheck.NOT_INGEST;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.node.app.fees.FeeManager;
import com.hedera.node.app.fees.context.IngestFeeContext;
import com.hedera.node.app.fees.context.SimpleFeeContextImpl;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.impl.handlers.CryptoTransferHandler;
import com.hedera.node.app.spi.authorization.Authorizer;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.workflows.InsufficientBalanceException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.throttle.SynchronizedThrottleAccumulator;
import com.hedera.node.app.validation.ExpiryValidation;
import com.hedera.node.app.workflows.SolvencyPreCheck;
import com.hedera.node.app.workflows.TransactionInfo;
import com.hedera.node.app.workflows.dispatcher.TransactionDispatcher;
import com.hedera.node.app.workflows.ingest.IngestChecker;
import com.hedera.node.app.workflows.purechecks.PureChecksContextImpl;
import com.hedera.node.config.data.FeesConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This class contains all checks related to instances of {@link Query}
 */
@Singleton
public class QueryChecker {

    private final Authorizer authorizer;

    private final CryptoTransferHandler cryptoTransferHandler;

    private final SolvencyPreCheck solvencyPreCheck;

    private final ExpiryValidation expiryValidation;

    private final FeeManager feeManager;

    private final TransactionDispatcher dispatcher;

    private final IngestChecker ingestChecker;

    private final SynchronizedThrottleAccumulator synchronizedThrottleAccumulator;

    /**
     * Constructor of {@code QueryChecker}
     *
     * @param authorizer the {@link Authorizer} that checks, if the caller is authorized
     * @param cryptoTransferHandler the {@link CryptoTransferHandler} that validates a contained
     * {@link HederaFunctionality#CRYPTO_TRANSFER}.
     * @param solvencyPreCheck the {@link SolvencyPreCheck} that checks if the payer has enough
     * @param expiryValidation the {@link ExpiryValidation} that checks if an account is expired
     * @param feeManager the {@link FeeManager} that calculates the fees
     * @param dispatcher the {@link TransactionDispatcher} the transaction dispatcher
     * @param ingestChecker the {@link IngestChecker} that verifies account signatures
     * @throws NullPointerException if one of the arguments is {@code null}
     */
    @Inject
    public QueryChecker(@NonNull final Authorizer authorizer, @NonNull final CryptoTransferHandler cryptoTransferHandler, @NonNull final SolvencyPreCheck solvencyPreCheck, @NonNull final ExpiryValidation expiryValidation, @NonNull final FeeManager feeManager, @NonNull final TransactionDispatcher dispatcher, @NonNull final IngestChecker ingestChecker, @NonNull final SynchronizedThrottleAccumulator synchronizedThrottleAccumulator) {
        this.authorizer = requireNonNull(authorizer);
        this.cryptoTransferHandler = requireNonNull(cryptoTransferHandler);
        this.solvencyPreCheck = requireNonNull(solvencyPreCheck);
        this.expiryValidation = requireNonNull(expiryValidation);
        this.feeManager = requireNonNull(feeManager);
        this.dispatcher = requireNonNull(dispatcher);
        this.ingestChecker = requireNonNull(ingestChecker);
        this.synchronizedThrottleAccumulator = requireNonNull(synchronizedThrottleAccumulator);
    }

    public void validateCryptoTransfer(@NonNull final ReadableAccountStore accountStore, @NonNull final TransactionInfo transactionInfo, @NonNull final Configuration configuration) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateAccountBalances(@NonNull final ReadableAccountStore accountStore, @NonNull final TransactionInfo txInfo, @NonNull final Account payer, final long nodePayment, final long transferTxnFee) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkPermissions(@NonNull final AccountID payer, @NonNull final HederaFunctionality functionality) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long estimateTxFees(@NonNull final ReadableStoreFactory storeFactory, @NonNull final Instant consensusTime, @NonNull final TransactionInfo transactionInfo, @NonNull final Key payerKey, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
