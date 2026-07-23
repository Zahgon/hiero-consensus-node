// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.uptime;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.model.event.ConsensusEvent;
import org.hiero.consensus.model.node.NodeId;

/**
 * Uptime data about nodes in the address book.
 */
public class UptimeData {

    /**
     * The round reported if no events have been observed.
     */
    public static final long NO_ROUND = -1;

    private static final Logger logger = LogManager.getLogger(UptimeData.class);

    private final SortedMap<NodeId, NodeUptimeData> data = new TreeMap<>();

    @Nullable
    public Instant getLastEventTime(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLastEventRound(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getLastJudgeTime(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLastJudgeRound(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<NodeId> getTrackedNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordLastEvent(@NonNull final ConsensusEvent event, final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordLastJudge(@NonNull final ConsensusEvent event, final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNode(@NonNull final NodeId node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeNode(@NonNull final NodeId node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
