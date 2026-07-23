// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

/**
 * This payload is logged when an ISS that previously existed is resolved.
 */
public class IssResolvedPayload extends AbstractLogPayload {

    private long round;

    private long nodeId;

    private long otherId;

    /**
     * Create a new payload for a resolved ISS.
     *
     * @param message
     * 		the human-readable message
     * @param round
     * 		the round when the ISS was resolved
     * @param nodeId
     * 		this node
     * @param otherId
     * 		the node that is no longer in an ISS state
     */
    public IssResolvedPayload(final String message, final long round, final long nodeId, final long otherId) {
        super(message);
        this.round = round;
        this.nodeId = nodeId;
        this.otherId = otherId;
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRound(long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeId(long nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getOtherId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOtherId(long otherId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
