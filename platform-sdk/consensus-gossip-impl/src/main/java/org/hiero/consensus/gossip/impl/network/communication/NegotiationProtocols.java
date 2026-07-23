// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication;

import java.util.List;
import org.hiero.consensus.gossip.impl.network.protocol.PeerProtocol;

/**
 * Manages protocols during a protocol negotiation
 */
public class NegotiationProtocols {

    private final PeerProtocol[] allPeerProtocols;

    /**
     * the protocol initiated, if any
     */
    private PeerProtocol initiatedPeerProtocol = null;

    /**
     * @param peerProtocols
     * 		a list of protocols to negotiate in order of priority
     */
    public NegotiationProtocols(final List<PeerProtocol> peerProtocols) {
        if (peerProtocols == null || peerProtocols.isEmpty() || peerProtocols.size() > NegotiatorBytes.MAX_NUMBER_OF_PROTOCOLS) {
            throw new IllegalArgumentException("the list of protocols supplied should be: non-null, non-empty and have a size lower than " + NegotiatorBytes.MAX_NUMBER_OF_PROTOCOLS);
        }
        this.allPeerProtocols = peerProtocols.toArray(new PeerProtocol[0]);
    }

    public PeerProtocol getProtocol(final int id) throws NegotiationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PeerProtocol initiateAccepted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initiateFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void negotiationExceptionOccurred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PeerProtocol getInitiatedProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte initiateProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void throwIfNoneInitiated() {
        if (initiatedPeerProtocol == null) {
            throw new IllegalStateException("no protocol initiated");
        }
    }
}
