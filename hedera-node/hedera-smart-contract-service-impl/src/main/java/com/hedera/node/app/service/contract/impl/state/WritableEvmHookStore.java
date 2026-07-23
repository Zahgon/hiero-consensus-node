// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.hapi.node.base.ResponseCodeEnum.HOOK_DELETION_REQUIRES_ZERO_STORAGE_SLOTS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.HOOK_ID_IN_USE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.HOOK_NOT_FOUND;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_ENTITIES_IN_PRICE_REGIME_HAVE_BEEN_CREATED;
import static com.hedera.hapi.node.state.hooks.HookType.EVM_HOOK;
import static com.hedera.node.app.hapi.utils.EntityType.EVM_HOOK_STORAGE;
import static com.hedera.node.app.hapi.utils.EntityType.HOOK;
import static com.hedera.node.app.hapi.utils.contracts.HookUtils.leftPad32;
import static com.hedera.node.app.hapi.utils.contracts.HookUtils.slotKeyOfMappingEntry;
import static com.hedera.node.app.service.contract.impl.schemas.V065ContractSchema.EVM_HOOK_STATES_STATE_ID;
import static com.hedera.node.app.service.contract.impl.schemas.V065ContractSchema.EVM_HOOK_STORAGE_STATE_ID;
import static com.hedera.node.app.service.contract.impl.state.StorageAccess.StorageAccessType.INSERTION;
import static com.hedera.node.app.service.contract.impl.state.StorageAccess.StorageAccessType.REMOVAL;
import static com.hedera.node.app.service.contract.impl.state.StorageAccess.StorageAccessType.UPDATE;
import static com.hedera.node.app.service.contract.impl.state.StorageAccess.StorageAccessType.ZERO_INTO_EMPTY_SLOT;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.HookId;
import com.hedera.hapi.node.hooks.EvmHookStorageUpdate;
import com.hedera.hapi.node.hooks.HookCreation;
import com.hedera.hapi.node.state.contract.SlotValue;
import com.hedera.hapi.node.state.hooks.EvmHookSlotKey;
import com.hedera.hapi.node.state.hooks.EvmHookState;
import com.hedera.node.app.service.contract.impl.state.StorageAccess.StorageAccessType;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Read/write access to the EVM hook states.
 */
public class WritableEvmHookStore extends ReadableEvmHookStoreImpl {

    private static final Logger log = LogManager.getLogger(WritableEvmHookStore.class);

    /**
     * We require all inputs to use minimal byte representations; but we still need to be able to distinguish
     * the cases of a {@code prev} pointer being set to {@code null} (which means "no previous slot"), versus
     * it being set to the zero key.
     */
    public static final Bytes ZERO_KEY = Bytes.fromHex("00");

    private final WritableEntityCounters entityCounters;

    private final WritableKVState<HookId, EvmHookState> hookStates;

    private final WritableKVState<EvmHookSlotKey, SlotValue> storage;

