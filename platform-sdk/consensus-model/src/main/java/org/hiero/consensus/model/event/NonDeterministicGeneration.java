// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.event;

import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.sequence.map.SequenceMap;

/**
 * The non-deterministic generation calculated locally by each node. NGen is calculated for every event that is not an
 * orphan. The value can differ between nodes for the same event and must only ever be used for determining one of the
 * several valid topological orderings, or determining which event is higher in the hashgraph than another (a higher
 * number indicates the event is higher in the hashgraph). NGen will be {@link #GENERATION_UNDEFINED} until set at the
 * appropriate point in the pipeline.
 */
public class NonDeterministicGeneration {

    /**
     * The generation value that indicates that the event has not been assigned an nGen value.
     */
    public static final long GENERATION_UNDEFINED = 0;

    /**
     * The generation value that indicates that the event is the first generation of events.
     */
    public static final long FIRST_GENERATION = 1;

    private NonDeterministicGeneration() {
    }

    public static void assignNGen(@NonNull final PlatformEvent event, @NonNull final SequenceMap<EventDescriptorWrapper, PlatformEvent> eventsWithParents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
