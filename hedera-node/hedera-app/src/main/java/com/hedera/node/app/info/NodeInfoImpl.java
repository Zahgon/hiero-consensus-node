// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.info;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.state.addressbook.Node;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.node.app.spi.info.NodeInfo;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;

public record NodeInfoImpl(long nodeId, @NonNull AccountID accountId, long weight, List<ServiceEndpoint> gossipEndpoints, @Nullable Bytes sigCertBytes, @NonNull List<ServiceEndpoint> hapiEndpoints, boolean declineReward, @Nullable Bytes grpcCertHash) implements NodeInfo {

    @NonNull
    public static NodeInfo fromRosterWithCurrentMetadata(@NonNull final RosterEntry rosterEntry, @NonNull final Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static NodeInfo fromRosterEntry(@NonNull final RosterEntry rosterEntry, @NonNull final AccountID nodeAccountID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
