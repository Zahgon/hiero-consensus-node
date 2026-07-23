// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.shadowgraph;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static com.swirlds.logging.legacy.LogMarker.SYNC_INFO;
import static org.hiero.consensus.model.hashgraph.ConsensusConstants.ROUND_FIRST;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.Clearable;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.event.IntakeEventCounter;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * The primary purpose of the shadowgraph is to unlink events when it is safe to do so. In order to decide when it is
 * safe to unlink an event, it allows for batches of events (by ancient indicator) to be reserved.
 */
public class Shadowgraph implements Clearable {

    private static final Logger logger = LogManager.getLogger(Shadowgraph.class);

    /**
     * The ancient indicator indicating that nothing is currently reserved.
     */
    public static final int NO_RESERVATION = -1;

    /**
     * The shadowgraph represented in a map from has to shadow event.
     */
    private final HashMap<Hash, ShadowEvent> hashToShadowEvent;

    /**
     * Map from ancient indicator to all shadow events with that ancient indicator.
     */
    private final Map<Long, Set<ShadowEvent>> /* ancient indicator */
    indicatorToShadowEvent;

    /**
     * The set of all tips for the shadowgraph. A tip is an event with no self child (could have other children)
     */
    private final HashSet<ShadowEvent> tips;

    /**
     * The oldest ancient indicator that has not yet been expired
     */
    private long oldestUnexpiredIndicator;

    /**
     * The list of all currently reserved indicators and their number of reservations.
     */
    private final LinkedList<ShadowgraphReservation> reservationList;

    /**
     * Encapsulates metrics for the shadowgraph.
     */
    private final ShadowgraphMetrics metrics;

    /**
     * the number of nodes in the network, used for debugging
     */
    private final int numberOfNodes;

    /**
     * The most recent event window we know about.
     */
    private EventWindow eventWindow;

    /**
     * For each peer, track the number of events in the intake pipeline prior to the shadowgraph.
     */
    private final IntakeEventCounter intakeEventCounter;

    /**
     * Constructor.
     *
     * @param metrics the metrics system
     * @param numberOfNodes the number of nodes in the network
     * @param intakeEventCounter tracks events in the intake pipeline
     */
    public Shadowgraph(@NonNull final Metrics metrics, final int numberOfNodes, @NonNull final IntakeEventCounter intakeEventCounter) {
        this.metrics = new ShadowgraphMetrics(metrics);
        this.numberOfNodes = numberOfNodes;
        this.intakeEventCounter = Objects.requireNonNull(intakeEventCounter);
        tips = new HashSet<>();
        hashToShadowEvent = new HashMap<>();
        indicatorToShadowEvent = new HashMap<>();
        reservationList = new LinkedList<>();
    }

    /**
     * Define the starting event window for the shadowgraph
     *
     * @param eventWindow the starting event window
     */
    private void startWithEventWindow(@NonNull final EventWindow eventWindow) {
        this.eventWindow = eventWindow;
        oldestUnexpiredIndicator = eventWindow.expiredThreshold();
        logger.info(STARTUP.getMarker(), "Shadowgraph starting from expiration threshold {}", eventWindow.expiredThreshold());
    }

    public synchronized void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Disconnect all shadow events to help the garbage collector.
     */
    private void disconnectShadowEvents() {
        for (final ShadowEvent shadow : hashToShadowEvent.values()) {
            shadow.clear();
        }
    }

    @NonNull
    public synchronized ReservedEventWindow reserve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public synchronized EventWindow getEventWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determines if the provided {@code hash} is in the shadowgraph.
     *
     * @param hash the hash to look for
     * @return true if the hash matches the hash of a shadow event in the shadowgraph, false otherwise
     * @deprecated still used by tests, planned for removal. Do not add new uses.
     */
    @Deprecated(forRemoval = true)
    public synchronized boolean isHashInGraph(final Hash hash) {
        return hashToShadowEvent.containsKey(hash);
    }

