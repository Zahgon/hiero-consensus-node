// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.metrics;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * Assigns an auto-incrementing sequence number to events as they are added to the consensus. This is used for metrics purposes.
 */
public class Sequencer {

    /**
     * The first sequence number assigned to an event.
     */
    public static final long FIRST_SEQUENCE = 1L;

    /**
     * A sequence number that indicates that the event has not been assigned a sequence number.
     */
    public static final long NO_SEQUENCE = -1L;

    /**
     * The next sequence number to assign to an event.
     */
    private long nextIndex = FIRST_SEQUENCE;

    /**
     * The last event that was added to consensus.
     */
    private EventImpl lastEventAdded = null;

    public void assignSequenceNumber(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventImpl getLastEventAdded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
