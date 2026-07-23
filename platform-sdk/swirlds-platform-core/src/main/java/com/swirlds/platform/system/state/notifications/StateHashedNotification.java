// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.system.state.notifications;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.notification.AbstractNotification;
import org.hiero.consensus.model.notification.Notification;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * A {@link Notification} that a state hash has been computed.
 */
public class StateHashedNotification extends AbstractNotification {

    private final long roundNumber;

    private final Hash hash;

    public static StateHashedNotification from(@NonNull final ReservedSignedState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StateHashedNotification(final long roundNumber, @NonNull final Hash hash) {
        this.roundNumber = roundNumber;
        this.hash = requireNonNull(hash);
    }

    public long round() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Hash hash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
