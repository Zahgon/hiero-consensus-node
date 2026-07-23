// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.legacy.payload;

/**
 * A message that gets logged when a node receives a signature for a state that is invalid.
 */
public class IssPayload extends AbstractLogPayload {

    private long round;

    private String selfHash;

    private String consensusHash;

    private boolean catastrophic;

    public IssPayload() {
    }

    /**
     * Create a new payload for an ISS.
     *
     * @param message
     * 		the human-readable message
     * @param round
     * 		the round for which the ISS was received
     * @param selfHash
     * 		a string representation of the hash computed by this node
     * @param consensusHash
     * 		a string representation of the hash computed by the network, or an empty
     * 		string if there was no consensus hash
     * @param catastrophic
     * 		if this was a catastrophic ISS
     */
    public IssPayload(final String message, final long round, final String selfHash, final String consensusHash, final boolean catastrophic) {
        super(message);
        this.round = round;
        this.selfHash = selfHash;
        this.consensusHash = consensusHash;
        this.catastrophic = catastrophic;
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRound(long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelfHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelfHash(final String selfHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConsensusHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensusHash(final String consensusHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCatastrophic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCatastrophic(final boolean catastrophic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
