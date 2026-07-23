// SPDX-License-Identifier: Apache-2.0
package org.hiero.base;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;
import org.hiero.base.exceptions.ReferenceCountException;

/**
 * An implementation of {@link Reservable}.
 */
public abstract class AbstractReservable implements Reservable {

    private final AtomicInteger reservationCount = new AtomicInteger(0);

    /**
     * This lambda method is used to increment the reservation count when {@link #reserve()} is called.
     */
    private static final IntUnaryOperator RESERVE = current -> {
        if (current == DESTROYED_REFERENCE_COUNT) {
            throw new ReferenceCountException("can not reserve node that has already been destroyed");
        } else {
            return current + 1;
        }
    };

    /**
     * This lambda method is used to try to increment the reservation count when {@link #tryReserve()} is called.
     */
    private static final IntUnaryOperator TRY_RESERVE = current -> {
        if (current == DESTROYED_REFERENCE_COUNT) {
            return current;
        } else {
            return current + 1;
        }
    };

    /**
     * This lambda method is used to decrement the reservation count when {@link #release()} is called.
     */
    private static final IntUnaryOperator RELEASE = (final int current) -> {
        if (current == DESTROYED_REFERENCE_COUNT) {
            throw new ReferenceCountException("can not release node that has already been destroyed");
        } else if (current == IMPLICIT_REFERENCE_COUNT || current == 1) {
            return DESTROYED_REFERENCE_COUNT;
        } else {
            return current - 1;
        }
    };

    @Override
    public void reserve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean tryReserve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDestroyed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getReservationCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onDestroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onReferenceCountException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void throwIfDestroyed(@NonNull final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
