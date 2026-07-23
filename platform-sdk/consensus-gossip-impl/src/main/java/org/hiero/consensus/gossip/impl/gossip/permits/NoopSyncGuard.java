// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.permits;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import org.hiero.consensus.gossip.impl.network.PeerInfo;
import org.hiero.consensus.model.node.NodeId;

/**
 * Empty implementation of fair sync selector, allowing every acquired and not depending on matching number of acquires
 * and releases.
 */
public class NoopSyncGuard implements SyncGuard {

    @Override
    public boolean isSyncAllowed(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onForcedSync(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSyncCompleted(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addRemovePeers(@NonNull final List<PeerInfo> added, @NonNull final List<PeerInfo> removed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
