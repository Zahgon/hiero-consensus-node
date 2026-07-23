// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.shadowgraph;

import org.hiero.consensus.model.node.NodeId;

/**
 * Information about a successful sync that just occurred
 */
public class SyncResult {

    private final NodeId otherId;

    private final int eventsRead;

    private final int eventsWritten;

    /**
     * @param otherId
     * 		the ID of the node we synced with
     * @param eventsRead
     * 		the number of events read during the sync
     * @param eventsWritten
     * 		the number of events written during the sync
     */
    public SyncResult(final NodeId otherId, final int eventsRead, final int eventsWritten) {
        this.otherId = otherId;
        this.eventsRead = eventsRead;
        this.eventsWritten = eventsWritten;
    }

    public NodeId getOtherId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEventsRead() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEventsWritten() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
