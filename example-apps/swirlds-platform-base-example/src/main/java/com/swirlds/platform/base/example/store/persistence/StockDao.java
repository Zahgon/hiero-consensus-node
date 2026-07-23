// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.base.example.store.persistence;

import com.swirlds.platform.base.example.store.domain.Stock;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * in-memory simple data layer for Stock
 */
public class StockDao {

    private static class InstanceHolder {

        private static final StockDao INSTANCE = new StockDao();
    }

    @NonNull
    public static StockDao getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Map<String, ConcurrentLinkedQueue<Stock>> STOCKS = new ConcurrentHashMap<>();

    @NonNull
    public Stock save(@NonNull final Stock operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<Stock> getAll(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<Stock> getAllWithRemaining(@NonNull final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteByItemId(final String itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