    public Set<ShadowEvent> findAncestors(final Iterable<ShadowEvent> events, final Predicate<ShadowEvent> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Private method that searches for ancestors and takes a HashSet as input. This method exists for efficiency, when
     * looking for ancestors of multiple events, we want to append to the same HashSet.
     *
     * @param ancestors the HashSet to add ancestors to
     * @param event     the event to find ancestors of
     * @param predicate determines whether or not to add the ancestor to the return list
     */
    private void findAncestors(final HashSet<ShadowEvent> ancestors, final ShadowEvent event, final Predicate<ShadowEvent> predicate) {
        final Deque<ShadowEvent> todoStack = new ArrayDeque<>();
        for (final ShadowEvent parent : event.getAllParents()) {
            todoStack.push(parent);
        }
        // perform a depth first search of self and other parents
        while (!todoStack.isEmpty()) {
            final ShadowEvent testEvent = todoStack.pop();
            /*
            IF

            1. the event is not expired
            AND
            2. the predicate passes
            AND
            3. the event is not already in ancestors,

            THEN

            add it to ancestors and push any non-null parents to the stack
             */
            if (!expired(testEvent.getPlatformEvent().getDescriptor()) && predicate.test(testEvent) && ancestors.add(testEvent)) {
                for (final ShadowEvent parent : testEvent.getAllParents()) {
                    todoStack.push(parent);
                }
            }
        }
    }

    /**
     * Looks for events in an ancient indicator range that pass the provided predicate.
     *
     * @param lowerBound the start of the range (inclusive)
     * @param upperBound the end of the range (exclusive)
     * @param predicate  the predicate to filter out events
     * @return a collection of events found
     * @deprecated planned for removal, do not add new uses
     */
    @Deprecated(forRemoval = true)
    @NonNull
    public synchronized Collection<PlatformEvent> findByAncientIndicator(final long lowerBound, final long upperBound, @NonNull final Predicate<PlatformEvent> predicate) {
        final List<PlatformEvent> result = new ArrayList<>();
        if (lowerBound >= upperBound) {
            return result;
        }
        for (long indicator = lowerBound; indicator < upperBound; indicator++) {
            indicatorToShadowEvent.getOrDefault(indicator, Collections.emptySet()).stream().map(shadowEvent -> shadowEvent.getPlatformEvent()).filter(predicate).forEach(result::add);
        }
        return result;
    }

    public synchronized void updateEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes reservations that can and should be expired, starting with the oldest ancient indicator reservation.
     *
     * @return the oldest ancient indicator with at least one reservation, or {@code -1} if there are no reservations
     */
    private long pruneReservationList() {
        long oldestReservedIndicator = NO_RESERVATION;
        // Iterate through the reservation list in ascending ancient indicator order, removing reservations
        // for indicators that can and should be expired.
        final Iterator<ShadowgraphReservation> iterator = reservationList.iterator();
        while (iterator.hasNext()) {
            final ShadowgraphReservation reservation = iterator.next();
            final long reservedIndicator = reservation.getReservedThreshold();
            if (reservation.getReservationCount() > 0) {
                // As soon as we find a reserved indicator, stop iterating
                oldestReservedIndicator = reservation.getReservedThreshold();
                break;
            } else if (reservedIndicator < eventWindow.expiredThreshold()) {
                // If the number of reservations is 0 and the
                // indicator should be expired, remove the reservation
                iterator.remove();
            } else {
                // If the expireBelow indicator is reached, stop
                // because no more indicators should be expired
                break;
            }
        }
        return oldestReservedIndicator;
    }

    /**
     * Expires a single {@link ShadowEvent} from the shadowgraph.
     *
     * @param shadow the shadow event to expire
     */
    private void expire(final ShadowEvent shadow) {
        // Remove the shadow from the shadowgraph
        hashToShadowEvent.remove(shadow.getBaseHash());
        // Remove references to parent shadows so this event gets garbage collected
        shadow.clear();
        tips.remove(shadow);
    }

    @Nullable
    public synchronized ShadowEvent shadow(@Nullable final EventDescriptorWrapper e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized List<ShadowEvent> shadows(final List<Hash> hashes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public synchronized PlatformEvent hashgraphEvent(@Nullable final Hash h) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public synchronized List<ShadowEvent> getTips() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized boolean addEvent(@NonNull final PlatformEvent event) throws ShadowgraphInsertionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ShadowgraphReservation newReservation() {
        final ShadowgraphReservation reservation = new ShadowgraphReservation(eventWindow.expiredThreshold());
        reservationList.addLast(reservation);
        return reservation;
    }

    private ShadowEvent shadow(final Hash h) {
        return hashToShadowEvent.get(h);
    }

    @Nullable
    public synchronized PlatformEvent getEvent(@Nullable final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Attach a shadow of a Hashgraph event to this graph. Only a shadow for which a parent hash matches a hash in
     * this@entry is inserted.
     *
     * @param event The Hashgraph event shadow to be inserted
     * @return the inserted shadow event
     */
    @NonNull
    private ShadowEvent insert(@NonNull final PlatformEvent event) {
        final List<ShadowEvent> allParents = new ArrayList<>(event.getAllParents().size());
        // If e has an unexpired parent that is not already referenced by the shadowgraph, then we log an error. This
        // is only a sanity check, so there is no need to prevent insertion
        for (final EventDescriptorWrapper parent : event.getAllParents()) {
            final ShadowEvent shadow = shadow(parent);
            final boolean known = shadow != null;
            final boolean expired = expired(parent);
            if (!known && !expired) {
                logger.info(STARTUP.getMarker(), "Missing non-expired other parent for {}", event);
            }
            if (known) {
                allParents.add(shadow);
            }
        }
        final ShadowEvent se = new ShadowEvent(event, allParents);
        hashToShadowEvent.put(se.getBaseHash(), se);
        final long ancientIndicator = event.getBirthRound();
        if (!indicatorToShadowEvent.containsKey(ancientIndicator)) {
            indicatorToShadowEvent.put(ancientIndicator, new HashSet<>());
        }
        indicatorToShadowEvent.get(ancientIndicator).add(se);
        return se;
    }

    /**
     * Predicate to determine if an event has expired.
     *
     * @param event The event.
     * @return true iff the given event is expired
     */
    private boolean expired(final EventDescriptorWrapper event) {
        return event.birthRound() < oldestUnexpiredIndicator;
    }

    /*
     * Given an Event, `e`, with parent p, where p may be either self-parent or other-parent, the
     * following test is applied to the parent p:
     *
     *   has parent   known parent   expired parent      insertable
     *   --------------------------------------------+------------
     *   false                                       |   true
     *   true         false          false           |   false
     *   true         true           false           |   true
     *   true         false          true            |   true
     *   true         true           true            |   true
     *
     * and the following test is applied to the event `e`:
     *
     *   is null      null shadow    expired             insertable
     *   --------------------------------------------+------------
     *   true                                        |   false
     *                true                           |   false
     *                               true            |   false
     *   false        false          false           |   true
     *
     * The parent test above is applied to both of self-parent and other-parent. If the test
     * is false for either parent, then `e` is not insertable. Else, `e` is insertable.
     *
     * I.e., the expression
     *
     *  test(`e`) && test(self-parent of `e`) && test(other-parent of `e`)
     *
     * is evaluated, where "test" is as defined above for the event `e` and for its parents.
     * The result of that evaluation  determines whether `e` is insertable.
     *
     * return: true iff e is to be inserted
     *
     */
    /**
     * Determine whether an event is insertable at time of call.
     *
     * @param e The event to evaluate
     * @return An insertable status, indicating whether the event can be inserted, and if not, the reason it can not be
     * inserted.
     */
    @NonNull
    private InsertableStatus insertable(@NonNull final PlatformEvent e) {
        // No multiple insertions
        if (shadow(e.getDescriptor()) != null) {
            return InsertableStatus.DUPLICATE_SHADOW_EVENT;
        }
        // An expired event will not be referenced in the graph.
        if (expired(e.getDescriptor())) {
            return InsertableStatus.EXPIRED_EVENT;
        }
        // If all parents are null, then insertion is allowed. This will create
        // a new tree in the forest view of the graph.
        return InsertableStatus.INSERTABLE;
    }
}
