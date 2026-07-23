// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.state.signed;

import static org.hiero.consensus.state.signed.ReservedSignedState.createNullReservation;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.base.concurrent.locks.AutoClosableLock;
import org.hiero.base.concurrent.locks.Locks;
import org.hiero.base.concurrent.locks.locked.Locked;

/**
 * Similar to an {@link java.util.concurrent.atomic.AtomicReference AtomicReference&lt;SignedState&gt;}, but with the
 * additional functionality of holding a reservation on the contained state.
 */
public class SignedStateReference {

    private ReservedSignedState reservedSignedState = createNullReservation();

    private final AutoClosableLock lock = Locks.createAutoLock();

    /**
     * Create a new signed state reference with a null initial state.
     */
    public SignedStateReference() {
    }

    /**
     * Create a new signed state reference with an initial state.
     *
     * @param signedState a signed state
     * @param reason      a short description of why this SignedState is being reserved. Each location where a
     *                    SignedState is reserved should attempt to use a unique reason, as this makes debugging
     *                    reservation bugs easier.
     */
    public SignedStateReference(@NonNull final SignedState signedState, @NonNull final String reason) {
        set(signedState, reason);
    }

    public void set(@Nullable final SignedState signedState, @NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReservedSignedState getAndReserve(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
