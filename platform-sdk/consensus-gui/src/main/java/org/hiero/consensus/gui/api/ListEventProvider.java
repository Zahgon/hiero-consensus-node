// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.api;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.model.event.PlatformEvent;

/**
 * Provides events for the GUI by using a list of events
 */
public class ListEventProvider implements GuiEventProvider {

    private final List<PlatformEvent> events;

    private int index;

    /**
     * Constructor
     *
     * @param events the list of events
     */
    public ListEventProvider(@NonNull final List<PlatformEvent> events) {
        Objects.requireNonNull(events);
        this.events = events;
        this.index = 0;
    }

    @Override
    @NonNull
    public List<PlatformEvent> provideEvents(final int numberOfEvents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
