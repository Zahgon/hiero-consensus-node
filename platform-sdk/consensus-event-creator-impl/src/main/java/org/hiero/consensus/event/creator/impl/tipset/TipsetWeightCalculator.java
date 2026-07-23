// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.tipset;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static org.hiero.base.utility.Threshold.SUPER_MAJORITY;
import static org.hiero.consensus.event.creator.impl.tipset.TipsetAdvancementWeight.ZERO_ADVANCEMENT_WEIGHT;
import com.hedera.hapi.node.state.roster.Roster;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.concurrent.throttle.RateLimitedLogger;
import org.hiero.consensus.event.creator.config.EventCreationConfig;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterUtils;

/**
 * Calculates tipset advancement weights for events created by a node.
 */
public class TipsetWeightCalculator {

    private static final Logger logger = LogManager.getLogger(TipsetWeightCalculator.class);

    /**
     * The node ID that is being tracked by this object.
     */
    private final NodeId selfId;

    /**
     * Builds tipsets for each event. Is maintained outside this object.
     */
    private final TipsetTracker tipsetTracker;

    /**
     * Tracks non-ancient events without children.
     */
    private final ChildlessEventTracker childlessEventTracker;

    /**
     * The current tipset snapshot. This is updated to the latest self event's tipset whenever the weighted advancement
     * between the current snapshot and the new event's tipset exceeds the threshold of 2/3 consensus weight minus the
     * self weight.
     */
    private Tipset snapshot;

    /**
     * The N most recent snapshots.
     */
    private final Deque<Tipset> snapshotHistory = new LinkedList<>();

    /**
     * The number of snapshots to keep in {@link #snapshotHistory}.
     */
    private final int maxSnapshotHistorySize;

    /**
     * The total weight of all nodes.
     */
    private final long totalWeight;

    /**
     * The weight of the node tracked by this object.
     */
    private final long selfWeight;

    /**
     * The maximum possible advancement weight for an event.
     */
    private final long maximumPossibleAdvancementWeight;

    /**
     * The previous tipset advancement weight.
     */
    private TipsetAdvancementWeight previousAdvancementWeight = ZERO_ADVANCEMENT_WEIGHT;

    /**
     * The tipset of the latest self event, or the starting snapshot if there has not yet been a self event.
     */
    private Tipset latestSelfEventTipset;

    private final Roster roster;

    private final RateLimitedLogger ancientParentLogger;

    private final RateLimitedLogger allParentsAreAncientLogger;

    /**
     * Create a new tipset weight calculator.
     *
     * @param configuration         the configuration for the weight calculator
     * @param time                  the time source for the weight calculator
     * @param roster                the current roster
     * @param selfId                the ID of the node tracked by this object
     * @param tipsetTracker         builds tipsets for individual events
     * @param childlessEventTracker tracks non-ancient events without children
     */
    public TipsetWeightCalculator(@NonNull final Configuration configuration, @NonNull final Time time, @NonNull final Roster roster, @NonNull final NodeId selfId, @NonNull final TipsetTracker tipsetTracker, @NonNull final ChildlessEventTracker childlessEventTracker) {
        this.selfId = Objects.requireNonNull(selfId);
        this.tipsetTracker = Objects.requireNonNull(tipsetTracker);
        this.childlessEventTracker = Objects.requireNonNull(childlessEventTracker);
        this.roster = Objects.requireNonNull(roster);
        totalWeight = RosterUtils.computeTotalWeight(roster);
        selfWeight = RosterUtils.getRosterEntry(roster, selfId.id()).weight();
        maximumPossibleAdvancementWeight = totalWeight - selfWeight;
        maxSnapshotHistorySize = configuration.getConfigData(EventCreationConfig.class).tipsetSnapshotHistorySize();
        snapshot = new Tipset(roster);
        latestSelfEventTipset = snapshot;
        snapshotHistory.add(snapshot);
        ancientParentLogger = new RateLimitedLogger(logger, time, Duration.ofMinutes(1));
        allParentsAreAncientLogger = new RateLimitedLogger(logger, time, Duration.ofMinutes(1));
    }

    public long getMaximumPossibleAdvancementWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Tipset getSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TipsetAdvancementWeight addEventAndGetAdvancementWeight(@NonNull final EventDescriptorWrapper event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TipsetAdvancementWeight getTheoreticalAdvancementWeight(@NonNull final List<EventDescriptorWrapper> parents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxSelfishnessScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSelfishnessScoreForNode(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
