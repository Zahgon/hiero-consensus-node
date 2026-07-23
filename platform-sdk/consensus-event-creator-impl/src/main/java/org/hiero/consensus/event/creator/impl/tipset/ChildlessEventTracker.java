// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.tipset;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;

/**
 * Keeps track of events created that have no children. These events are candidates to be used as parents when creating
 * a new event. This class is a helper class and does not do ancient window checking on its own. It is up to the caller
 * to only pass non-ancient events and to prune old events when necessary.
 */
public class ChildlessEventTracker {

    /**
     * A map of events created by our peers that have no known children. These events are eligible to be used as other
     * parents the next time this node creates an event.
     */
    private final Map<EventDescriptorWrapper, PlatformEvent> childlessEvents = new HashMap<>();

    /**
     * A map of childless events keyed by node id. Maintaining a single event per node allows us to handle branching
     * appropriately.
     */
    private final Map<NodeId, PlatformEvent> eventsByCreator = new HashMap<>();

    public void addEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerSelfEventParents(@NonNull final List<EventDescriptorWrapper> parents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pruneOldEvents(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Collection<PlatformEvent> getChildlessEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Insert an event into this data structure.
     */
    private void insertEvent(@NonNull final PlatformEvent event) {
        childlessEvents.put(event.getDescriptor(), event);
        eventsByCreator.put(event.getCreatorId(), event);
    }

    /**
     * Remove an event from this data structure.
     */
    private void removeEvent(@NonNull final EventDescriptorWrapper event) {
        final boolean removed = childlessEvents.remove(event) != null;
        if (removed) {
            eventsByCreator.remove(event.creator());
        }
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
