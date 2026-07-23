// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.node.app.service.contract.impl.state.DispatchingEvmFrameState.HOLLOW_ACCOUNT_KEY;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.pbj.runtime.OneOf;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.account.Account;
import org.hyperledger.besu.evm.account.MutableAccount;
import org.hyperledger.besu.evm.worldstate.WorldUpdater;

/**
 * An abstract {@link Account} implementation that reads and writes data for the given entity number
 * by proxying calls to the given {@link EvmFrameState}.
 * <p>
 * The {@link EvmFrameState} reflects all changes to the state of the world that have been
 * made up to and including the current {@link org.hyperledger.besu.evm.frame.MessageFrame}.
 * <p>
 * There is no implementation difference between mutable and immutable proxy accounts,
 * since all changes are made to the {@link EvmFrameState} and not to the proxy account.
 * So we just need one implementation, which the EVM will request from {@link WorldUpdater}s
 * as an immutable {@link Account} in read-only contexts; and as a mutable {@link MutableAccount}
 * in a context where writes are allowed.>
 *
 * @implNote <b>Important:</b> Uses {@link HederaEvmAccount#hederaContractId()} to decide what contract to read or
 * write in implementations of {@link org.hyperledger.besu.evm.account.AccountState#getStorageValue(UInt256)},
 * {@link org.hyperledger.besu.evm.account.AccountState#getOriginalStorageValue(UInt256)}, and
 * {@link MutableAccount#setStorageValue(UInt256, UInt256)}.
 */
public abstract class AbstractProxyEvmAccount extends AbstractMutableEvmAccount {

    protected final AccountID accountID;

    protected final DispatchingEvmFrameState state;

    protected AbstractProxyEvmAccount(final AccountID accountID, @NonNull DispatchingEvmFrameState state) {
        this.accountID = accountID;
        this.state = state;
    }

    @Override
    public Address getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public com.hedera.hapi.node.state.token.Account toNativeAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNonce() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Wei getBalance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public UInt256 getStorageValue(@NonNull final UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public UInt256 getOriginalStorageValue(@NonNull final UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNonce(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCode(@NonNull final Bytes code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setStorageValue(@NonNull final UInt256 key, @NonNull final UInt256 value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTokenFacade() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRegularAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isScheduleTxnFacade() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AccountID hederaId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ContractID hederaContractId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void becomeImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStorageEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numTreasuryTitles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numPositiveTokenBalances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isContract() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHollow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get code as a PBJ Bytes instead of a Tuweni Bytes
     */
    public abstract com.hedera.pbj.runtime.io.buffer.Bytes getCodePBJ();
}
