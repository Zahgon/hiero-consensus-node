// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network.communication.states;

/**
 * An abstract {@link NegotiationState} that stores a variable with the latest transition description
 */
public abstract class NegotiationStateWithDescription implements NegotiationState {

    private String description = "NO TRANSITION";

    public void setDescription(final String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getLastTransitionDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
