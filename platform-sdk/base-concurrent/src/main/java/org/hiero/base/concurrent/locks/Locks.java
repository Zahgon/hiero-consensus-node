// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.locks;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.locks.ReentrantLock;
import org.hiero.base.concurrent.locks.internal.AutoLock;
import org.hiero.base.concurrent.locks.internal.DefaultIndexLock;
import org.hiero.base.concurrent.locks.internal.ResourceLock;

/**
 * Factory for all custom Locks. Should be used as a facade for the API.
 */
public interface Locks {

    @NonNull
    static IndexLock createIndexLock(final int parallelism) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static AutoClosableLock createAutoLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    static <T> AutoClosableResourceLock<T> createResourceLock(@NonNull final T resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
