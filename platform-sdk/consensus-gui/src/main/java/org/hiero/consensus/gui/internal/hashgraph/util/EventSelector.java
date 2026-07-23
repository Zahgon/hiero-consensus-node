// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.hashgraph.util;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * This class is responsible for selecting events by clicking in the GUI.
 */
public class EventSelector implements MouseListener {

    private EventImpl selectedEvent = null;

    private final List<EventImpl> stronglySeen = new ArrayList<>();

    private PictureMetadata metadata = null;

    private List<EventImpl> eventsInPicture = List.of();

    public void setMetadata(@NonNull final PictureMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventsInPicture(@NonNull final List<EventImpl> eventsInPicture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelected(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStronglySeen(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mouseClicked(final MouseEvent me) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mousePressed(final MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mouseReleased(final MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mouseEntered(final MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mouseExited(final MouseEvent e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
