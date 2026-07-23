// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.rpc;

import com.hedera.hapi.platform.message.GossipEventWindow;
import com.hedera.hapi.platform.message.GossipSyncData;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.stream.Collectors;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * Wrapper class for representing combination of event window and tip hashes used in the rpc sync protocol
 * @param eventWindow event window we see
 * @param tipHashes tips of our hashgraph
 * @param dontReceiveEvents we don't want to be sent any events from the peer due to the health of the system
 */
public record SyncData(EventWindow eventWindow, List<Hash> tipHashes, boolean dontReceiveEvents) {

    public static SyncData fromProtobuf(@NonNull final GossipSyncData syncData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GossipSyncData toProtobuf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
