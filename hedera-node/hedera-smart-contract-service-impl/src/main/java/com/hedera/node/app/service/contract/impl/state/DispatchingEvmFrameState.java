// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SIGNATURE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_CHILD_RECORDS_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SUCCESS;
import static com.hedera.hapi.util.HapiUtils.CONTRACT_ID_COMPARATOR;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.CONTRACT_IS_TREASURY;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.CONTRACT_STILL_OWNS_NFTS;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.FAILURE_DURING_LAZY_ACCOUNT_CREATION;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.INSUFFICIENT_CHILD_RECORDS;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.INVALID_ALIAS_KEY;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.INVALID_SOLIDITY_ADDRESS;
import static com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason.SELF_DESTRUCT_TO_SELF;
import static com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations.MISSING_ENTITY_NUMBER;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.asLongZeroAddress;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.isLongZero;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.maybeMissingNumberOf;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToBesuAddress;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToTuweniBytes;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToTuweniUInt256;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.token.AliasUtils.extractEvmAddress;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.evm.frame.ExceptionalHaltReason.ILLEGAL_STATE_CHANGE;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.state.contract.Bytecode;
import com.hedera.hapi.node.state.contract.SlotKey;
import com.hedera.hapi.node.state.contract.SlotValue;
import com.hedera.node.app.service.contract.impl.exec.failure.CustomExceptionalHaltReason;
import com.hedera.node.app.service.contract.impl.exec.scope.ActiveContractVerificationStrategy;
import com.hedera.node.app.service.contract.impl.exec.scope.ActiveContractVerificationStrategy.UseTopLevelSigs;
import com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaNativeOperations;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.utils.RedirectBytecodeUtils;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.swirlds.state.spi.WritableKVState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.code.CodeFactory;
import org.hyperledger.besu.evm.frame.ExceptionalHaltReason;
import org.hyperledger.besu.evm.frame.MessageFrame;

/**
 * An implementation of {@link EvmFrameState} that uses {@link WritableKVState}s to manage
 * contract storage and bytecode, and a {@link HandleHederaNativeOperations} for additional influence over
 * the non-contract Hedera state in the current scope.
 *
 * <p>Almost every access requires a conversion from a PBJ type to a Besu type. At some
 * point it might be necessary to cache the converted values and invalidate them when
 * the state changes.
 * <p>
 * TODO - get a little further to clarify DI strategy, then bring back a code cache.
 */
public class DispatchingEvmFrameState implements EvmFrameState {

    /**
     * Default value for the key of hollow accounts
     */
    public static final Key HOLLOW_ACCOUNT_KEY = Key.newBuilder().keyList(KeyList.DEFAULT).build();

    private final HederaNativeOperations nativeOperations;

    final ContractStateStore contractStateStore;

    private final CodeFactory codeFactory;

    /**
     * @param nativeOperations   the Hedera native operation
     * @param contractStateStore the contract store that manages the key/value states
     * @param codeFactory the
     */
    public DispatchingEvmFrameState(@NonNull final HederaNativeOperations nativeOperations, @NonNull final ContractStateStore contractStateStore, @NonNull final CodeFactory codeFactory) {
        this.nativeOperations = requireNonNull(nativeOperations);
        this.contractStateStore = requireNonNull(contractStateStore);
        this.codeFactory = codeFactory;
    }

    @Override
    public void setStorageValue(@NonNull final ContractID contractID, @NonNull final UInt256 key, @NonNull final UInt256 value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public UInt256 getStorageValue(final ContractID contractID, @NonNull final UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public UInt256 getOriginalStorageValue(final ContractID contractID, @NonNull final UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TxStorageUsage getTxStorageUsage(final boolean includeChangedKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getKvStateSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RentFactors getRentFactorsFor(@NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public RentFactors getRentFactorsFor(@NonNull final AccountID accountId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public EntityIdFactory entityIdFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes getCode(@NonNull final ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     *  Return PBJ bytes to avoid a copy
     */
    public com.hedera.pbj.runtime.io.buffer.Bytes getCodePBJ(ContractID contractID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Hash getCodeHash(@NonNull final ContractID contractID, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes getTokenRedirectCode(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public com.hedera.pbj.runtime.io.buffer.Bytes getTokenRedirectCodePBJ(Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Hash getTokenRedirectCodeHash(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes getAccountRedirectCode(@Nullable final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public com.hedera.pbj.runtime.io.buffer.Bytes getAccountRedirectCodePBJ(Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Hash getAccountRedirectCodeHash(@Nullable final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes getScheduleRedirectCode(@Nullable final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Hash getScheduleRedirectCodeHash(@Nullable final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNonce(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public com.hedera.hapi.node.state.token.Account getNativeAccount(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumTreasuryTitles(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isContract(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumPositiveTokenBalances(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCode(final ContractID contractID, @NonNull final Bytes code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNonce(final long number, final long nonce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Wei getBalance(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getIdNumber(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Address getAddress(final long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Address getAddress(final AccountID accountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHollowAccount(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finalizeHollowAccount(@NonNull final Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long numBytecodesInState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ExceptionalHaltReason> tryTransfer(@NonNull final Address sendingContract, @NonNull final Address recipient, final long amount, final boolean delegateCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ExceptionalHaltReason> tryLazyCreation(@NonNull final Address address) {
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
    public AbstractMutableEvmAccount getAccount(@NonNull Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public AbstractMutableEvmAccount getMutableAccount(@NonNull Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isNotPriority(final Address address, @NonNull final com.hedera.hapi.node.state.token.Account account) {
        requireNonNull(account);
        final var maybeEvmAddress = extractEvmAddress(account.alias());
        return maybeEvmAddress != null && !address.equals(pbjToBesuAddress(maybeEvmAddress));
    }

    private com.hedera.hapi.node.state.token.Account validatedAccount(final AccountID accountID) {
        final var account = nativeOperations.getAccount(accountID);
        if (account == null) {
            throw new IllegalArgumentException("No account has id " + accountID);
        }
        return account;
    }

    private com.hedera.hapi.node.state.token.Account validatedAccount(final ContractID contractID) {
        final var account = nativeOperations.getAccount(contractID);
        if (account == null) {
            throw new IllegalArgumentException("No account found for contract ID " + contractID);
        }
        return account;
    }

    protected UInt256 valueOrZero(@Nullable final SlotValue slotValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
