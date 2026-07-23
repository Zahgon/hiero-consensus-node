// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.state.contract.Bytecode;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.evm.Code;
import org.hyperledger.besu.evm.code.CodeFactory;

/**
 * A concrete subclass of {@link AbstractProxyEvmAccount} that represents a contract account.
 * <p>
 * Responsible for retrieving the contract byte code from the {@link EvmFrameState}
 */
public class ProxyEvmContract extends AbstractProxyEvmAccount {

    private final CodeFactory codeFactory;

    public ProxyEvmContract(AccountID accountID, DispatchingEvmFrameState state, CodeFactory codeFactory) {
        super(accountID, state);
        this.codeFactory = codeFactory;
    }

    @Override
    @NonNull
    public Code getEvmCode(@NonNull final Bytes functionSelector, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public com.hedera.pbj.runtime.io.buffer.Bytes getCodePBJ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Hash getCodeHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getCodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
