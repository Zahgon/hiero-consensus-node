// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.infra;

import static com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore.isAllZeroWord;
import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static com.hedera.node.app.service.token.HookDispatchUtils.HTS_HOOKS_CONTRACT_NUM;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.HookId;
import com.hedera.hapi.node.hooks.EvmHookStorageSlot;
import com.hedera.hapi.node.hooks.EvmHookStorageUpdate;
import com.hedera.hapi.node.state.contract.SlotKey;
import com.hedera.hapi.node.state.contract.SlotValue;
import com.hedera.node.app.service.contract.impl.exec.scope.HandleHederaOperations;
import com.hedera.node.app.service.contract.impl.hevm.HederaWorldUpdater.Enhancement;
import com.hedera.node.app.service.contract.impl.state.ContractStateStore;
import com.hedera.node.app.service.contract.impl.state.StorageAccess.StorageAccessType;
import com.hedera.node.app.service.contract.impl.state.StorageAccesses;
import com.hedera.node.app.service.contract.impl.state.StorageSizeChange;
import com.hedera.node.app.service.contract.impl.state.WritableEvmHookStore;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Provides the logic for maintaining per-contract linked lists of owned storage, and keeping the
 * number of slots used per contract up to date; i.e., the logic for keeping per-contract storage
 * "legible" even though all slots are stored in a single map.
 */
@Singleton
public class IterableStorageManager {

    private static final Logger log = LogManager.getLogger(IterableStorageManager.class);

    @Inject
    public IterableStorageManager() {
        // Dagger2
    }

    public void persistChanges(@NonNull final Enhancement enhancement, @NonNull final List<StorageAccesses> allAccesses, @NonNull final List<StorageSizeChange> allSizeChanges, @NonNull final ContractStateStore store, @NonNull final WritableEvmHookStore writableEvmHookStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param enhancement the enhancement for the current transaction
     * Returns the first storage key for the contract or Bytes.Empty if none exists. df
     * @param contractID the contract id
     * @return the first storage key for the contract or null if none exists.
     */
    @NonNull
    private Bytes contractFirstKeyOf(@NonNull final Enhancement enhancement, @NonNull final ContractID contractID) {
        final var account = enhancement.nativeOperations().getAccount(contractID);
        return account != null ? account.firstContractStorageKey() : Bytes.EMPTY;
    }

    /**
     * Removes the given key from the slot storage and from the linked list of storage for the given contract, and removes the
     *
     * @param store Contract storage store
     * @param firstContractKey The first key in the linked list of storage for the given contract
     * @param contractID The contract id under consideration
     * @param key The slot key to remove
     * @return the new first key in the linked list of storage for the given contract
     */
    @NonNull
    private Bytes removeAccessedValue(@NonNull final ContractStateStore store, @NonNull Bytes firstContractKey, @NonNull final ContractID contractID, @NonNull final Bytes key) {
        requireNonNull(firstContractKey);
        requireNonNull(contractID);
        requireNonNull(store);
        requireNonNull(key);
        final var slotKey = new SlotKey(contractID, key);
        try {
            final var slotValue = slotValueFor(store, slotKey, "Missing key ");
            final var nextKey = slotValue.nextKey();
            final var prevKey = slotValue.previousKey();
            if (!Bytes.EMPTY.equals(nextKey)) {
                updatePrevFor(new SlotKey(contractID, nextKey), prevKey, store);
            }
            if (!Bytes.EMPTY.equals(prevKey)) {
                updateNextFor(new SlotKey(contractID, prevKey), nextKey, store);
            }
            firstContractKey = key.equals(firstContractKey) ? nextKey : firstContractKey;
        } catch (Exception irreparable) {
            // Since maintaining linked lists is not mission-critical, just log the error and continue
            log.error("Failed link management when removing {}; will be unable to" + " expire all slots for contract {}", key, contractID, irreparable);
        }
        store.removeSlot(slotKey);
        return firstContractKey;
    }

    /**
     * Inserts the given key into the slot storage and into the linked list of storage for the given contract.
     *
     * @param store Contract storage store
     * @param firstContractKey The first key in the linked list of storage for the given contract
     * @param newValue The new value for the slot
     * @param contractID The contract id under consideration
     * @param newKey The slot key to insert
     * @return the new first key in the linked list of storage for the given contract
     */
    @NonNull
    private Bytes insertAccessedValue(@NonNull final ContractStateStore store, @NonNull final Bytes firstContractKey, @NonNull final Bytes newValue, @NonNull final ContractID contractID, @NonNull final Bytes newKey) {
        requireNonNull(store);
        requireNonNull(newKey);
        requireNonNull(newValue);
        try {
            if (!Bytes.EMPTY.equals(firstContractKey)) {
                updatePrevFor(new SlotKey(contractID, firstContractKey), newKey, store);
            }
        } catch (Exception irreparable) {
            // Since maintaining linked lists is not mission-critical, just log the error and continue
            log.error("Failed link management when inserting {}; will be unable to" + " expire all slots for contract {}", newKey, contractID, irreparable);
        }
        store.putSlot(new SlotKey(contractID, newKey), new SlotValue(newValue, Bytes.EMPTY, firstContractKey));
        return newKey;
    }

    private void updatePrevFor(@NonNull final SlotKey key, @NonNull final Bytes newPrevKey, @NonNull final ContractStateStore store) {
        final var value = slotValueFor(store, key, "Missing next key ");
        store.putSlot(key, value.copyBuilder().previousKey(newPrevKey).build());
    }

    private void updateNextFor(@NonNull final SlotKey key, @NonNull final Bytes newNextKey, @NonNull final ContractStateStore store) {
        final var value = slotValueFor(store, key, "Missing prev key ");
        store.putSlot(key, value.copyBuilder().nextKey(newNextKey).build());
    }

    @NonNull
    private SlotValue slotValueFor(@NonNull final ContractStateStore store, @NonNull final SlotKey slotKey, @NonNull final String msgOnError) {
        return requireNonNull(store.getSlotValue(slotKey), () -> msgOnError + slotKey.key());
    }
}
