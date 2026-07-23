// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.locks.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.hiero.base.concurrent.locks.AutoClosableLock;
import org.hiero.base.concurrent.locks.AutoClosableResourceLock;
import org.hiero.base.concurrent.locks.locked.LockedResource;
import org.hiero.base.concurrent.locks.locked.MaybeLockedResource;

/**
 * An implementation of {@link AutoClosableLock} which holds a resource that needs to be locked before it can be used
 *
 * @param <T>
 * 		the type of resource
 */
public final class ResourceLock<T> implements AutoClosableResourceLock<T> {

    private final Lock lock;

    private final MaybeLockedResource<T> acquired;

    private final MaybeLockedResource<T> notAcquired;

    public ResourceLock(@NonNull final Lock lock, @Nullable final T resource) {
        this.lock = lock;
        acquired = new AcquiredResource<>(lock::unlock, resource);
        notAcquired = new NotAcquiredResource<>();
    }

    @Override
    @NonNull
    public LockedResource<T> lock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public LockedResource<T> lockInterruptibly() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public MaybeLockedResource<T> tryLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public MaybeLockedResource<T> tryLock(final long time, @NonNull final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Condition newCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
