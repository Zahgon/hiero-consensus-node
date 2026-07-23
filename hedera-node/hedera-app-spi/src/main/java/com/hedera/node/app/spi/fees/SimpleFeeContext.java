// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.fees;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.spi.authorization.Authorizer;
import com.hedera.node.app.spi.store.ReadableStoreFactory;
import com.hedera.node.app.spi.workflows.QueryContext;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A lightweight fee context used by simple fee calculators. It may wrap either a {@link FeeContext}
 * (for transactions) or a {@link QueryContext} (for queries).
 *
 * <p>If no {@link FeeContext} is available, any {@link FeeContext} method called on this interface
 * will throw {@link UnsupportedOperationException}.
 */
public interface SimpleFeeContext extends FeeContext {

    /**
     * Returns the number of signatures in the transaction.
     *
     * @return the number of signatures in the transaction
     */
    int numTxnSignatures();

    /**
     * Returns the number of bytes in the transaction.
     *
     * @return the number of bytes in the transaction
     */
    int numTxnBytes();

    /**
     * Returns the wrapped {@link FeeContext} or null if none is available while handling a query or
     * doing a computation in intrinsic mode (i.e., without access to state).
     *
     * @return the wrapped fee context, or null if none is available
     */
    @Nullable
    FeeContext feeContext();

    /**
     * Returns the wrapped {@link QueryContext} or null if none is available while handling a transaction.
     *
     * @return the wrapped query context, or null if none is available
     */
    @Nullable
    QueryContext queryContext();

    @NonNull
    default FeeContext requireFeeContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default AccountID payer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default TransactionBody body() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default FeeCalculatorFactory feeCalculatorFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default SimpleFeeCalculator getSimpleFeeCalculator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default ReadableStoreFactory readableStoreFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default <T> T readableStore(@NonNull final Class<T> storeInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default Configuration configuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    default Authorizer authorizer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    default Fees dispatchComputeFees(@NonNull final TransactionBody txBody, @NonNull final AccountID syntheticPayerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ExchangeRate activeRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default long getGasPriceInTinycents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
