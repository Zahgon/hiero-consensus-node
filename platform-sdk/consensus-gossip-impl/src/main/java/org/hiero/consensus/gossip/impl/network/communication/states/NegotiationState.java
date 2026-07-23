// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication.states;

import java.io.IOException;
import org.hiero.consensus.gossip.impl.network.NetworkProtocolException;
import org.hiero.consensus.gossip.impl.network.communication.NegotiationException;

/**
 * Represents a single state in a negotiation state machine
 */
@FunctionalInterface
public interface NegotiationState {

    /**
     * Transitions to the next negotiation state
     *
     * @return the next state, or null if the negotiation ended
     * @throws NegotiationException
     * 		if an issue occurs during negotiation
     * @throws NetworkProtocolException
     * 		if a protocol is negotiated and issue occurs while running it
     * @throws InterruptedException
     * 		if the thread running this is interrupted
     * @throws IOException
     * 		if an IO error occurs with the connection used
     */
    NegotiationState transition() throws NegotiationException, NetworkProtocolException, InterruptedException, IOException;

    default String getLastTransitionDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
