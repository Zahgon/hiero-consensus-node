// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * Used for searching for ancestors events in a hashgraph
 */
public class AncestorSearch {

    /**
     * the iterator that returns ancestors
     */
    private final AncestorIterator iterator;

    /**
     * Create a new ancestor search
     */
    public AncestorSearch() {
        this(new EventVisitedMark());
    }

    /**
     * Create a new ancestor search with the given mark
     * @param mark the instance to use to mark events as visited
     */
    public AncestorSearch(@NonNull final EventVisitedMark mark) {
        this.iterator = new AncestorIterator(mark);
    }

    @NonNull
    public AncestorIterator initializeSearch(@NonNull final EventImpl root, @NonNull final Predicate<EventImpl> valid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventImpl> commonAncestorsOf(@NonNull final List<EventImpl> events, @NonNull final Predicate<EventImpl> valid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
