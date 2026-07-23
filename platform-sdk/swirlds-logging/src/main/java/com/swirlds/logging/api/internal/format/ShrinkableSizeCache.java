// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal.format;

import com.swirlds.base.internal.BaseExecutorFactory;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.Deque;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;

/**
 * A concurrent map that at given frequency shrinks back to a max size by removing the eldest entries. This map size is
 * not fixed, it will eventually shrink-back to its maximum.
 *
 * @param <K> the type for key
 * @param <V> the type for value
 */
public class ShrinkableSizeCache<K, V> implements Map<K, V> {

    public static final int MAX_ENTRIES = 10000;

    public static final int SHRINK_PERIOD_MS = 1000;

    private final Deque<K> insertionOrderList = new ConcurrentLinkedDeque<>();

    private final Map<K, V> delegatedMap = new ConcurrentHashMap<>();

    /**
     * Creates a ShrinkableSizeCache with MAX_ENTRIES max size and SHRINK_PERIOD_MS shrink period.
     */
    public ShrinkableSizeCache() {
        this(ShrinkableSizeCache.MAX_ENTRIES);
    }

    /**
     * Creates a ShrinkableSizeCache with configurable max size and SHRINK_PERIOD_MS shrink period.
     *
     * @param maxSize configurable max size for the cache
     */
    public ShrinkableSizeCache(final int maxSize) {
        this(maxSize, SHRINK_PERIOD_MS);
    }

    /**
     * Creates a ShrinkableSizeCache with configurable max size and shrink period.
     *
     * @param maxSize          configurable max size for the cache
     * @param shrinkPeriodInMs configurable shrink period for the cache
     */
    public ShrinkableSizeCache(final int maxSize, final int shrinkPeriodInMs) {
        Runnable cleanUpTask = () -> {
            while (insertionOrderList.size() > maxSize) {
                delegatedMap.remove(insertionOrderList.pop());
            }
            ShrinkableSizeCache.this.afterUpdate();
        };
        BaseExecutorFactory.getInstance().getScheduledExecutor().scheduleAtFixedRate(cleanUpTask, shrinkPeriodInMs, shrinkPeriodInMs, TimeUnit.MILLISECONDS);
    }

    protected void afterUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsKey(final Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsValue(final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V get(final Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V put(final K key, final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V remove(final Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Collection<V> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<Entry<K, V>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
