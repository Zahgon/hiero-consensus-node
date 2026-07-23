// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state.hooks;

import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.HtsSystemContract.HTS_HOOKS_CONTRACT_ADDRESS;
import static com.hedera.node.app.service.token.HookDispatchUtils.HTS_HOOKS_CONTRACT_NUM;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.HookId;
import com.hedera.hapi.node.state.hooks.EvmHookState;
import com.hedera.node.app.service.contract.impl.state.AbstractProxyEvmAccount;
import com.hedera.node.app.service.contract.impl.state.DispatchingEvmFrameState;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.tuweni.bytes.Bytes;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.datatypes.Hash;
import org.hyperledger.besu.evm.Code;
import org.hyperledger.besu.evm.code.CodeFactory;

/**
 * A concrete subclass of {@link AbstractProxyEvmAccount} that represents a hook.
 * <p>
 * Responsible for retrieving the contract byte code from hook's contract. Always returns the address of the
 * Allowance hook address (0x16d). Otherwise, use all the information from the owner of the hook.
 * A hook "blends" three pieces:
 * <ol>
 *      <li>The bytecode of a deployed <b>contract</b>.</li>
 *      <li>The account state of the hook's owner <b>account</b>.</li>
 *      <li>The storage of the <b>hook itself</b>.</li>
 * </ol>
 *  Only (1) and (2) are implemented now. Future PRs will fully integrate (3).
 */
public class ProxyEvmHook extends AbstractProxyEvmAccount {

    private final EvmHookState hookState;

    private final CodeFactory codeFactory;

    private final EntityIdFactory entityIdFactory;

    public ProxyEvmHook(@NonNull final DispatchingEvmFrameState state, @NonNull final EvmHookState hookState, @NonNull final CodeFactory codeFactory, @NonNull final EntityIdFactory entityIdFactory) {
        super(getOwnerId(hookState.hookIdOrThrow()), state);
        this.hookState = requireNonNull(hookState);
        this.codeFactory = requireNonNull(codeFactory);
        this.entityIdFactory = requireNonNull(entityIdFactory);
    }

    @Override
    @NonNull
    public Code getEvmCode(@NonNull final Bytes functionSelector, @NonNull final CodeFactory codeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Address getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ContractID hederaContractId() {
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
    @NonNull
    public UInt256 getStorageValue(@NonNull final UInt256 key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static AccountID getOwnerId(@NonNull final HookId hookId) {
        // We always use account id for hook owner internally
        return hookId.entityIdOrThrow().accountIdOrThrow();
    }

    @Override
    public boolean isRegularAccount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
