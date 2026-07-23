// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * This is an iterator over all valid ancestors of a given root event, that are reachable through
 * valid ancestors. The "valid" ancestors are defined by a lambda predicate passed in to the
 * {@link #initializeSearch(EventImpl, Predicate)} method.
 *
 * <p>It can be used to read or modify the events. This does not implement Collection, because its
 * only purpose to allow iteration over those events. The iteration is depth first, and backtracks
 * each time it reaches an invalid event (one for which the predicate returns false).
 *
 * <p>It is not threadsafe, and will silently fail without throwing any exceptions if you attempt to
 * create and use two at the same time, even if they are in the same thread, and even if they are
 * only used to read and not write. So always create only one at a time, and ensure that you are
 * done with it before creating another one.
 *
 * <p>This returns all ancestors of the root event that are valid. It iterates in an order that
 * always returns a parent before its child. The root itself is considered to be one of the
 * ancestors, and is last in the iteration.
 *
 * <p>Recursion happens on self parents before other parents. So if there are multiple paths from
 * the root to an event, it will use the path that stays on a line of self parents for as far down
 * as possible before leaving that line.
 */
public class AncestorIterator implements Iterator<EventImpl> {

    private static final int INITIAL_STACK_SIZE = 300;

    private final EventVisitedMark mark;

    /**
     * stack of EventImpl on the path to curr
     */
    private final Deque<EventImpl> stackRef = new ArrayDeque<>(INITIAL_STACK_SIZE);

    /**
     * stack of state
     */
    private final Deque<IteratorState> stackState = new ArrayDeque<>(INITIAL_STACK_SIZE);

    /**
     * stack of selfAncestor
     */
    private final Deque<Boolean> stackSelfAncestor = new ArrayDeque<>(INITIAL_STACK_SIZE);

    /**
     * stack of timeReachedRoot
     */
    private final Deque<Instant> stackTime = new ArrayDeque<>(INITIAL_STACK_SIZE);

    /**
     * the current event reached in the search
     */
    private EventImpl curr;

    /**
     * a lambda which filters which ancestors are of interest: only each event e for which
     * valid(e)==true
     */
    private Predicate<EventImpl> valid;

    /**
     * the time when the event last returned by the iterator's next() first reached the creator of
     * root
     */
    private Instant timeReachedRoot;

    /**
     * becomes false when done and hasNext should return false
     */
    private boolean hasNext = false;

    /**
     * the state of the state machine searching from curr
     */
    private IteratorState state;

    /**
     * is curr a self ancestor of the judge?
     */
    private boolean selfAncestor;

    /**
     * stack of the index of the next other parent to try to traverse into
     */
    private final Deque<Integer> stackNextOtherParentIndex = new ArrayDeque<>(INITIAL_STACK_SIZE);

    /**
     * the index of the next other parent to try to traverse into
     */
    private int nextOtherParentIndex = 0;

    private enum IteratorState {

        TRAVERSING_SELF_PARENT, TRAVERSING_OTHER_PARENT, BOTTOM
    }

    /**
     * Create an iterator that will iterate over all ancestors of a given event
     * @param mark the instance to use to mark events as visited
     */
    public AncestorIterator(@NonNull final EventVisitedMark mark) {
        this.mark = mark;
    }

    public void initializeSearch(@NonNull final EventImpl root, @NonNull final Predicate<EventImpl> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void clear() {
        stackRef.clear();
        stackState.clear();
        stackSelfAncestor.clear();
        stackTime.clear();
        curr = null;
        valid = null;
        timeReachedRoot = null;
        hasNext = false;
        state = null;
        selfAncestor = false;
    }

    @NonNull
    public Instant getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public EventImpl next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
