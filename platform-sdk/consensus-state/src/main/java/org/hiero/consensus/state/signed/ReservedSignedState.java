// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.state.signed;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import com.swirlds.base.utility.AutoCloseableNonThrowing;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.exceptions.ReferenceCountException;

/**
 * A wrapper around a signed state that holds a reservation. Until this wrapper is released/closed, the signed state
 * contained within will not be destroyed.
 * <p>
 * This class is not thread safe. That is, it is not safe for one thread to access this object while another thread is
 * asynchronously closing it. Each thread should hold its instance of this class (and therefore its own
 * reservation) if it needs to access a state.
 */
public class ReservedSignedState implements AutoCloseableNonThrowing {

    private static final Logger logger = LogManager.getLogger(ReservedSignedState.class);

    /**
     * The next reservation id to use. It is ok that this is static, since we don't care which ID any particular
     * reservation has, as long as that ID is unique.
     */
    private static final AtomicLong nextReservationId = new AtomicLong(0);

    private final SignedState signedState;

    private final String reason;

    private final long reservationId;

    private boolean closed = false;

    @NonNull
    public static ReservedSignedState createNullReservation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a wrapper around null (for scenarios where we are storing a null signed state).
     */
    private ReservedSignedState() {
        this.signedState = null;
        this.reason = "";
        this.reservationId = nextReservationId.getAndIncrement();
    }

    /**
     * Create a new reserved signed state.
     *
     * @param signedState   the signed state to reserve
     * @param reason        a short description of why this SignedState is being reserved. Each location where a
     *                      SignedState is reserved should attempt to use a unique reason, as this makes debugging
     *                      reservation bugs easier.
     * @param reservationId a unique id to track reserving and releasing of signed states
     */
    private ReservedSignedState(@NonNull final SignedState signedState, @NonNull final String reason, final long reservationId) {
        this.signedState = Objects.requireNonNull(signedState);
        this.reason = Objects.requireNonNull(reason);
        this.reservationId = reservationId;
    }

    @NonNull
    static ReservedSignedState createAndReserve(@NonNull final SignedState signedState, @NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ReservedSignedState getAndReserve(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public ReservedSignedState tryGetAndReserve(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SignedState get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public SignedState getNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    String getReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getReservationId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Throw an exception if this wrapper has been closed.
     */
    private void throwIfClosed() {
        if (closed) {
            if (signedState != null) {
                final SignedStateHistory history = signedState.getHistory();
                if (history != null) {
                    logger.error(EXCEPTION.getMarker(), "This ReservedSignedState has already been closed, dumping history. " + "Reservation ID = {}, reservation reason ={}\n{},", reservationId, reason, history);
                }
            }
            throw new ReferenceCountException("This ReservedSignedState has been closed.");
        }
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
