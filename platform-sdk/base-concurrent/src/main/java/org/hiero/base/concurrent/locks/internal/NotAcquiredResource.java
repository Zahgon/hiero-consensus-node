// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.locks.internal;

import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.base.concurrent.locks.locked.MaybeLockedResource;

/**
 * Return an instance of this when a {@link ResourceLock} has not been acquired
 */
public final class NotAcquiredResource<T> implements MaybeLockedResource<T> {

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public T getResource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setResource(@Nullable T resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLockAcquired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
