// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.persistence;

import com.swirlds.platform.base.example.store.domain.Item;
import com.swirlds.platform.base.example.store.persistence.exception.EntityNotFoundException;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * in-memory simple data layer for Items
 */
public class ItemDao {

    private static class InstanceHolder {

        private static final ItemDao INSTANCE = new ItemDao();
    }

    @NonNull
    public static ItemDao getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Map<UUID, Item> ITEMS = new ConcurrentHashMap<>();

    @NonNull
    public Item save(@NonNull final Item item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Item findById(@NonNull final String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteById(@NonNull final String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<Item> findAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Integer countAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
