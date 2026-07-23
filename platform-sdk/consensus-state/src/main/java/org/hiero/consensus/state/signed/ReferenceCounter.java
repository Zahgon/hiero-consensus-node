// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.state.signed;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;
import org.hiero.base.AbstractReservable;
import org.hiero.base.Reservable;

/**
 * A thread safe object that holds a reference count for an object, and then calls a lambda when it is time to destroy
 * the object.
 */
public class ReferenceCounter extends AbstractReservable {

    private final Runnable onDestroy;

    private final Runnable onReferenceCountException;

    /**
     * Create a new reference counter.
     *
     * @param onDestroy a method that is called when the object is destroyed
     */
    public ReferenceCounter(final Runnable onDestroy) {
        this(onDestroy, null);
    }

    /**
     * Create a new reference counter.
     *
     * @param onDestroy                 a method that is called when the object is destroyed
     * @param onReferenceCountException a method that is called when the object is destroyed, ignored if null
     */
    public ReferenceCounter(@NonNull final Runnable onDestroy, @Nullable final Runnable onReferenceCountException) {
        this.onDestroy = Objects.requireNonNull(onDestroy, "onDestroy");
        this.onReferenceCountException = onReferenceCountException;
    }

    @Override
    protected void onDestroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onReferenceCountException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
