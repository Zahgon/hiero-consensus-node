// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.event.branching;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.swirlds.common.context.PlatformContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.utility.Threshold;
import org.hiero.consensus.concurrent.throttle.RateLimitedLogger;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterUtils;

/**
 * This class is responsible for logging and producing metrics when a branch is observed.
 */
public class DefaultBranchReporter implements BranchReporter {

    private static final Logger logger = LogManager.getLogger(DefaultBranchReporter.class);

    /**
     * Keep a rate limited logger per node. We want to log when we see a node branching, but shouldn't allow a single
     * node to spam the logs.
     */
    private final Map<NodeId, RateLimitedLogger> nodeLoggers = new HashMap<>();

    private final RateLimitedLogger excessiveBranchingLogger;

    /**
     * The current roster.
     */
    private final Roster currentRoster;

    /**
     * A map of RosterEntries.
     */
    private final Map<Long, RosterEntry> rosterMap;

    /**
     * The total weight of all RosterEntries.
     */
    private final long rosterTotalWeight;

    /**
     * The node IDs of the nodes in the network in sorted order, provides deterministic iteration order.
     */
    private final List<NodeId> nodes = new ArrayList<>();

    /**
     * The current event window.
     */
    private EventWindow currentEventWindow;

    /**
     * The most recent non-ancient branching event for each node (not present or null if there are none).
     */
    private final Map<NodeId, EventDescriptorWrapper> mostRecentBranchingEvents = new HashMap<>();

    /**
     * The total number of nodes that currently have a non-ancient branching event.
     */
    private int branchingCount;

    /**
     * The sum of the consensus weight for all nodes that currently have a non-ancient branching event.
     */
    private long branchingWeight;

    /**
     * Metrics for the branch detector.
     */
    private final BranchingMetrics metrics;

    /**
     * Constructor.
     *
     * @param platformContext the platform context
     * @param currentRoster   the current roster
     */
    public DefaultBranchReporter(@NonNull final PlatformContext platformContext, @NonNull final Roster currentRoster) {
        this.currentRoster = Objects.requireNonNull(currentRoster);
        this.rosterMap = RosterUtils.toMap(currentRoster);
        this.rosterTotalWeight = RosterUtils.computeTotalWeight(currentRoster);
        // The stream MUST be sequential to modify external collections in forEach().
        currentRoster.rosterEntries().stream().map(re -> NodeId.of(re.nodeId())).forEach(nodeId -> {
            nodes.add(nodeId);
            nodeLoggers.put(nodeId, new RateLimitedLogger(logger, platformContext.getTime(), Duration.ofMinutes(10)));
        });
        excessiveBranchingLogger = new RateLimitedLogger(logger, platformContext.getTime(), Duration.ofMinutes(10));
        Collections.sort(nodes);
        metrics = new BranchingMetrics(platformContext);
    }

    @Override
    public void reportBranch(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
