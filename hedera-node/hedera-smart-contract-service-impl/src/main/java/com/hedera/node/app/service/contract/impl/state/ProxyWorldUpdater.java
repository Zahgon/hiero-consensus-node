// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_ENTITIES_IN_PRICE_REGIME_HAVE_BEEN_CREATED;
import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.MISSING_ENTITY_NUMBER;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.aliasFrom;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asEvmContractId;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asLongZeroAddress;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asNumberedContractId;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.isLongZero;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.numberOfLongZero;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToBesuAddress;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToTuweniBytes;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.evm.frame.ExceptionalHaltReason.INSUFFICIENT_GAS;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.contract.ContractCreateTransactionBody;
import com.hedera.hapi.node.transaction.ExchangeRate;
import com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaOperations;
import com.hedera.node.app.service.contract.impl.exec.utils.FrameUtils;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater;
import com.hedera.node.app.spi.workflows.ResourceExhaustedException;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.account.Account;
import org.hyperledger.besu.evm.account.MutableAccount;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;
import org.hyperledger.besu.evm.worldstate.WorldUpdater;

/**
 * A {@link WorldUpdater} that delegates to a given {@link HandleHederaOperations} for state management.
 *
 * <p>For convenience, creates a {@link EvmFrameState} to manage the contract storage and
 * bytecode in the EVM frame via Besu types. <b>Important:</b> however, the {@link EvmFrameState}
 * does not itself provide any transactional semantics. The {@link HandleHederaOperations} alone has the
 * responsibility to {@code commit()} and {@code revert()} changes across all forms of
 * state as a transaction unit.
 *
 * <p><i>Note:</i> The {@code sbhRefund} field in the {@code mono-service} {@link WorldUpdater}
 * hierarchy is---as best I can tell---now always zero. So it does not appear here.
 */
public class ProxyWorldUpdater implements HederaWorldUpdater {

    private static final String CANNOT_CREATE = "Cannot create ";

    /**
     * The parent {@link WorldUpdater}, or null if this is the root updater.
     */
    @Nullable
    private final WorldUpdater parent;

    /**
     * The factory used to create new {@link EvmFrameState} instances; used once in the
     * constructor, and then again in {@link #updater()} if that is called.
     */
    protected final EvmFrameStateFactory evmFrameStateFactory;

    /**
     * The {@link EvmFrameState} managing this {@code ProxyWorldUpdater}'s state.
     */
    protected final EvmFrameState evmFrameState;

    /**
     * Enhancements needed by Hedera EVM customizations and system contracts.
     */
    protected final Enhancement enhancement;

    /**
     * If our {@code CreateOperation}s used the addresses prescribed by the {@code CREATE} and
     * {@code CREATE2} specs, they would not need Hedera state and thus not need to call into
     * their frame's {@link ProxyWorldUpdater}. Similarly, if a {@link ProxyWorldUpdater}
     * did not need any frame context to create a new account, it would not need any extra
     * "setup" help the {@code CreateOperation}.
     *
     * <p>However,
     * <ul>
     *     <li>The {@code CreateOperation} needs to call into the {@link ProxyWorldUpdater}
     *     because our {@code CREATE} address derives from the next Hedera entity number.</li>
     *     <li>To correctly create an account, the {@link ProxyWorldUpdater} must know the
     *     recipient address of the parent frame, as any children created in this frame
     *     will "inherit" many of their Hedera properties from the recipient.</li>
     * </ul>
     *
     * <p>So we need a little scratchpad to facilitate this data exchange with any create
     * operations executing in this {@link ProxyWorldUpdater}'s frame.
     */
    @Nullable
    protected PendingCreation pendingCreation;

    protected boolean reverted = false;

    protected boolean contractMustBePresent = true;

    public ProxyWorldUpdater(@NonNull final Enhancement enhancement, @NonNull final EvmFrameStateFactory evmFrameStateFactory, @Nullable final WorldUpdater parent) {
        this.parent = parent;
        this.enhancement = requireNonNull(enhancement);
        this.evmFrameStateFactory = requireNonNull(evmFrameStateFactory);
        this.evmFrameState = evmFrameStateFactory.get();
    }

    @Nullable
    public PendingCreation getPendingCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Enhancement enhancement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public AbstractMutableEvmAccount getHederaAccount(@NonNull AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ContractID getHederaContractId(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContractID getHederaContractIdNotThrowing(Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes entropy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public AbstractMutableEvmAccount getHederaAccount(@NonNull ContractID contractId) {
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
    public Optional<ExceptionalHaltReason> tryTransfer(@NonNull final Address from, @NonNull final Address to, final long amount, final boolean delegateCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ExceptionalHaltReason> tryLazyCreation(@NonNull final Address recipient, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHollowAccount(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Address setupTopLevelCreate(@NonNull ContractCreateTransactionBody body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setupTopLevelLazyCreate(@NonNull final Address alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setupAliasedTopLevelCreate(@NonNull ContractCreateTransactionBody body, @NonNull Address alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Address setupInternalCreate(@NonNull final Address origin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setupInternalAliasedCreate(@NonNull final Address origin, @NonNull final Address alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finalizeHollowAccount(@NonNull final Address address, @NonNull final Address parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TxStorageUsage getTxStorageUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ExceptionalHaltReason> tryTrackingSelfDestructBeneficiary(@NonNull final Address deleted, @NonNull final Address beneficiary, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trackSelfDestructBeneficiary(@NonNull final Address deleted, @NonNull final Address beneficiary, @NonNull final MessageFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public AbstractMutableEvmAccount get(@NonNull Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AbstractMutableEvmAccount getAccount(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MutableAccount createAccount(@NonNull final Address address, final long nonce, @NonNull final Wei balance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteAccount(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void revert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setContractNotRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("java:S125")
    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Optional<WorldUpdater> parentUpdater() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ProxyWorldUpdater updater() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Collection<? extends Account> getTouchedAccounts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Collection<Address> getDeletedAccountAddresses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ExchangeRate currentExchangeRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getValidatedCreationNumber(@NonNull final Address address, @NonNull final Wei balance, @NonNull final PendingCreation knownPendingCreation) {
        if (!balance.isZero()) {
            throw new IllegalStateException(CANNOT_CREATE + address + " with non-zero balance " + balance);
        }
        final var pendingAddress = knownPendingCreation.address();
        if (!requireNonNull(address).equals(pendingAddress)) {
            throw new IllegalStateException(CANNOT_CREATE + address + " with " + pendingAddress + " pending");
        }
        final var pendingNumber = enhancement.operations().peekNextEntityNumber();
        if (pendingNumber != knownPendingCreation.number()) {
            throw new IllegalStateException(CANNOT_CREATE + address + " with number " + pendingNumber + " (" + knownPendingCreation.number() + ") pending");
        }
        return pendingNumber;
    }

    private void setupPendingCreation(@Nullable final Address origin, @Nullable final ContractCreateTransactionBody body, @Nullable final Address alias) {
        final var number = enhancement.operations().peekNextEntityNumber();
        pendingCreation = new PendingCreation(alias == null ? asLongZeroAddress(number) : alias, number, origin != null ? evmFrameState.getIdNumber(origin) : MISSING_ENTITY_NUMBER, body);
    }
}
