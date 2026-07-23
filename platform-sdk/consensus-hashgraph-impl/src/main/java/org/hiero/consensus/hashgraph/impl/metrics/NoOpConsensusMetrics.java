// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.metrics;

import org.hiero.consensus.hashgraph.impl.EventImpl;

public class NoOpConsensusMetrics implements ConsensusMetrics {

    @Override
    public void addedEvent(final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void coinRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void lastFamousInRound(final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void consensusReachedOnRound(final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void consensusReached(final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dotProductTime(final long nanoTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void judgeWeights(long weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void witnessesStronglySeen(final int numSeen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void roundIncrementedByStronglySeen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
