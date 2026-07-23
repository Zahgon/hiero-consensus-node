// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.locks.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import org.hiero.base.concurrent.locks.AutoClosableLock;
import org.hiero.base.concurrent.locks.locked.Locked;
import org.hiero.base.concurrent.locks.locked.MaybeLocked;

/**
 * Has similar semantics to {@link AutoLock}, except that it doesn't actually lock anything.
 */
public final class AutoNoOpLock implements AutoClosableLock {

    private static final Locked locked = () -> {
        // intentional no-op
    };

    private static final MaybeLocked maybeLocked = new MaybeLocked() {

        @Override
        public boolean isLockAcquired() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private static final AutoClosableLock instance = new AutoNoOpLock();

    /**
     * Intentionally private. Use {@link #getInstance()} to get an instance.
     */
    private AutoNoOpLock() {
    }

    @NonNull
    public static AutoClosableLock getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Locked lock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Locked lockInterruptibly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public MaybeLocked tryLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public MaybeLocked tryLock(final long time, @NonNull final TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Condition newCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
