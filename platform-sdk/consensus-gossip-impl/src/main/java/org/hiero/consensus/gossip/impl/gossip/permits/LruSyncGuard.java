// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.permits;

import static com.swirlds.logging.legacy.LogMarker.SYNC_INFO;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.gossip.impl.network.PeerInfo;
import org.hiero.consensus.model.node.NodeId;

/**
 * Fair sync selector based on the least recently used mechanic. It will reject acquires for node ids which are not in
 * the set of <i>maxConcurrentSyncs</i> least recently used ids. It has additional setting to bootstrap the selector -
 * unless at least <i>minimalRoundRobinSize</i> syncs against different node ids were done, it will reject any already
 * used peers.
 * <br>
 * Suggestion is to set minimalRoundRobinSize to not more than 1/3 of the connected nodes.
 */
public class LruSyncGuard implements SyncGuard {

    private static final Logger logger = LogManager.getLogger(LruSyncGuard.class);

    private final int maxConcurrentSyncs;

    private final int minimalRoundRobinSize;

    /**
     * History of recent synchronizations; latest synchronizations are at the end of the list, so index 0 is oldest
     * synchronization
     */
    private final List<NodeId> recentSyncs = new ArrayList<>();

    /**
     * Synchronizations which are currently in progress
     */
    private final Set<NodeId> syncsInProgress = new HashSet<>();

    /**
     * Constructs new LruFairSyncSelector
     *
     * @param maxConcurrentSyncs    maximum number of concurrent synchronizations, after that limit tryAcquire will
     *                              fail
     * @param minimalRoundRobinSize minimum amount of finished synchronizations before nodeId reuse is considered
     */
    public LruSyncGuard(final int maxConcurrentSyncs, final int minimalRoundRobinSize) {
        this.maxConcurrentSyncs = maxConcurrentSyncs;
        this.minimalRoundRobinSize = minimalRoundRobinSize;
    }

    @Override
    public synchronized boolean isSyncAllowed(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void onForcedSync(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkNotInProgress(final NodeId nodeId) {
        if (syncsInProgress.contains(nodeId)) {
            logger.error(SYNC_INFO.getMarker(), "Node " + nodeId + " already has a sync selector permit.");
            throw new IllegalStateException("Node " + nodeId + " already has a sync selector permit.");
        }
    }

    @Override
    public synchronized void onSyncCompleted(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void addRemovePeers(@NonNull final List<PeerInfo> added, @NonNull final List<PeerInfo> removed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
