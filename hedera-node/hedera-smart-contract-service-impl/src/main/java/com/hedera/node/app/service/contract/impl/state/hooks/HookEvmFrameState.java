// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state.hooks;

import static com.hedera.hapi.util.HapiUtils.CONTRACT_ID_COMPARATOR;
import static com.hedera.node.app.service.contract.impl.exec.systemcontracts.HtsSystemContract.HTS_HOOKS_CONTRACT_ADDRESS;
import static com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore.ZERO_KEY;
import static com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore.minimalKey;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToTuweniBytes;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.pbjToTuweniUInt256;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.token.HookDispatchUtils.HTS_HOOKS_CONTRACT_NUM;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.state.contract.SlotKey;
import com.hedera.hapi.node.state.contract.SlotValue;
import com.hedera.hapi.node.state.hooks.EvmHookState;
import com.hedera.node.app.service.contract.impl.exec.scope.HederaNativeOperations;
import com.hedera.node.app.service.contract.impl.state.*;
import com.hedera.node.app.service.entityid.EntityIdFactory;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.apache.tuweni.units.bigints.UInt256;
import org.hyperledger.besu.datatypes.Address;
import org.hyperledger.besu.evm.code.CodeFactory;

/**
 * EVM frame state used during hook execution. For address 0x16d, it returns
 * the executing hook's contract bytecode (fetched from the hook store).
 */
public class HookEvmFrameState extends DispatchingEvmFrameState {

    private final EvmHookState hook;

    private final CodeFactory codeFactory;

    private final WritableEvmHookStore writableEvmHookStore;

    private final EntityIdFactory entityIdFactory;

    private final ContractID hooksContractId;

    /**
     * @param nativeOperations the Hedera native operation
     * @param contractStateStore the contract store that manages the key/value states
     */
    public HookEvmFrameState(@NonNull final HederaNativeOperations nativeOperations, @NonNull final ContractStateStore contractStateStore, @NonNull final WritableEvmHookStore writableEvmHookStore, @NonNull final CodeFactory codeFactory, @NonNull final EvmHookState hook) {
        super(nativeOperations, contractStateStore, codeFactory);
        this.entityIdFactory = requireNonNull(nativeOperations).entityIdFactory();
        this.hook = requireNonNull(hook);
        this.codeFactory = requireNonNull(codeFactory);
        this.writableEvmHookStore = requireNonNull(writableEvmHookStore);
        this.hooksContractId = entityIdFactory.newContractId(HTS_HOOKS_CONTRACT_NUM);
    }

    @Override
    @Nullable
    public AbstractMutableEvmAccount getMutableAccount(@NonNull Address address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Address getAddress(final long number) {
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
    public void setStorageValue(@NonNull final ContractID contractID, @NonNull final UInt256 key, @NonNull final UInt256 value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public TxStorageUsage getTxStorageUsage(final boolean includeChangedKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
