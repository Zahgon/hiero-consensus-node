// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.locks.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.hiero.base.concurrent.locks.IndexLock;
import org.hiero.base.concurrent.locks.locked.Locked;

/**
 * Default implementation of {@link IndexLock}
 */
public final class DefaultIndexLock implements IndexLock {

    private final int parallelism;

    private final Lock[] locks;

    /**
     * Create a new lock for index values.
     *
     * @param parallelism
     * 		the number of unique locks. Higher parallelism reduces chances of collision for non-identical
     * 		indexes at the cost of additional memory overhead.
     */
    public DefaultIndexLock(final int parallelism) {
        this.parallelism = parallelism;
        this.locks = new Lock[parallelism];
        for (int lockIndex = 0; lockIndex < parallelism; lockIndex++) {
            locks[lockIndex] = new ReentrantLock();
        }
    }

    @Override
    public void lock(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void lock(@Nullable final Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unlock(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unlock(@Nullable final Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Locked autoLock(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Locked autoLock(@Nullable final Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fullyLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fullyUnlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Locked autoFullLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
