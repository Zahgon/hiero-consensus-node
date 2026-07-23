// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.locks.internal;

import com.swirlds.base.utility.AutoCloseableNonThrowing;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.base.concurrent.locks.locked.MaybeLockedResource;

/**
 * An instance which is returned by the {@link ResourceLock} when the lock is acquired. Provides access to the locked
 * resource.
 *
 * @param <T>
 * 		the type of resource
 */
public final class AcquiredResource<T> implements MaybeLockedResource<T> {

    private final AutoCloseableNonThrowing unlock;

    private T resource;

    public AcquiredResource(@NonNull final AutoCloseableNonThrowing unlock, @Nullable final T resource) {
        this.unlock = unlock;
        this.resource = resource;
    }

    @Override
    @Nullable
    public T getResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setResource(@Nullable final T resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLockAcquired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
