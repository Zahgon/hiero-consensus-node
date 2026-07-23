// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.spi;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * An implementation of {@link ReadableStates} that delegates to another instance, and filters the
 * available set of states.
 */
public class FilteredReadableStates implements ReadableStates {

    /**
     * The {@link ReadableStates} to delegate to
     */
    private final ReadableStates delegate;

    /**
     * The set of states to honor in {@link #delegate}.
     */
    private final Set<Integer> stateIds;

    /**
     * Create a new instance.
     *
     * @param delegate The instance to delegate to
     * @param stateIds The set of state IDs in {@code delegate} to expose
     */
    public FilteredReadableStates(@NonNull final ReadableStates delegate, @NonNull final Set<Integer> stateIds) {
        this.delegate = Objects.requireNonNull(delegate);
        // Only include those state keys that are actually in the underlying delegate
        this.stateIds = stateIds.stream().filter(delegate::contains).collect(Collectors.toUnmodifiableSet());
    }

    @NonNull
    @Override
    public <K, V> ReadableKVState<K, V> get(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T> ReadableSingletonState<T> getSingleton(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <E> ReadableQueueState<E> getQueue(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<Integer> stateIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
