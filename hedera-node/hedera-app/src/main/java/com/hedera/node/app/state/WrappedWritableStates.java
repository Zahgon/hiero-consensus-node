// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state;

import static java.util.Objects.requireNonNull;
import com.swirlds.state.spi.CommittableWritableStates;
import com.swirlds.state.spi.WrappedWritableKVState;
import com.swirlds.state.spi.WrappedWritableQueueState;
import com.swirlds.state.spi.WrappedWritableSingletonState;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableQueueState;
import com.swirlds.state.spi.WritableSingletonState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * A wrapper around a {@link WritableStates} that provides a wrapped instances of {@link WritableKVState} and
 * {@link WritableSingletonState} of a given {@link WritableStates} delegate.
 */
public class WrappedWritableStates implements WritableStates {

    private final WritableStates delegate;

    private final Map<Integer, WrappedWritableKVState<?, ?>> writableKVStateMap = new HashMap<>();

    private final Map<Integer, WrappedWritableSingletonState<?>> writableSingletonStateMap = new HashMap<>();

    private final Map<Integer, WrappedWritableQueueState<?>> writableQueueStateMap = new HashMap<>();

    /**
     * Constructs a {@link WrappedWritableStates} that wraps the given {@link WritableStates}.
     *
     * @param delegate the {@link WritableStates} to wrap
     * @throws NullPointerException if {@code delegate} is {@code null}
     */
    public WrappedWritableStates(@NonNull final WritableStates delegate) {
        this.delegate = requireNonNull(delegate, "delegate must not be null");
    }

    @Override
    public boolean contains(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Set<Integer> stateIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    @NonNull
    public <K, V> WritableKVState<K, V> get(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    @NonNull
    public <T> WritableSingletonState<T> getSingleton(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    @NonNull
    public <E> WritableQueueState<E> getQueue(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
