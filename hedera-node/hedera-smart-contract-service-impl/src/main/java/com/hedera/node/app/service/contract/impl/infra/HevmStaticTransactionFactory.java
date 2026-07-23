// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.infra;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_GAS_LIMIT_EXCEEDED;
import static com.hedera.node.app.service.contract.impl.hevm.HederaEvmTransaction.NOT_APPLICABLE;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asPriorityId;
import static com.hedera.node.app.service.contract.impl.utils.ValidationUtils.getMaxGasLimit;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import static org.apache.tuweni.bytes.Bytes.EMPTY;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.contract.ContractCallLocalQuery;
import com.hedera.hapi.node.transaction.Query;
import com.hedera.node.app.service.contract.impl.annotations.QueryScope;
import com.hedera.node.app.service.contract.impl.hevm.HederaEvmTransaction;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.QueryContext;
import com.hedera.node.config.data.ContractsConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;

/**
 * A factory that creates a {@link HederaEvmTransaction} for static calls.
 * Used for handling the {@link ContractCallLocalQuery} flow.
 * Hevm in {@link HevmStaticTransactionFactory} is abbreviated for Hedera EVM.
 */
@QueryScope
public class HevmStaticTransactionFactory {

    private static final long INTRINSIC_GAS_LOWER_BOUND = 21_000L;

    private final ContractsConfig contractsConfig;

    private final GasCalculator gasCalculator;

    private final QueryContext context;

    private final AccountID payerId;

    /**
     * @param context the context of this query
     * @param gasCalculator the gas calculator for this query
     */
    @Inject
    public HevmStaticTransactionFactory(@NonNull final QueryContext context, @NonNull final GasCalculator gasCalculator) {
        this.context = requireNonNull(context);
        this.contractsConfig = context.configuration().getConfigData(ContractsConfig.class);
        this.gasCalculator = requireNonNull(gasCalculator);
        this.payerId = requireNonNull(context.payer());
    }

    @NonNull
    public HederaEvmTransaction fromHapiQuery(@NonNull final Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public HederaEvmTransaction fromHapiQueryException(@NonNull final Query query, @NonNull final HandleException exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void assertValidCall(@NonNull final ContractCallLocalQuery body) {
        // TODO: Revisit baselineGas with Pectra support epic
        final var minGasLimit = Math.max(INTRINSIC_GAS_LOWER_BOUND, gasCalculator.transactionIntrinsicGasCost(EMPTY, false, 0L));
        validateTrue(body.gas() >= minGasLimit, INSUFFICIENT_GAS);
        validateTrue(body.gas() <= getMaxGasLimit(contractsConfig), MAX_GAS_LIMIT_EXCEEDED);
    }
}
