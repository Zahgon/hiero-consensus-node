// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.hapi.node.base.HederaFunctionality.CONTRACT_CREATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.IMMUTABILITY_SENTINEL_KEY;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.FEE_SCHEDULE_UNITS_PER_TINYCENT;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.selfManagedCustomizedCreation;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.contract.impl.utils.SynthTxnUtils.THREE_MONTHS_IN_SECONDS;
import static com.hedera.node.app.service.contract.impl.utils.SynthTxnUtils.synthAccountCreationFromHapi;
import static com.hedera.node.app.service.contract.impl.utils.SynthTxnUtils.synthContractCreationForExternalization;
import static com.hedera.node.app.service.contract.impl.utils.SynthTxnUtils.synthContractCreationFromParent;
import static com.hedera.node.app.spi.workflows.DispatchOptions.stepDispatch;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.SignedTxCustomizer.SUPPRESSING_SIGNED_TX_CUSTOMIZER;
import static com.hedera.node.app.spi.workflows.record.StreamBuilder.signedTxWith;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Duration;
import com.hedera.hapi.node.base.HederaFunctionality;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.contract.ContractCreateTransactionBody;
import com.hedera.hapi.node.contract.ContractFunctionResult;
import com.hedera.hapi.node.contract.EvmTransactionResult;
import com.hedera.hapi.node.token.CryptoCreateTransactionBody;
import com.hedera.hapi.node.transaction.TransactionBody;
import com.hedera.node.app.service.contract.impl.annotations.TransactionScope;
import com.hedera.node.app.service.contract.impl.exec.gas.SystemContractGasCalculator;
import com.hedera.node.app.service.contract.impl.exec.gas.TinybarValues;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.exec.utils.PendingCreationMetadata;
import com.hedera.node.app.service.contract.impl.exec.utils.PendingCreationMetadataRef;
import com.hedera.node.app.service.contract.impl.records.ContractCreateStreamBuilder;
import com.hedera.node.app.service.contract.impl.records.ContractOperationStreamBuilder;
import com.hedera.node.app.service.contract.impl.state.ContractStateStore;
import com.hedera.node.app.service.contract.impl.state.WritableContractStateStore;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.service.token.api.ContractChangeSummary;
import com.hedera.node.app.service.token.api.TokenServiceApi;
import com.hedera.node.app.spi.throttle.ThrottleAdviser;
import com.hedera.node.app.spi.workflows.HandleContext;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.ResourceExhaustedException;
import com.hedera.node.app.spi.workflows.record.StreamBuilder;
import com.hedera.node.config.data.AccountsConfig;
import com.hedera.node.config.data.ContractsConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.UncheckedParseException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import org.hyperledger.besu.datatypes.Address;

/**
 * A fully mutable {@link HederaOperations} implementation based on a {@link HandleContext}.
 */
@TransactionScope
public class HandleHederaOperations implements HederaOperations {

    public static final Bytes ZERO_ENTROPY = Bytes.fromHex("000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");

    private static final CryptoCreateTransactionBody.Builder CREATE_TXN_BODY_BUILDER = CryptoCreateTransactionBody.newBuilder().initialBalance(0).maxAutomaticTokenAssociations(-1).autoRenewPeriod(Duration.newBuilder().seconds(THREE_MONTHS_IN_SECONDS)).key(IMMUTABILITY_SENTINEL_KEY);

    private final TinybarValues tinybarValues;

    private final ContractsConfig contractsConfig;

    private final SystemContractGasCalculator gasCalculator;

    private final HederaConfig hederaConfig;

    private final HandleContext context;

    private final HederaFunctionality functionality;

    private final PendingCreationMetadataRef pendingCreationMetadataRef;

    private final AccountsConfig accountsConfig;

    private final EntityIdFactory entityIdFactory;

    private final List<GasChargingEvent> gasChargingEvents = new ArrayList<>(1);

    private final ContractMetrics contractMetrics;

