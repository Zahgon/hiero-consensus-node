// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.state;

import static java.util.Objects.requireNonNull;
import com.swirlds.state.State;
import com.swirlds.state.spi.ReadableStates;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Hashable;

/**
 * A {@link State} that wraps another {@link State} and provides a {@link #commit()} method that
 * commits all modifications to the underlying state.
 */
public class WrappedState implements State, Hashable {

    private final State delegate;

    private final Map<String, WrappedWritableStates> writableStatesMap = new HashMap<>();

    /**
     * Constructs a {@link WrappedState} that wraps the given {@link State}.
     *
     * @param delegate the {@link State} to wrap
     * @throws NullPointerException if {@code delegate} is {@code null}
     */
    public WrappedState(@NonNull final State delegate) {
        this.delegate = requireNonNull(delegate, "delegate must not be null");
    }

    public boolean isModified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ReadableStates getReadableStates(@NonNull String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public WritableStates getWritableStates(@NonNull String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void commit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHash(Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
