// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli.graph;

import com.swirlds.common.context.PlatformContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.LinkedList;
import java.util.List;
import org.hiero.consensus.crypto.PbjStreamHasher;
import org.hiero.consensus.event.EventGraphSource;
import org.hiero.consensus.event.NoOpIntakeEventCounter;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.orphan.DefaultOrphanBuffer;

/**
 * A wrapper source that processes events from an underlying source through the hasher and orphan buffer,
 * but does NOT run them through consensus.
 *
 * <p>This source processes events lazily through:
 * <ol>
 *   <li>Event hasher - computes the hash for each event</li>
 *   <li>Orphan buffer - links parents, computes ngen, filters orphans</li>
 * </ol>
 *
 * <p>Events that are released from the orphan buffer (i.e., have their parents linked) are returned.
 * Events that remain orphaned (missing parents) are not included in the output.
 * Events that became ancient are not included in the output.
 */
public class OrphanBufferEventGraphSource implements EventGraphSource {

    private final EventGraphSource underlyingSource;

    private final PbjStreamHasher eventHasher;

    private final DefaultOrphanBuffer orphanBuffer;

    /**
     * Buffer of events released from orphan buffer ready to be returned.
     */
    private final LinkedList<PlatformEvent> releasedEventsBuffer;

    /**
     * Creates a source that wraps an underlying source and processes events through hasher and orphan buffer.
     *
     * @param underlyingSource  the underlying source providing raw events
     * @param context           platform context for configuration and metrics
     */
    public OrphanBufferEventGraphSource(@NonNull final EventGraphSource underlyingSource, @NonNull final PlatformContext context) {
        this.underlyingSource = underlyingSource;
        this.eventHasher = new PbjStreamHasher();
        this.orphanBuffer = new DefaultOrphanBuffer(context.getMetrics(), new NoOpIntakeEventCounter());
        this.releasedEventsBuffer = new LinkedList<>();
    }

    @Override
    @NonNull
    public PlatformEvent next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Processes events from the underlying source until at least one event is released to the buffer,
     * or the underlying source is exhausted. This ensures a consistent contract for EventSource.
     */
    private void storeOneIntoBufferIfPossible() {
        while (releasedEventsBuffer.isEmpty() && underlyingSource.hasNext()) {
            processNextEvent();
        }
    }

    /**
     * Processes one event from the underlying source through the hasher and orphan buffer.
     * Any released events are added to the buffer.
     */
    private void processNextEvent() {
        final PlatformEvent event = underlyingSource.next();
        // Hash the event
        eventHasher.hashEvent(event);
        // Process through orphan buffer - may release events with linked parents
        final List<PlatformEvent> releasedEvents = orphanBuffer.handleEvent(event);
        releasedEventsBuffer.addAll(releasedEvents);
    }

    public void setEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
