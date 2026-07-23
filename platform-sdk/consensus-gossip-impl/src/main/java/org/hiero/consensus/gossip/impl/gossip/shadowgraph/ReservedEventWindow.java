// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.shadowgraph;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * An event window that has been reserved in the shadowgraph. While this reservation is held, the shadowgraph will not
 * unlink any events that are non-expired with respect to the reserved window.
 */
public class ReservedEventWindow implements AutoCloseable {

    private final EventWindow eventWindow;

    private final ShadowgraphReservation shadowgraphReservation;

    /**
     * Constructor.
     *
     * @param eventWindow            the event window
     * @param shadowgraphReservation the shadowgraph reservation
     */
    public ReservedEventWindow(@NonNull final EventWindow eventWindow, @NonNull final ShadowgraphReservation shadowgraphReservation) {
        this.eventWindow = Objects.requireNonNull(eventWindow);
        this.shadowgraphReservation = Objects.requireNonNull(shadowgraphReservation);
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EventWindow getEventWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReservationCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
