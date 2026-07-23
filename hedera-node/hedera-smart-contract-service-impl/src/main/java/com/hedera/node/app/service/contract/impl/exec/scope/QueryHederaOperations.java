// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.scope;

import static com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaOperations.ZERO_ENTROPY;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.contract.ContractCreateTransactionBody;
import com.hedera.node.app.service.contract.impl.annotations.QueryScope;
import com.hedera.node.app.service.contract.impl.exec.gas.TinybarValues;
import com.hedera.node.app.service.contract.impl.exec.metrics.ContractMetrics;
import com.hedera.node.app.service.contract.impl.state.ContractStateStore;
import com.hedera.node.app.service.token.api.ContractChangeSummary;
import com.hedera.node.app.spi.throttle.ThrottleAdviser;
import com.hedera.node.app.spi.workflows.QueryContext;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import org.hyperledger.besu.datatypes.Address;

/**
 * A read-only {@link HederaOperations} implementation based on a {@link QueryContext}.
 */
@QueryScope
public class QueryHederaOperations implements HederaOperations {

    private final QueryContext context;

    private final HederaConfig hederaConfig;

    private final TinybarValues tinybarValues;

    @Inject
    public QueryHederaOperations(@NonNull final QueryContext context, @NonNull final HederaConfig hederaConfig, @NonNull final TinybarValues tinybarValues) {
        this.context = requireNonNull(context);
        this.hederaConfig = requireNonNull(hederaConfig);
        this.tinybarValues = requireNonNull(tinybarValues);
    }

    @Override
    @NonNull
    public HederaOperations begin() {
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
    @NonNull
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
    public void collectGasFee(@NonNull final AccountID payerId, long amount, boolean withNonceIncrement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void refundGasFee(@NonNull final AccountID payerId, final long amount) {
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
    public void updateHookStorageSlots(@NonNull final AccountID accountId, final int netChangeInSlotsUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createContract(final long num, final long parentNumber, @Nullable final Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createContract(final long num, @NonNull final ContractCreateTransactionBody op, @Nullable Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteAliasedContract(@NonNull Bytes evmAddress) {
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
    public List<GasChargingEvent> gasChargingEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractID shardAndRealmValidated(@NonNull ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void externalizeHollowAccountMerge(@NonNull ContractID contractId, @NonNull Bytes evmAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public ThrottleAdviser getThrottleAdviser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public ContractMetrics contractMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
