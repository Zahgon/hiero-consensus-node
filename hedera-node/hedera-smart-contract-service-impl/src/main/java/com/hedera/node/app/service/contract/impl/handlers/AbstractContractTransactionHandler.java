// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.handlers;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.node.app.hapi.utils.CommonPbjConverters.fromPbj;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.SubType;
import com.hedera.node.app.hapi.utils.fee.SigValueObj;
import com.hedera.node.app.hapi.utils.fee.SmartContractFeeBuilder;
import com.hedera.node.app.service.contract.impl.ContractServiceComponent;
import com.hedera.node.app.service.contract.impl.exec.TransactionComponent;
import com.hedera.node.app.service.contract.impl.exec.TransactionComponent.Factory;
import com.hedera.node.app.service.contract.impl.state.EvmFrameStates;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.spi.fees.FeeContext;
import com.hedera.node.app.spi.fees.Fees;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.TransactionHandler;
import com.hederahashgraph.api.proto.java.FeeData;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Provider;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;

/**
 * Holds some state and functionality common to the smart contract transaction handlers.
 */
public abstract class AbstractContractTransactionHandler implements TransactionHandler {

    protected final Provider<Factory> provider;

    protected final ContractServiceComponent component;

    protected final GasCalculator gasCalculator;

    protected final EntityIdFactory entityIdFactory;

    protected final SmartContractFeeBuilder usageEstimator = new SmartContractFeeBuilder();

    protected AbstractContractTransactionHandler(@NonNull final Provider<TransactionComponent.Factory> provider, @NonNull final GasCalculator gasCalculator, @NonNull final EntityIdFactory entityIdFactory, @NonNull final ContractServiceComponent component) {
        this.provider = requireNonNull(provider);
        this.gasCalculator = requireNonNull(gasCalculator);
        this.entityIdFactory = requireNonNull(entityIdFactory);
        this.component = requireNonNull(component);
    }

    protected void bumpExceptionMetrics(@NonNull final HederaFunctionality functionality, @NonNull final Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Fees calculateFees(@NonNull FeeContext feeContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*abstract*/
    @NonNull
    protected FeeData getFeeMatrices(@NonNull final SmartContractFeeBuilder usageEstimator, @NonNull final com.hederahashgraph.api.proto.java.TransactionBody txBody, @NonNull final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected TransactionComponent getTransactionComponent(@NonNull final HandleContext context, @NonNull final HederaFunctionality functionality) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    protected TransactionComponent getTransactionComponent(@NonNull final HandleContext context, @NonNull final HederaFunctionality functionality, @NonNull final EvmFrameStates evmFrameStates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
