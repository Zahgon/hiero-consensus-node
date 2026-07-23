// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state.spi;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collections;
import java.util.Set;

/**
 * An implementation of {@link WritableStates} that is always empty.
 */
public class EmptyWritableStates implements WritableStates {

    public static final WritableStates INSTANCE = new EmptyWritableStates();

    @NonNull
    @Override
    public final <K, V> WritableKVState<K, V> get(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final <T> WritableSingletonState<T> getSingleton(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final <E> WritableQueueState<E> getQueue(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean contains(final int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public final Set<Integer> stateIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
