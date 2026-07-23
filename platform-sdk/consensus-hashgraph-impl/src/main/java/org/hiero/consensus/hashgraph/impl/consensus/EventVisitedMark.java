// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * When searching for events in a graph, this instance is used to mark the ones that have already
 * been visited in order to avoid visiting them more than once. It works by using a different number
 * for each search.
 */
public class EventVisitedMark {

    /**
     * the first mark used by consensus
     */
    private static final int FIRST_MARK = 1;

    /**
     * an event with this number is "marked", all others are "unmarked". Used by the
     * ValidAncestorsIterator
     */
    private int currMark = FIRST_MARK;

    public void nextMark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMark(final int mark) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void markVisited(final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotVisited(final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
