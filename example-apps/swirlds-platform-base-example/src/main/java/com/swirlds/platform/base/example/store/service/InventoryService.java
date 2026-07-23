// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.service;

import com.swirlds.platform.base.example.server.CrudService;
import com.swirlds.platform.base.example.server.DataTransferUtils;
import com.swirlds.platform.base.example.store.domain.DetailedInventory;
import com.swirlds.platform.base.example.store.domain.DetailedInventory.Movement;
import com.swirlds.platform.base.example.store.domain.DetailedInventory.StockDetail;
import com.swirlds.platform.base.example.store.domain.Inventory;
import com.swirlds.platform.base.example.store.domain.Item;
import com.swirlds.platform.base.example.store.domain.Operation;
import com.swirlds.platform.base.example.store.domain.Operation.OperationDetail;
import com.swirlds.platform.base.example.store.persistence.InventoryDao;
import com.swirlds.platform.base.example.store.persistence.ItemDao;
import com.swirlds.platform.base.example.store.persistence.OperationDao;
import com.swirlds.platform.base.example.store.persistence.OperationDao.Criteria;
import com.swirlds.platform.base.example.store.persistence.StockDao;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * Controls balance operations
 */
public class InventoryService extends CrudService<DetailedInventory> {

    private final ItemDao itemDao;

    private final InventoryDao inventoryDao;

    private final StockDao stockDao;

    private final OperationDao operationDao;

    public InventoryService() {
        super(DetailedInventory.class);
        this.itemDao = ItemDao.getInstance();
        this.stockDao = StockDao.getInstance();
        this.inventoryDao = InventoryDao.getInstance();
        this.operationDao = OperationDao.getInstance();
    }

    @NonNull
    @Override
    public DetailedInventory retrieve(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
