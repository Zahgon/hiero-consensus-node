// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.protocol;

import org.hiero.consensus.gossip.impl.network.Connection;

/**
 * A network protocol that run over a provided connection. The decision to run the protocol is made outside it, it can
 * only communicate its willingness to run through the provided interface. An instance of this class must be created per
 * peer.
 */
public interface PeerProtocol extends ProtocolRunnable {

    /**
     * Used to ask the protocol if we should initiate it. If this method returns true, one of two things will always
     * subsequently happen:
     * <ul>
     *     <li>The initiate will be successful and {@link #runProtocol(Connection)} will be called</li>
     *     <li>The initiate will fail and {@link #initiateFailed()} will be called</li>
     * </ul>
     *
     * @return true iff we should we try and initiate this protocol with our peer
     */
    boolean shouldInitiate();

    default void initiateFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Our peer initiated this protocol, should we accept? If this method returns true, one of two things will always
     * subsequently happen:
     *
     * <ul>
     *     <li>The initiate will be successful and {@link #runProtocol(Connection)} will be called</li>
     *     <li>The initiate will fail and {@link #acceptFailed()} ()} will be called</li>
     * </ul>
     *
     * @return true if we should accept, false if we should reject
     */
    boolean shouldAccept();

    default void acceptFailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>
     * If both sides initiated this protocol simultaneously, should we proceed with running the protocol?
     * </p>
     * <p>
     * IMPORTANT: the value returned should remain consistent for a protocol, it should never change depending on the
     * state of the instance.
     * </p>
     *
     * @return true if we should run, false otherwise
     */
    boolean acceptOnSimultaneousInitiate();

    default String getProtocolName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
