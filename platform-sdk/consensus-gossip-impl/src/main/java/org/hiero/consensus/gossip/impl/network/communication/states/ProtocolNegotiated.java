// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication.states;

import java.io.IOException;
import org.hiero.consensus.gossip.impl.network.Connection;
import org.hiero.consensus.gossip.impl.network.NetworkProtocolException;
import org.hiero.consensus.gossip.impl.network.communication.NegotiationException;
import org.hiero.consensus.gossip.impl.network.protocol.PeerProtocol;

/**
 * Runs a protocol previously negotiated
 */
public class ProtocolNegotiated extends NegotiationStateWithDescription {

    private final Connection connection;

    private PeerProtocol peerProtocol;

    /**
     * @param connection
     * 		the connection to run the protocol on
     */
    public ProtocolNegotiated(final Connection connection) {
        this.connection = connection;
    }

    public NegotiationState runProtocol(final PeerProtocol peerProtocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NegotiationState transition() throws NegotiationException, NetworkProtocolException, IOException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