    @Inject
    public HandleHederaOperations(@NonNull final ContractsConfig contractsConfig, @NonNull final HandleContext context, @NonNull final TinybarValues tinybarValues, @NonNull final SystemContractGasCalculator gasCalculator, @NonNull final HederaConfig hederaConfig, @NonNull final HederaFunctionality functionality, @NonNull final PendingCreationMetadataRef pendingCreationMetadataRef, @NonNull final AccountsConfig accountsConfig, @NonNull final EntityIdFactory entityIdFactory, @NonNull final ContractMetrics contractMetrics) {
        this.contractsConfig = requireNonNull(contractsConfig);
        this.context = requireNonNull(context);
        this.tinybarValues = requireNonNull(tinybarValues);
        this.gasCalculator = requireNonNull(gasCalculator);
        this.hederaConfig = requireNonNull(hederaConfig);
        this.functionality = requireNonNull(functionality);
        this.pendingCreationMetadataRef = requireNonNull(pendingCreationMetadataRef);
        this.accountsConfig = requireNonNull(accountsConfig);
        this.entityIdFactory = requireNonNull(entityIdFactory);
        this.contractMetrics = requireNonNull(contractMetrics);
    }

    @Override
    @NonNull
    public HandleHederaOperations begin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void revert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractStateStore getStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long peekNextEntityNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long useNextEntityNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long contractCreationLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long accountCreationLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes entropy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long lazyCreationCostInGas(@NonNull final Address recipient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long gasPriceInTinybars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long valueInTinybars(final long tinycents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void collectHtsFee(@NonNull final AccountID payerId, final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void collectGasFee(@NonNull final AccountID payerId, final long amount, final boolean withNonceIncrement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void refundGasFee(@NonNull final AccountID payerId, final long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<GasChargingEvent> gasChargingEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void chargeStorageRent(final ContractID contractID, final long amount, final boolean itemizeStoragePayments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateStorageMetadata(final ContractID contractID, @NonNull final Bytes firstKey, final int netChangeInSlotsUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateHookStorageSlots(@NonNull final AccountID accountId, int netChangeInSlotsUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createContract(final long number, final long parentNumber, @Nullable final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createContract(final long number, @NonNull final ContractCreateTransactionBody body, @Nullable final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteAliasedContract(@NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteUnaliasedContract(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Long> getModifiedAccountNumbers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractChangeSummary summarizeContractChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getOriginalSlotsUsed(final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void externalizeHollowAccountMerge(@NonNull final ContractID contractId, @NonNull final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractID shardAndRealmValidated(@NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private enum ExternalizeInitcodeOnSuccess {

        YES, NO
    }

    private void dispatchAndMarkCreation(@NonNull final ContractID contractID, @NonNull final CryptoCreateTransactionBody bodyToDispatch, @Nullable final ContractCreateTransactionBody bodyToExternalize, @Nullable final AccountID autoRenewAccountId, @Nullable final Bytes evmAddress, @NonNull final ExternalizeInitcodeOnSuccess externalizeInitcodeOnSuccess) {
        // Create should have conditional child record, but we only externalize this child if it's not already
        // externalized by the top-level HAPI transaction; and we "finish" the synthetic transaction by swapping
        // in the contract creation body for the dispatched crypto create body. This child transaction will not
        // be throttled at consensus.
        final var isTopLevelCreation = bodyToExternalize == null;
        final var body = TransactionBody.newBuilder().cryptoCreateAccount(bodyToDispatch).build();
        final var transactionCustomizer = isTopLevelCreation ? SUPPRESSING_SIGNED_TX_CUSTOMIZER : contractBodyCustomizerFor(contractID, bodyToExternalize);
        final var streamBuilder = context.dispatch(stepDispatch(context.payer(), body, ContractCreateStreamBuilder.class, transactionCustomizer));
        if (streamBuilder.status() != SUCCESS) {
            // The only plausible failure mode (MAX_ENTITIES_IN_PRICE_REGIME_HAVE_BEEN_CREATED) should
            // have been pre-validated in ProxyWorldUpdater.createAccount() so this is an invariant failure
            throw new IllegalStateException("Unexpected failure creating new contract - " + streamBuilder.status());
        }
        streamBuilder.functionality(CONTRACT_CREATE);
        // If this creation runs to a successful completion, its ContractBytecode sidecar
        // goes in the top-level record or the just-created child record depending on whether
        // we are doing this on behalf of a HAPI ContractCreate call; we only include the
        // initcode in the bytecode sidecar if it's not already externalized via a body
        final var pendingCreationMetadata = new PendingCreationMetadata(isTopLevelCreation ? context.savepointStack().getBaseBuilder(ContractOperationStreamBuilder.class) : streamBuilder, externalizeInitcodeOnSuccess == ExternalizeInitcodeOnSuccess.YES);
        final var newContractId = contractID.copyBuilder().build();
        pendingCreationMetadataRef.set(newContractId, pendingCreationMetadata);
        streamBuilder.createdContractID(newContractId).createdEvmAddress(evmAddress).evmCreateTransactionResult(EvmTransactionResult.newBuilder().contractId(newContractId).build()).contractCreateResult(ContractFunctionResult.newBuilder().contractID(newContractId).evmAddress(evmAddress).build());
        // Mark the created account as a contract with the given auto-renew account id
        final var tokenServiceApi = context.storeFactory().serviceApi(TokenServiceApi.class);
        final var accountId = AccountID.newBuilder().shardNum(contractID.shardNum()).realmNum(contractID.realmNum()).accountNum(contractID.contractNumOrThrow()).build();
        tokenServiceApi.markAsContract(accountId, autoRenewAccountId);
    }

    private StreamBuilder.SignedTxCustomizer contractBodyCustomizerFor(@NonNull final ContractID contractID, @NonNull final ContractCreateTransactionBody op) {
        return signedTx -> {
            try {
                final var dispatchedBody = TransactionBody.PROTOBUF.parseStrict(signedTx.bodyBytes().toReadableSequentialData());
                if (!dispatchedBody.hasCryptoCreateAccount()) {
                    throw new IllegalArgumentException("Dispatched transaction body was not a crypto create" + dispatchedBody);
                }
                final var standardizedOp = standardized(contractID, op);
                return signedTxWith(dispatchedBody.copyBuilder().contractCreateInstance(standardizedOp).build());
            } catch (ParseException e) {
                // Should be impossible
                throw new UncheckedParseException(e);
            }
        };
    }

    /**
     * Standardizes the given {@link ContractCreateTransactionBody} to not include initcode, gas, and initial balance
     * values as these parameters are only set on the top-level HAPI transactions.
     *
     * @param contractID the contractID of the created contract
     * @param op the operation to standardize
     * @return the standardized operation
     */
    private ContractCreateTransactionBody standardized(@NonNull final ContractID contractID, @NonNull final ContractCreateTransactionBody op) {
        if (needsStandardization(op)) {
            Key newAdminKey = op.adminKey();
            // If the admin key is not set, we set it to the contract itself for externalization
            // Typically, the op will not have an adminkey if the transaction's HederaFunctionality is
            // ETHEREUM_TRANSACTION
            if (!op.hasAdminKey()) {
                newAdminKey = Key.newBuilder().contractID(contractID.copyBuilder().build()).build();
            }
            return new ContractCreateTransactionBody(com.hedera.hapi.node.contract.codec.ContractCreateTransactionBodyProtoCodec.INITCODE_SOURCE_UNSET, newAdminKey, 0L, 0L, op.proxyAccountID(), op.autoRenewPeriod(), op.constructorParameters(), op.shardID(), op.realmID(), op.newRealmAdminKey(), op.memo(), op.maxAutomaticTokenAssociations(), op.autoRenewAccountId(), op.stakedId(), op.declineReward(), List.of());
        } else {
            return op;
        }
    }

    private boolean needsStandardization(@NonNull final ContractCreateTransactionBody op) {
        return op.hasInitcode() || op.gas() > 0L || op.initialBalance() > 0L;
    }

    @Override
    @Nullable
    public ThrottleAdviser getThrottleAdviser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractMetrics contractMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
