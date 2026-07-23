// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

/**
 * This payload is logged when a node begins a reconnect operation.
 */
public class ReconnectStartPayload extends AbstractLogPayload {

    private boolean receiving;

    private long nodeId;

    private long otherNodeId;

    private long round;

    public ReconnectStartPayload() {
    }

    /**
     * @param message
     * 		a human readable message
     * @param receiving
     * 		if true then this node is the receiver, i.e. it is the one attempting to reconnect.
     * 		If false then this node is the sender and is helping another node to reconnect.
     * @param nodeId
     * 		this node's ID
     * @param otherNodeId
     * 		the other node's ID
     * @param round
     * 		the latest signed round known by this node
     */
    public ReconnectStartPayload(final String message, final boolean receiving, final long nodeId, final long otherNodeId, final long round) {
        super(message);
        this.receiving = receiving;
        this.nodeId = nodeId;
        this.otherNodeId = otherNodeId;
        this.round = round;
    }

    public boolean isReceiving() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReceiving(boolean receiving) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeId(int nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getOtherNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOtherNodeId(int otherNodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRound(long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
