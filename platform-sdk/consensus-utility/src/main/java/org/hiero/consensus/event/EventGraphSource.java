// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import org.hiero.consensus.model.event.PlatformEvent;

/**
 * A source of events that form a graph.
 * Similar to {@link java.util.Iterator} but specialized for {@link PlatformEvent}.
 */
public interface EventGraphSource {

    /**
     * Returns the next event from this source.
     *
     * @return the next platform event
     * @throws java.util.NoSuchElementException if no more events are available
     */
    @NonNull
    PlatformEvent next();

    default List<PlatformEvent> nextEvents(final int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if there are more events available from this source.
     *
     * @return true if more events exist, false otherwise
     */
    boolean hasNext();

    default void forEachRemaining(@NonNull final Consumer<PlatformEvent> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
