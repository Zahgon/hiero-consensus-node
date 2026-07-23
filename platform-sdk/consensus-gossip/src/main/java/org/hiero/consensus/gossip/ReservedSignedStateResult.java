// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip;

import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * Represents the result of a reconnect operation, containing either a reserved signed state or an exception.
 * This is used as the resource type for the {@link org.hiero.base.concurrent.BlockingResourceProvider}
 * that manages access to reconnect states.
 */
public record ReservedSignedStateResult(@Nullable ReservedSignedState reservedSignedState, @Nullable RuntimeException throwable) implements AutoCloseable {

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
