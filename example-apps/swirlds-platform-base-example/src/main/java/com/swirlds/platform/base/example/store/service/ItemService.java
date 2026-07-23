// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.service;

import com.swirlds.platform.base.example.server.CrudService;
import com.swirlds.platform.base.example.store.domain.Inventory;
import com.swirlds.platform.base.example.store.domain.Item;
import com.swirlds.platform.base.example.store.persistence.InventoryDao;
import com.swirlds.platform.base.example.store.persistence.ItemDao;
import com.swirlds.platform.base.example.store.persistence.StockDao;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Controls items crud
 */
public class ItemService extends CrudService<Item> {

    private final ItemDao dao;

    private final InventoryDao inventoryDao;

    public ItemService() {
        super(Item.class);
        this.dao = ItemDao.getInstance();
        this.inventoryDao = InventoryDao.getInstance();
    }

    @Override
    public void delete(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Item create(@NonNull final Item body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Item retrieve(@NonNull final String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<Item> retrieveAll(@NonNull final Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
