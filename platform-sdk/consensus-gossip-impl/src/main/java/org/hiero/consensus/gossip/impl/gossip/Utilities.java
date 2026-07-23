// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip;

import static org.hiero.consensus.crypto.KeyCertPurpose.SIGNING;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.hiero.base.crypto.CryptoConstants;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.consensus.gossip.impl.network.PeerInfo;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterUtils;

/**
 * General purpose utilities related to the gossip protocol and peer information.
 */
public class Utilities {

    private Utilities() {
    }

    @NonNull
    public static List<PeerInfo> createPeerInfoList(@NonNull final Roster roster, @NonNull final NodeId selfId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static PeerInfo toPeerInfo(@NonNull final RosterEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static KeyStore createPublicKeyStore(@NonNull final Collection<PeerInfo> peers) throws KeyStoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
