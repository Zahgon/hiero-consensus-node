// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal.hash;

import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Listens to various events that occur during the hashing process.
 */
public interface VirtualHashListener {

    default void onHashingStarted(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onHashChunkHashed(@NonNull final VirtualHashChunk chunk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onHashingCompleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
