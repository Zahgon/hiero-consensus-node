// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.rules;

import static org.hiero.consensus.event.creator.impl.EventCreationStatus.QUIESCENCE;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.event.creator.impl.EventCreationStatus;
import org.hiero.consensus.model.quiescence.QuiescenceCommand;

/**
 * Limits the creation of new events if system is in QUIESCE mode
 */
public class QuiescenceRule implements EventCreationRule {

    /**
     * Current QuiescenceCommand of the system
     */
    private QuiescenceCommand quiescenceCommand = QuiescenceCommand.DONT_QUIESCE;

    /**
     * Constructor.
     */
    public QuiescenceRule() {
    }

    @Override
    public boolean isEventCreationPermitted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void quiescenceCommand(@NonNull final QuiescenceCommand quiescenceCommand) {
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
