// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.tipset;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import com.hedera.hapi.node.state.roster.Roster;
import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.throttle.RateLimitedLogger;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.sequence.map.SequenceMap;
import org.hiero.consensus.model.sequence.map.StandardSequenceMap;

/**
 * Computes and tracks tipsets for non-ancient events.
 */
public class TipsetTracker {

    private static final Logger logger = LogManager.getLogger(TipsetTracker.class);

    private static final int INITIAL_TIPSET_MAP_CAPACITY = 64;

    /**
     * Tipsets for all non-ancient events we know about.
     */
    private final SequenceMap<EventDescriptorWrapper, Tipset> tipsets;

    /**
     * This tipset is equivalent to a tipset that would be created by merging all tipsets of all events that this object
     * has ever observed. If you ask this tipset for the generation for a particular node, it will return the highest
     * generation of all events we have ever received from that node.
     */
    private Tipset latestGenerations;

    private final Roster roster;

    private EventWindow eventWindow;

    private final NodeId selfId;

    private final RateLimitedLogger ancientEventLogger;

    /**
     * Create a new tipset tracker. Uses the only ancient mode supported
     *
     * @param time        provides wall clock time
     * @param selfId      the id of this node
     * @param roster      the current roster
     */
    public TipsetTracker(@NonNull final Time time, @NonNull final NodeId selfId, @NonNull final Roster roster) {
        this.roster = Objects.requireNonNull(roster);
        this.selfId = Objects.requireNonNull(selfId);
        this.latestGenerations = new Tipset(roster);
        tipsets = new StandardSequenceMap<>(0, INITIAL_TIPSET_MAP_CAPACITY, true, EventDescriptorWrapper::birthRound);
        ancientEventLogger = new RateLimitedLogger(logger, time, Duration.ofMinutes(1));
        this.eventWindow = EventWindow.getGenesisEventWindow();
    }

    public void setEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EventWindow getEventWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Tipset addSelfEvent(@NonNull final EventDescriptorWrapper selfEventDesc, @NonNull final List<EventDescriptorWrapper> parents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Tipset addPeerEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void logIfNotSelfEvent(@NonNull final EventDescriptorWrapper descriptor) {
        if (!selfId.equals(descriptor.creator())) {
            logger.error(EXCEPTION.getMarker(), "Attempt to add peer event as self event to the TipsetTracker. Self Id: {}, Event Creator: {}", selfId.id(), descriptor.creator());
        }
    }

    private void logIfSelfEvent(@NonNull final EventDescriptorWrapper descriptor) {
        if (selfId.equals(descriptor.creator())) {
            logger.error(EXCEPTION.getMarker(), "Attempt to add self event as peer event to the TipsetTracker. Self Id: {}, Event Creator: {}", selfId.id(), descriptor.creator());
        }
    }

    @NonNull
    private List<Tipset> getParentTipsets(@NonNull final List<EventDescriptorWrapper> parents) {
        return parents.stream().map(tipsets::get).filter(Objects::nonNull).toList();
    }

    private void logIfAncient(@NonNull final EventDescriptorWrapper eventDescriptorWrapper) {
        if (eventWindow.isAncient(eventDescriptorWrapper)) {
            // Note: although we don't immediately return from this method, the tipsets.put()
            // will not update the data structure for an ancient event. We should never
            // enter this bock of code. This log is here as a canary to alert us if we somehow do.
            ancientEventLogger.error(EXCEPTION.getMarker(), "Rejecting ancient event from {} with threshold {}. Current event window is {}", eventDescriptorWrapper.creator(), eventDescriptorWrapper.eventDescriptor().birthRound(), eventWindow);
        }
    }

    @Nullable
    public Tipset getTipset(@NonNull final EventDescriptorWrapper eventDescriptorWrapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLatestSequenceNumberForNode(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
