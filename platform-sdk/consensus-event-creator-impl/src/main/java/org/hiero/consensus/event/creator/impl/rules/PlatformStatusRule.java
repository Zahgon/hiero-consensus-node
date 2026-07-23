// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.rules;

import static org.hiero.consensus.event.creator.impl.EventCreationStatus.PLATFORM_STATUS;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.consensus.event.creator.impl.EventCreationStatus;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.model.transaction.SignatureTransactionCheck;

/**
 * Limits the creation of new events depending on the current platform status.
 */
public class PlatformStatusRule implements EventCreationRule {

    private final SignatureTransactionCheck signatureTransactionCheck;

    /**
     * The current platform status.
     */
    private PlatformStatus platformStatus;

    /**
     * Constructor.
     *
     * @param signatureTransactionCheck checks for pending signature transactions
     */
    public PlatformStatusRule(@NonNull final SignatureTransactionCheck signatureTransactionCheck) {
        this.signatureTransactionCheck = Objects.requireNonNull(signatureTransactionCheck);
    }

    @Override
    public boolean isEventCreationPermitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPlatformStatus(final PlatformStatus platformStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventWasCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EventCreationStatus getEventCreationStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
