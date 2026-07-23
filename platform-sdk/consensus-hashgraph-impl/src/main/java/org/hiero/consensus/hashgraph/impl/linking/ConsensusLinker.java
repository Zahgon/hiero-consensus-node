// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.linking;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.sequence.map.SequenceMap;
import org.hiero.consensus.model.sequence.map.StandardSequenceMap;

/**
 * Links events to their parents. Expects events to be provided in topological order.
 * <p>
 * Will not link events to parents in the following cases:
 * <ul>
 *     <li>The parent is ancient</li>
 *     <li>The parent's generation does not match the generation claimed by the child event</li>
 *     <li>The parent's time created is greater than or equal to the child's time created</li>
 * </ul>
 */
public class ConsensusLinker {

    /**
     * The initial capacity of the {@link #parentDescriptorMap} and {@link #parentHashMap}
     */
    private static final int INITIAL_CAPACITY = 1024;

    private final LinkerLogsAndMetrics logsAndMetrics;

    /**
     * A sequence map from event descriptor to event.
     * <p>
     * The window of this map is shifted when the minimum non-ancient threshold is changed, so that only non-ancient
     * events are retained.
     */
    private final SequenceMap<EventDescriptorWrapper, EventImpl> parentDescriptorMap;

    /**
     * A map from event hash to event.
     * <p>
     * This map is needed in addition to the sequence map, since we need to be able to look up parent events based on
     * hash. Elements are removed from this map when the window of the sequence map is shifted.
     */
    private final Map<Hash, EventImpl> parentHashMap = new HashMap<>(INITIAL_CAPACITY);

    /**
     * The current event window.
     */
    private EventWindow eventWindow;

    /**
     * Constructor
     *
     * @param logsAndMetrics logs and collects metrics in case of linking issues
     */
    public ConsensusLinker(@NonNull final LinkerLogsAndMetrics logsAndMetrics) {
        this.logsAndMetrics = logsAndMetrics;
        this.eventWindow = EventWindow.getGenesisEventWindow();
        this.parentDescriptorMap = new StandardSequenceMap<>(0, INITIAL_CAPACITY, true, EventDescriptorWrapper::birthRound);
    }

    @Nullable
    public EventImpl linkEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final List<EventImpl> setEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventImpl> getNonAncientEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find the correct parent to link to a child. If a parent should not be linked, null is returned.
     * <p>
     * A parent should not be linked if any of the following are true:
     * <ul>
     *     <li>The parent is ancient</li>
     *     <li>The parent's generation does not match the generation claimed by the child event</li>
     *     <li>The parent's birthRound does not match the claimed birthRound by the child event</li>
     *     <li>The parent's time created is greater than or equal to the child's time created</li>
     * </ul>
     *
     * @param child            the child event
     * @param parentDescriptor the event descriptor for the claimed parent
     * @return the parent to link, or null if no parent should be linked
     */
    @Nullable
    private EventImpl getParentToLink(@NonNull final PlatformEvent child, @Nullable final EventDescriptorWrapper parentDescriptor) {
        if (parentDescriptor == null) {
            // There is no claimed parent for linking.
            return null;
        }
        if (eventWindow.isAncient(parentDescriptor)) {
            // ancient parents don't need to be linked
            return null;
        }
        final EventImpl candidateParent = parentHashMap.get(parentDescriptor.hash());
        if (candidateParent == null) {
            logsAndMetrics.childHasMissingParent(child, parentDescriptor);
            return null;
        }
        if (candidateParent.getBirthRound() != parentDescriptor.eventDescriptor().birthRound()) {
            logsAndMetrics.parentHasIncorrectBirthRound(child, parentDescriptor, candidateParent);
            return null;
        }
        final Instant parentTimeCreated = candidateParent.getBaseEvent().getTimeCreated();
        final Instant childTimeCreated = child.getTimeCreated();
        // only do this check for self parent, since the event creator doesn't consider other parent creation time
        // when deciding on the event creation time
        if (parentDescriptor.creator().equals(child.getDescriptor().creator()) && parentTimeCreated.compareTo(childTimeCreated) >= 0) {
            logsAndMetrics.childTimeIsNotAfterSelfParentTime(child, candidateParent, parentTimeCreated, childTimeCreated);
            return null;
        }
        return candidateParent;
    }
}
