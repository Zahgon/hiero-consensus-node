// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.numberOfLongZero;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Wei;

public abstract class AbstractEvmEntityAccount extends AbstractMutableEvmAccount {

    public static final long ENTITY_PROXY_ACCOUNT_NONCE = -1;

    protected final Address address;

    protected final DispatchingEvmFrameState state;

    protected AbstractEvmEntityAccount(@NonNull final Address address, @NonNull final DispatchingEvmFrameState state) {
        this.address = requireNonNull(address);
        this.state = requireNonNull(state);
    }

    @Override
    public Address getAddress() {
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
    public UInt256 getOriginalStorageValue(@NonNull final UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public com.hedera.hapi.node.state.token.Account toNativeAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTokenFacade() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isScheduleTxnFacade() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void becomeImmutable() {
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
    public boolean isRegularAccount() {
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
    public boolean isStorageEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
