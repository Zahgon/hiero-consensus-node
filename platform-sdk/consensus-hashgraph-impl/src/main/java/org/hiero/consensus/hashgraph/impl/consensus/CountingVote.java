// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

/**
 * The outcome of the counting vote in consensus. Since there are only 4 outcomes, there is no need
 * to instantiate a new object every time, so less work for the garbage collector.
 */
public enum CountingVote {

    YES_MAJORITY(true, true), YES_MINORITY(true, false), NO_MAJORITY(false, true), NO_MINORITY(false, false);

    private final boolean vote;

    private final boolean supermajority;

    CountingVote(final boolean vote, final boolean supermajority) {
        this.vote = vote;
        this.supermajority = supermajority;
    }

    public static CountingVote get(final boolean vote, final boolean supermajority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getVote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSupermajority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
