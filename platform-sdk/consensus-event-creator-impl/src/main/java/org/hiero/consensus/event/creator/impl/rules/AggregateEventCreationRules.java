// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.rules;

import static org.hiero.consensus.event.creator.impl.EventCreationStatus.IDLE;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.event.creator.impl.EventCreationStatus;

/**
 * Combines multiple {@link EventCreationRule} objects into a single object. Allows event creation if all the contained
 * limiters allow event creation.
 */
public class AggregateEventCreationRules implements EventCreationRule {

    private final List<EventCreationRule> rules;

    private EventCreationStatus mostRecentStatus = IDLE;

    public static AggregateEventCreationRules of(@NonNull final List<EventCreationRule> rules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor.
     *
     * @param rules the limiters to combine
     */
    private AggregateEventCreationRules(@NonNull final List<EventCreationRule> rules) {
        this.rules = Objects.requireNonNull(rules);
    }

    @Override
    public boolean isEventCreationPermitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eventWasCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public EventCreationStatus getEventCreationStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
