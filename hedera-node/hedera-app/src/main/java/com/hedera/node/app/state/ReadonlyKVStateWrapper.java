// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state;

import static java.util.Objects.requireNonNull;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.WritableKVState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Set;

/**
 * A wrapper around a {@link WritableKVState} that provides read-only access to a given
 * {@link WritableKVState} delegate.
 *
 * @param <K> The type of the key
 * @param <V> The type of the value
 */
public class ReadonlyKVStateWrapper<K, V> implements ReadableKVState<K, V> {

    private final WritableKVState<K, V> delegate;

    /**
     * Create a new wrapper around the given {@code delegate}.
     *
     * @param delegate the {@link WritableKVState} to wrap
     */
    public ReadonlyKVStateWrapper(@NonNull final WritableKVState<K, V> delegate) {
        this.delegate = requireNonNull(delegate, "delegate must not be null");
    }

    @Override
    public int getStateId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public V get(@NonNull K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<K> readKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Deprecated
    public long size() {
        return delegate.size();
    }
}
