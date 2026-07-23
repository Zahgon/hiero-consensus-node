// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication.states;

import java.io.IOException;
import java.io.OutputStream;
import org.hiero.consensus.gossip.impl.network.NetworkProtocolException;
import org.hiero.consensus.gossip.impl.network.communication.NegotiationException;
import org.hiero.consensus.gossip.impl.network.communication.NegotiationProtocols;
import org.hiero.consensus.gossip.impl.network.communication.NegotiatorBytes;
import org.hiero.consensus.gossip.impl.network.protocol.PeerProtocol;

/**
 * Responds to a protocol initiation by the peer
 */
public class ReceivedInitiate extends NegotiationStateWithDescription {

    private final NegotiationProtocols protocols;

    private final OutputStream byteOutput;

    private final ProtocolNegotiated stateNegotiated;

    private final NegotiationState sleep;

    private int protocolInitiated = NegotiatorBytes.UNINITIALIZED;

    /**
     * @param protocols
     * 		protocols being negotiated
     * @param byteOutput
     * 		the stream to write to
     * @param stateNegotiated
     * 		the state to transition to if a protocol gets negotiated
     * @param sleep
     * 		the sleep state to transition to if the negotiation fails
     */
    public ReceivedInitiate(final NegotiationProtocols protocols, final OutputStream byteOutput, final ProtocolNegotiated stateNegotiated, final NegotiationState sleep) {
        this.protocols = protocols;
        this.byteOutput = byteOutput;
        this.stateNegotiated = stateNegotiated;
        this.sleep = sleep;
    }

    public NegotiationState receivedInitiate(final int protocolId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NegotiationState transition() throws NegotiationException, NetworkProtocolException, InterruptedException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
