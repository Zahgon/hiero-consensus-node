// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.node.NodeUtilities;
import org.hiero.consensus.roster.RosterEntryNotFoundException;

/**
 * A record representing a peer's network information.  If the certificate is not null, it must be encodable as a valid
 * X509Certificate.  It is assumed the calling code has already validated the certificate.
 *
 * @param nodeId             the ID of the peer
 * @param hostname           the hostname (or IP address) of the peer
 * @param port               the port on which peer is listening for incoming connections
 * @param signingCertificate the certificate used to validate the peer's TLS certificate
 */
public record PeerInfo(@NonNull NodeId nodeId, @NonNull String hostname, int port, @NonNull X509Certificate signingCertificate) {

    @NonNull
    public String nodeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static PeerInfo find(@NonNull Collection<PeerInfo> peers, @NonNull NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
