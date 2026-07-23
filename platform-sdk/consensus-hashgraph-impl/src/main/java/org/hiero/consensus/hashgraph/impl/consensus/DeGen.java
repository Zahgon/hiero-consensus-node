// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;

/**
 * Local Deterministic Generation (DeGen) is assigned to events deterministically across all nodes prior to events
 * reaching consensus. It is only calculated for the descendants of the last round's judges and used to calculate the
 * last seen event (i.e. lastSee()) and is calculated every time metadata is recalculated.
 */
public class DeGen {

    /**
     * The generation value that indicates that the event has not been assigned a DeGen value. (this event is not a
     * degen)
     */
    public static final int GENERATION_UNDEFINED = 0;

    /**
     * The first DeGen value
     */
    public static final int FIRST_GENERATION = 1;

    public static void calculateDeGen(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int parentDeGen(@Nullable final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearDeGen(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
