// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.spi;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;

/**
 * A convenient base class for mutable singletons.
 *
 * @param <T> The type
 */
public abstract class WritableSingletonStateBase<T> extends ReadableSingletonStateBase<T> implements WritableSingletonState<T> {

    /**
     * A sentinel value to represent null in the backing store.
     */
    private static final Object NULL_VALUE = new Object();

    /**
     * Modified value buffered in this mutable state
     */
    private Object value;

    /**
     * A list of listeners to be notified of changes to the state
     */
    private final List<SingletonChangeListener<T>> listeners = new ArrayList<>();

    /**
     * Creates a new instance.
     *
     * @param stateId The state ID for this instance
     * @param label The state label
     */
    public WritableSingletonStateBase(final int stateId, final String label) {
        super(stateId, label);
    }

    public void registerListener(@NonNull final SingletonChangeListener<T> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private T currentValue() {
        return value == NULL_VALUE ? null : (T) value;
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts the given value into the underlying data source.
     *
     * @param value value to put
     */
    protected abstract void putIntoDataSource(@NonNull T value);

    /**
     * Removes the value related to this singleton from the underlying data source.
     */
    protected abstract void removeFromDataSource();
}
