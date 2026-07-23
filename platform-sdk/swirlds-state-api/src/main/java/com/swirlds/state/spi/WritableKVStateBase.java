// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.spi;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.*;
import java.util.concurrent.ConcurrentMap;

/**
 * A base class for implementations of {@link WritableKVState}.
 *
 * @param <K> The key type
 * @param <V> The value type
 */
public abstract class WritableKVStateBase<K, V> extends ReadableKVStateBase<K, V> implements WritableKVState<K, V> {

    /**
     * A map of all modified values buffered in this mutable state
     */
    private final Map<K, V> modifications;

    /**
     * A list of listeners to be notified of changes to the state
     */
    private final List<KVChangeListener<K, V>> listeners = new ArrayList<>();

    /**
     * Create a new StateBase.
     *
     * @param stateId The state ID
     * @param label The state label
     */
    protected WritableKVStateBase(final int stateId, final String label) {
        this(stateId, label, new LinkedHashMap<>());
    }

    /**
     * Create a new StateBase from the provided map.
     *
     * @param stateId The state ID
     * @param label The state label
     * @param modifications A map that is used to init the cache.
     */
    protected WritableKVStateBase(final int stateId, @NonNull final String label, @NonNull final Map<K, V> modifications) {
        super(stateId, label);
        this.modifications = Objects.requireNonNull(modifications);
    }

    /**
     * Create a new StateBase from the provided map and read cache.
     *
     * @param stateId The state ID
     * @param label The state label
     * @param modifications A map that is used to init the cache.
     * @param readCache A concurrent map that is used to init the read cache.
     */
    // This constructor is used by some consumers of the API that are outside of this repository.
    @SuppressWarnings("unused")
    protected WritableKVStateBase(final int stateId, @NonNull final String label, @NonNull final Map<K, V> modifications, @NonNull ConcurrentMap<K, V> readCache) {
        super(stateId, label, readCache);
        this.modifications = Objects.requireNonNull(modifications);
    }

    public void registerListener(@NonNull final KVChangeListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public final V get(@NonNull K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public V getOriginalValue(@NonNull K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void put(@NonNull final K key, @NonNull final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void remove(@NonNull final K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final Set<K> modifiedKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     * For the size of a {@link WritableKVState}, we need to take into account the size of the
     * underlying data source, and the modifications that have been made to the state.
     * <ol>
     * <li>if the key is in backing store and is removed in modifications, then it is counted as removed</li>
     * <li>if the key is not in backing store and is added in modifications, then it is counted as addition</li>
     * <li>if the key is in backing store and is added in modifications, then it is not counted as the
     * key already exists in state</li>
     * <li>if the key is not in backing store and is being tried to be removed in modifications,
     * then it is not counted as the key does not exist in state.</li>
     * </ol>
     * @return The size of the state.
     */
    @Deprecated
    public long size() {
        final var sizeOfBackingMap = sizeOfDataSource();
        int numAdditions = 0;
        int numRemovals = 0;
        for (final var mod : modifications.entrySet()) {
            boolean isPresentInBackingMap = readFromDataSource(mod.getKey()) != null;
            boolean isRemovedInMod = mod.getValue() == null;
            if (isPresentInBackingMap && isRemovedInMod) {
                numRemovals++;
            } else if (!isPresentInBackingMap && !isRemovedInMod) {
                numAdditions++;
            }
        }
        return sizeOfBackingMap + numAdditions - numRemovals;
    }

    /**
     * Puts the given key/value pair into the underlying data source.
     *
     * @param key key to update
     * @param value value to put
     */
    protected abstract void putIntoDataSource(@NonNull K key, @NonNull V value);

    /**
     * Removes the given key and implicit value from the underlying data source.
     *
     * @param key key to remove from the underlying data source
     */
    protected abstract void removeFromDataSource(@NonNull K key);

    /**
     * Returns the size of the underlying data source. This can be a merkle map or a virtual map.
     * @return size of the underlying data source.
     */
    protected abstract long sizeOfDataSource();
}