    public WritableEvmHookStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states);
        this.entityCounters = requireNonNull(entityCounters);
        this.hookStates = states.get(EVM_HOOK_STATES_STATE_ID);
        this.storage = states.get(EVM_HOOK_STORAGE_STATE_ID);
    }

    public int updateStorage(@NonNull final HookId hookId, @NonNull final List<EvmHookStorageUpdate> updates) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long numStorageSlotsInState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateStorage(@NonNull final EvmHookSlotKey key, @NonNull final SlotValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(@NonNull final HookId hookId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void unlinkNeighbors(@NonNull final EvmHookState state) {
        final var hookId = state.hookIdOrThrow();
        final var prevId = state.previousHookId();
        final var nextId = state.nextHookId();
        if (prevId != null) {
            final var prev = HookId.newBuilder().hookId(prevId).entityId(hookId.entityId()).build();
            final var prevState = hookStates.get(prev);
            if (prevState != null) {
                hookStates.put(prev, prevState.copyBuilder().nextHookId(nextId).build());
            } else {
                log.warn("Inconsistent state: previous hook {} not found when unlinking {}", prev, hookId);
            }
        }
        if (nextId != null) {
            final var next = HookId.newBuilder().hookId(nextId).entityId(hookId.entityId()).build();
            final var nextState = hookStates.get(next);
            if (nextState != null) {
                hookStates.put(next, nextState.copyBuilder().previousHookId(prevId).build());
            } else {
                log.warn("Inconsistent state: next hook {} not found when unlinking {}", next, hookId);
            }
        }
    }

    public int createEvmHook(@NonNull final HookCreation creation, final long maxNumber) throws HandleException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public SlotValue getOriginalSlotValue(@NonNull final EvmHookSlotKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private record SlotUpdate(@NonNull Bytes key, @Nullable Bytes oldValue, @Nullable Bytes newValue) {

        public static SlotUpdate from(@NonNull final Slot slot, @NonNull final Bytes value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Bytes newValueOrThrow() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public StorageAccessType asAccessType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Removes the given key from the slot storage and from the linked list of storage for the given contract.
     *
     * @param hookId The id of the EVM hook whose storage is being updated
     * @param firstKey The first key in the linked list of storage for the given contract
     * @param key The slot key to remove
     * @return the new first key in the linked list of storage for the given contract
     */
    @NonNull
    private Bytes removeSlot(@NonNull final HookId hookId, @NonNull Bytes firstKey, @NonNull final Bytes key) {
        requireNonNull(firstKey);
        requireNonNull(hookId);
        requireNonNull(key);
        // Super-cheap defense, in case this method is ever called from somewhere besides applyStorageMutations()
        final var minimalKey = minimalKey(key);
        final var slotKey = new EvmHookSlotKey(hookId, minimalKey);
        try {
            final var slotValue = slotValueFor(slotKey, "Missing key");
            final var nextKey = slotValue.nextKey();
            final var prevKey = slotValue.previousKey();
            if (!Bytes.EMPTY.equals(nextKey)) {
                updatePrevFor(new EvmHookSlotKey(hookId, nextKey), prevKey);
            }
            if (!Bytes.EMPTY.equals(prevKey)) {
                updateNextFor(new EvmHookSlotKey(hookId, prevKey), nextKey);
            }
            firstKey = minimalKey.equals(firstKey) ? nextKey : firstKey;
        } catch (Exception irreparable) {
            // Since maintaining linked lists is not mission-critical, just log the error and continue
            log.warn("Failed link management when removing {}; will be unable to expire all slots for hook {}", minimalKey, hookId, irreparable);
        }
        storage.remove(slotKey);
        return firstKey;
    }

    public Set<EvmHookSlotKey> getModifiedEvmHookSlotKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inserts the given key into the slot storage and into the linked list of storage for the given contract.
     *
     * @param hookId The contract id under consideration
     * @param firstKey The first key in the linked list of storage for the given contract
     * @param key The slot key to insert
     * @param value The new value for the slot
     * @return the new first key in the linked list of storage for the given contract
     */
    @NonNull
    private Bytes insertSlot(@NonNull final HookId hookId, @NonNull final Bytes firstKey, @NonNull final Bytes key, @NonNull final Bytes value) {
        requireNonNull(key);
        requireNonNull(value);
        // Super-cheap defense, in case this method is ever called from somewhere besides applyStorageMutations()
        final var minimalKey = minimalKey(key);
        try {
            if (!Bytes.EMPTY.equals(firstKey)) {
                updatePrevFor(new EvmHookSlotKey(hookId, firstKey), minimalKey);
            }
        } catch (Exception irreparable) {
            // Since maintaining linked lists is not mission-critical, just log the error and continue
            log.warn("Failed link management when inserting {}; will be unable to expire all slots for contract {}", minimalKey, hookId, irreparable);
        }
        storage.put(new EvmHookSlotKey(hookId, minimalKey), new SlotValue(value, Bytes.EMPTY, firstKey));
        return minimalKey;
    }

    public static EvmHookSlotKey minimalKey(@NonNull final HookId hookId, @NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updatePrevFor(@NonNull final EvmHookSlotKey key, @NonNull final Bytes newPrevKey) {
        final var value = slotValueFor(key, "Missing next key");
        storage.put(key, value.copyBuilder().previousKey(newPrevKey).build());
    }

    private void updateNextFor(@NonNull final EvmHookSlotKey key, @NonNull final Bytes newNextKey) {
        final var value = slotValueFor(key, "Missing prev key");
        storage.put(key, value.copyBuilder().nextKey(newNextKey).build());
    }

    public static Bytes minimalKey(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAllZeroWord(@NonNull final Bytes val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private SlotValue slotValueFor(@NonNull final EvmHookSlotKey slotKey, @NonNull final String msgOnError) {
        return requireNonNull(storage.get(slotKey), () -> msgOnError + " " + slotKey.key());
    }

    /**
     * Applies the given storage mutations to the storage of the given EVM hook, ensuring linked list pointers
     * are preserved. If the same key appears multiple times in the keys list, only the last update is applied.
     *
     * @param hookId the EVM hook ID
     * @param keys the slot keys to update
     * @param values the new slot values; use {@link Bytes#EMPTY} to remove a slot
     * @return the net change in number of storage slots used
     * @throws HandleException if the hook ID is not found
     */
    private int applyStorageMutations(@NonNull final HookId hookId, @NonNull final List<Bytes> keys, @NonNull final List<Bytes> values) {
        // Ensure we have a unique set of keys, preserving the last update for each key
        final var skips = new boolean[keys.size()];
        final Set<Bytes> seen = new HashSet<>();
        int numSkipped = 0;
        for (int i = keys.size() - 1; i >= 0; i--) {
            final var key = keys.get(i);
            if (!seen.add(key)) {
                skips[i] = true;
                numSkipped++;
            }
        }
        final List<Bytes> uniqueKeys;
        final List<Bytes> filteredValues;
        if (numSkipped > 0) {
            final int m = keys.size() - numSkipped;
            uniqueKeys = new ArrayList<>(m);
            filteredValues = new ArrayList<>(m);
            for (int i = 0, n = keys.size(); i < n; i++) {
                if (!skips[i]) {
                    uniqueKeys.add(keys.get(i));
                    filteredValues.add(values.get(i));
                }
            }
        } else {
            uniqueKeys = keys;
            filteredValues = values;
        }
        // Now apply the filtered updates
        final var view = getView(hookId, uniqueKeys);
        var firstKey = view.firstStorageKey();
        int removals = 0;
        int insertions = 0;
        for (int i = 0, n = uniqueKeys.size(); i < n; i++) {
            final var slot = view.selectedSlots().get(i);
            final var update = SlotUpdate.from(slot, filteredValues.get(i));
            firstKey = switch(update.asAccessType()) {
                case REMOVAL ->
                    {
                        removals++;
                        yield removeSlot(hookId, firstKey, update.key());
                    }
                case INSERTION ->
                    {
                        insertions++;
                        yield insertSlot(hookId, firstKey, update.key(), update.newValueOrThrow());
                    }
                case UPDATE ->
                    {
                        final var currentSlotValue = requireNonNull(storage.get(slot.key()), () -> "Missing current key " + slot.key().key());
                        final var slotValue = new SlotValue(update.newValueOrThrow(), currentSlotValue.previousKey(), currentSlotValue.nextKey());
                        storage.put(slot.key(), slotValue);
                        yield firstKey;
                    }
                default ->
                    firstKey;
            };
        }
        if (insertions != 0 || removals != 0) {
            final int delta = insertions - removals;
            entityCounters.adjustEntityCount(EVM_HOOK_STORAGE, delta);
            final var hookState = view.state();
            hookStates.put(hookId, hookState.copyBuilder().firstContractStorageKey(firstKey).numStorageSlots(hookState.numStorageSlots() + delta).build());
            return delta;
        }
        return 0;
    }

    /**
     * Returns a list of slot values for the given hook and keys.
     * @param hookId the hook ID
     * @param keys the keys
     * @return a list of slots
     * @throws HandleException if the hook
     */
    private EvmHookView getView(@NonNull final HookId hookId, @NonNull final List<Bytes> keys) throws HandleException {
        requireNonNull(hookId);
        requireNonNull(keys);
        final var state = hookStates.get(hookId);
        if (state == null) {
            throw new HandleException(HOOK_NOT_FOUND);
        }
        final List<Slot> slots = new ArrayList<>(keys.size());
        keys.forEach(key -> {
            final var slotKey = new EvmHookSlotKey(hookId, key);
            final var slotValue = storage.getOriginalValue(slotKey);
            slots.add(new Slot(slotKey, slotValue));
        });
        return new EvmHookView(state, slots);
    }
}
