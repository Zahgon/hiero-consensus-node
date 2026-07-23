// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.shadowgraph;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.hiero.consensus.gossip.impl.gossip.rpc.SyncData;

/**
 * Internal state class for {@link RpcPeerHandler}, extracted to separate object for having clarity what is a
 * sync-specific mutable state.
 * Shouldn't be really used by any other parties, it is very specific to current RpcPeerHandler implementation.
 */
class RpcPeerState {

    /**
     * Events they for sure have based on the tips they have sent, to be merged with known tips they respond for our
     * tipset
     */
    final Set<ShadowEvent> eventsTheyHave = new HashSet<>();

    /**
     * Event window we have reserved during start of sync process with the peer
     */
    ReservedEventWindow shadowWindow;

    /**
     * Sync data we have sent to the peer
     */
    SyncData mySyncData;

    /**
     * Sync data we have received from the peer
     */
    SyncData remoteSyncData;

    /**
     * List of tips we have sent to the peer
     */
    List<ShadowEvent> myTips;

    /**
     * Has the peer node reported it is falling behind
     */
    boolean peerIsBehind;

    /**
     * The time at which the last sync finished
     */
    Instant lastSyncFinishedTime = Instant.MIN;

    /**
     * The peer is still sending us events, so we shouldn't bother it with another sync request
     */
    boolean peerStillSendingEvents = false;

    public void clear(@NonNull final Instant lastSyncTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void syncInitiated(final SyncData syncMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
