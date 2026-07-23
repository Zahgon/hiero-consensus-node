// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.node.app.hapi.utils.EntityType.CONTRACT_BYTECODE;
import static com.hedera.node.app.hapi.utils.EntityType.CONTRACT_STORAGE;
import static com.hedera.node.app.hapi.utils.EntityType.EVM_HOOK_STORAGE;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.state.contract.Bytecode;
import com.hedera.hapi.node.state.contract.SlotKey;
import com.hedera.hapi.node.state.contract.SlotValue;
import com.hedera.node.app.service.contract.impl.schemas.V0490ContractSchema;
import com.hedera.node.app.service.entityid.ReadableEntityCounters;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collections;
import java.util.Set;

/**
 * A read-only {@link ContractStateStore}.
 */
@SuppressWarnings("MissingJavadoc")
public class ReadableContractStateStore implements ContractStateStore {

    private final ReadableKVState<SlotKey, SlotValue> storage;

    private final ReadableKVState<ContractID, Bytecode> bytecode;

    private final ReadableEntityCounters entityCounters;

    public ReadableContractStateStore(@NonNull final ReadableStates states, @NonNull final ReadableEntityCounters entityCounters) {
        requireNonNull(states);
        this.entityCounters = requireNonNull(entityCounters);
        this.storage = states.get(V0490ContractSchema.STORAGE_STATE_ID);
        this.bytecode = states.get(V0490ContractSchema.BYTECODE_STATE_ID);
    }

    @Override
    public Bytecode getBytecode(@NonNull ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putBytecode(@NonNull final ContractID contractId, @NonNull final Bytecode code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeSlot(@NonNull final SlotKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void adjustSlotCount(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putSlot(@NonNull final SlotKey key, @NonNull final SlotValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<SlotKey> getModifiedSlotKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public SlotValue getSlotValue(@NonNull final SlotKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public SlotValue getOriginalSlotValue(@NonNull SlotKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNumSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNumBytecodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
