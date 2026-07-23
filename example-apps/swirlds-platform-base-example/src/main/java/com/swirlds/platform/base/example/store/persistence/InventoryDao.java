// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.persistence;

import com.swirlds.platform.base.example.store.domain.Inventory;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * in-memory simple data layer for Inventory
 */
public class InventoryDao {

    private static class InstanceHolder {

        private static final InventoryDao INSTANCE = new InventoryDao();
    }

    @NonNull
    public static InventoryDao getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Map<String, InnerItemExistence> INVENTORY = new ConcurrentHashMap<>();

    @NonNull
    public Inventory saveOrUpdate(@NonNull final Inventory existence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Inventory findByItemId(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Inventory findWithBlockForUpdate(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void release(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteByItemId(final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private InnerItemExistence internalFindWithBlockForUpdate(@NonNull final String itemId) {
        final InnerItemExistence itemExistence = INVENTORY.get(itemId);
        if (itemExistence == null) {
            return null;
        }
        itemExistence.lock.lock();
        return itemExistence;
    }

    private record InnerItemExistence(Integer amount, ReentrantLock lock) {

        public InnerItemExistence(final Integer amount) {
            this(amount, new ReentrantLock());
        }
    }
}
