// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.EventDescriptorWrapper;

/**
 * Local consensus generation (cGen) is computed by the consensus algorithm and used for ordering of events that reach
 * consensus during a round. If two consensus events have the same cGen, the event hash will be used to break the tie.
 * This value needs to be deterministic across all nodes in the network. The value of cGen is temporary, it is only used
 * while ordering consensus events within a single round. Once the round is complete, the cGen value is no longer needed
 * and can be cleared.
 */
public class LocalConsensusGeneration {

    /**
     * The generation value that indicates that the event has not been assigned a cGen value.
     */
    public static final int GENERATION_UNDEFINED = 0;

    /**
     * The generation value that indicates that the event is the first generation of events in the round.
     */
    public static final int FIRST_GENERATION = 1;

    /**
     * Clears the cGen for an event
     */
    private static final Consumer<EventImpl> CLEAR_CGEN = e -> e.setCGen(GENERATION_UNDEFINED);

    public static void assignCGen(@NonNull final List<EventImpl> events) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearCGen(@NonNull final List<EventImpl> events) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the generation of the event. If the event is null, returns {@link #GENERATION_UNDEFINED}.
     *
     * @param event the event to get the generation from
     * @return the generation of the event
     */
    private static int getGeneration(@Nullable final EventImpl event) {
        return event == null ? GENERATION_UNDEFINED : event.getCGen();
    }
}
