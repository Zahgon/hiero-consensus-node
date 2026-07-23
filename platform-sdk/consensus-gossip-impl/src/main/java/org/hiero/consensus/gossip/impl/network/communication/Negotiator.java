// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication;

import com.swirlds.logging.legacy.LogMarker;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.consensus.gossip.impl.network.Connection;
import org.hiero.consensus.gossip.impl.network.NetworkProtocolException;
import org.hiero.consensus.gossip.impl.network.communication.states.InitialState;
import org.hiero.consensus.gossip.impl.network.communication.states.NegotiationState;
import org.hiero.consensus.gossip.impl.network.communication.states.ProtocolNegotiated;
import org.hiero.consensus.gossip.impl.network.communication.states.ReceivedInitiate;
import org.hiero.consensus.gossip.impl.network.communication.states.SentInitiate;
import org.hiero.consensus.gossip.impl.network.communication.states.SentKeepalive;
import org.hiero.consensus.gossip.impl.network.communication.states.Sleep;
import org.hiero.consensus.gossip.impl.network.communication.states.WaitForAcceptReject;

/**
 * A state machine responsible for negotiating the protocol to run over the provided connection
 */
public class Negotiator {

    private static final Logger logger = LogManager.getLogger(Negotiator.class);

    private final NegotiationProtocols protocols;

    private final NegotiationState initialState;

    private final ProtocolNegotiated protocolNegotiated;

    private final Sleep sleep;

    private boolean errorState;

    private final String negotiatorName;

    /**
     * @param protocols
     * 		all possible protocols that could run over this connection
     * @param connection
     * 		the connection to negotiate and run the protocol on
     * @param sleepMs
     * 		the number of milliseconds to sleep if a negotiation fails
     */
    public Negotiator(final NegotiationProtocols protocols, final Connection connection, final int sleepMs) {
        this.protocols = protocols;
        protocolNegotiated = new ProtocolNegotiated(connection);
        sleep = new Sleep(sleepMs);
        final InputStream in = connection.getDis();
        final OutputStream out = connection.getDos();
        final ReceivedInitiate receivedInitiate = new ReceivedInitiate(protocols, out, protocolNegotiated, sleep);
        final WaitForAcceptReject waitForAcceptReject = new WaitForAcceptReject(protocols, in, protocolNegotiated, sleep);
        final SentInitiate sentInitiate = new SentInitiate(protocols, in, protocolNegotiated, receivedInitiate, waitForAcceptReject, sleep);
        final SentKeepalive sentKeepalive = new SentKeepalive(in, sleep, receivedInitiate);
        this.initialState = new InitialState(protocols, out, sentKeepalive, sentInitiate);
        this.errorState = false;
        this.negotiatorName = connection.getDescription();
    }

    public void execute() throws InterruptedException, NegotiationException, NetworkProtocolException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
