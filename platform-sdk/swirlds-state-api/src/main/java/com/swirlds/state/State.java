// SPDX-License-Identifier: Apache-2.0
package com.swirlds.state;

import com.swirlds.base.state.Mutable;
import com.swirlds.state.lifecycle.StateMetadata;
import com.swirlds.state.spi.CommittableWritableStates;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableStates;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.base.Releasable;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Hashable;

/**
 * The full state used of the app. The primary implementation is based on a merkle tree, and the data
 * structures provided by the hashgraph platform. But most of our code doesn't need to know that
 * detail, and are happy with just the API provided by this interface.
 */
public interface State extends Mutable, Releasable, Hashable {

    /**
     * Returns a {@link ReadableStates} for the given named service. If such a service doesn't
     * exist, an empty {@link ReadableStates} is returned.
     *
     * @param serviceName The name of the service.
     * @return A collection of {@link ReadableKVState} instances belonging to the service.
     */
    @NonNull
    ReadableStates getReadableStates(@NonNull String serviceName);

    /**
     * Returns a {@link WritableStates} for the given named service. If such a service doesn't
     * exist, an empty {@link WritableStates} is returned.
     *
     * @param serviceName The name of the service.
     * @return A collection of {@link WritableKVState} instance belonging to the service.
     */
    @NonNull
    WritableStates getWritableStates(@NonNull String serviceName);

    default void registerCommitListener(@NonNull final StateChangeListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void unregisterCommitListener(@NonNull final StateChangeListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isHashed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void computeHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getInfoJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void commitSingletons() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void initializeState(@NonNull StateMetadata<?, ?> md) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void removeServiceState(@NonNull String serviceName, int stateId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
