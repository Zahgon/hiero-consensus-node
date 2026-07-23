// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.handlers;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INSUFFICIENT_GAS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_AUTORENEW_ACCOUNT;
import static com.hedera.node.app.hapi.utils.contracts.HookUtils.asAccountId;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.throwIfUnsuccessfulCall;
import static com.hedera.node.app.service.token.HookDispatchUtils.dispatchHookCreations;
import static com.hedera.node.app.service.token.HookDispatchUtils.validateHookDuplicates;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.HookEntityId;
import com.hedera.node.app.hapi.utils.fee.SigValueObj;
import com.hedera.node.app.hapi.utils.fee.SmartContractFeeBuilder;
import com.hedera.node.app.service.contract.impl.ContractServiceComponent;
import com.hedera.node.app.service.contract.impl.exec.TransactionComponent;
import com.hedera.node.app.service.contract.impl.records.ContractCreateStreamBuilder;
import com.hedera.node.app.service.contract.impl.utils.EthereumTransactionRollbackHandler;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.app.spi.workflows.PureChecksContext;
import com.hederahashgraph.api.proto.java.FeeData;
import edu.umd.cs.findbugs.annotations.NonNull;
import javax.inject.Inject;
import javax.inject.Provider;
import javax.inject.Singleton;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.evm.gascalculator.GasCalculator;

/**
 * This class contains all workflow-related functionality regarding {@link HederaFunctionality#CONTRACT_CREATE}.
 */
@Singleton
public class ContractCreateHandler extends AbstractContractTransactionHandler {

    private static final AccountID REMOVE_AUTO_RENEW_ACCOUNT_SENTINEL = AccountID.newBuilder().shardNum(0).realmNum(0).accountNum(0).build();

    /**
     * Constructs a {@link ContractCreateHandler} with the given {@link Provider} and {@link GasCalculator}.
     *
     * @param provider the provider to be used
     * @param gasCalculator the gas calculator to be used
     */
    @Inject
    public ContractCreateHandler(@NonNull final Provider<TransactionComponent.Factory> provider, @NonNull final GasCalculator gasCalculator, @NonNull final EntityIdFactory entityIdFactory, @NonNull final ContractServiceComponent component) {
        super(provider, gasCalculator, entityIdFactory, component);
    }

    @Override
    public void handle(@NonNull final HandleContext context) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void pureChecks(@NonNull final PureChecksContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void preHandle(@NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    /*abstract*/
    @NonNull
    protected FeeData getFeeMatrices(@NonNull final SmartContractFeeBuilder usageEstimator, @NonNull final com.hederahashgraph.api.proto.java.TransactionBody txBody, @NonNull final SigValueObj sigValObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If there are any hooks to create, creates them and updates the created contract to point to the first hook.
     * @param context the handle context
     * @param ownerId the created contract ID
     */
    private void createHooksIfAny(@NonNull final HandleContext context, @NonNull final ContractID ownerId) {
        final var op = context.body().contractCreateInstanceOrThrow();
        if (!op.hookCreationDetails().isEmpty()) {
            // Use account id for hook entity id for internal simplicity
            final var hookEntityId = HookEntityId.newBuilder().accountId(asAccountId(ownerId)).build();
            final var accountStore = context.storeFactory().readableStore(ReadableAccountStore.class);
            final int slotsDelta = dispatchHookCreations(context, op.hookCreationDetails(), null, hookEntityId);
            final var justCreated = requireNonNull(accountStore.getContractById(ownerId));
            final var account = justCreated.copyBuilder().firstHookId(op.hookCreationDetails().getFirst().hookId()).numberHooksInUse(op.hookCreationDetails().size()).numberEvmHookStorageSlots(justCreated.numberEvmHookStorageSlots() + slotsDelta).build();
            context.storeFactory().serviceApi(TokenServiceApi.class).updateContract(account);
        }
    }
}
