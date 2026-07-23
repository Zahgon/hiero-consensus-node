// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.service;

import static java.util.Objects.isNull;
import com.google.common.base.Preconditions;
import com.swirlds.platform.base.example.ext.BaseContext;
import com.swirlds.platform.base.example.server.CrudService;
import com.swirlds.platform.base.example.store.domain.Inventory;
import com.swirlds.platform.base.example.store.domain.Item;
import com.swirlds.platform.base.example.store.domain.Operation;
import com.swirlds.platform.base.example.store.domain.Operation.OperationDetail;
import com.swirlds.platform.base.example.store.domain.OperationType;
import com.swirlds.platform.base.example.store.domain.Stock;
import com.swirlds.platform.base.example.store.domain.StockHandlingMode;
import com.swirlds.platform.base.example.store.metrics.StoreExampleMetrics;
import com.swirlds.platform.base.example.store.persistence.InventoryDao;
import com.swirlds.platform.base.example.store.persistence.ItemDao;
import com.swirlds.platform.base.example.store.persistence.OperationDao;
import com.swirlds.platform.base.example.store.persistence.OperationDao.Criteria;
import com.swirlds.platform.base.example.store.persistence.StockDao;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Creates Operations
 */
public class OperationService extends CrudService<Operation> {

    private static final Logger logger = LogManager.getLogger(OperationService.class);

    private final OperationDao operationDao;

    private final InventoryDao inventoryDao;

    private final StockDao stockDao;

    private final BaseContext context;

    private final ItemDao itemDao;

    public OperationService(@NonNull final BaseContext context) {
        super(Operation.class);
        this.context = Objects.requireNonNull(context, "context cannot be null");
        this.operationDao = OperationDao.getInstance();
        this.stockDao = StockDao.getInstance();
        this.inventoryDao = InventoryDao.getInstance();
        this.itemDao = ItemDao.getInstance();
    }

    @NonNull
    @Override
    public Operation create(@NonNull final Operation operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private Comparator<? super Stock> getComparator(@Nullable final OperationDetail detail) {
        if (isNull(detail) || StockHandlingMode.FIFO == detail.mode()) {
            return Comparator.comparing(Stock::timestamp);
        } else {
            return Comparator.comparing(Stock::timestamp).reversed();
        }
    }

    @NonNull
    @Override
    public List<Operation> retrieveAll(@NonNull final Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
