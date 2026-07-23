// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import static com.swirlds.logging.legacy.LogMarker.CONSENSUS_VOTING;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.IntReference;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * A wrapper for a witness which holds additional metadata while an election to decide its fame is ongoing
 */
public final class CandidateWitness {

    private static final Logger logger = LogManager.getLogger(CandidateWitness.class);

    private final EventImpl witness;

    private final IntReference numUnknownFame;

    private final int electionIndex;

    private boolean decided;

    private boolean famous;

    /**
     * @param witness        the witness being voted on
     * @param numUnknownFame a counter that tracks how many witness in same round created as this witness still don't
     *                       have their fame decided
     * @param electionIndex  the index of the witness in the current election
     */
    public CandidateWitness(@NonNull final EventImpl witness, @NonNull final IntReference numUnknownFame, final int electionIndex) {
        this.witness = Objects.requireNonNull(witness);
        this.numUnknownFame = Objects.requireNonNull(numUnknownFame);
        this.electionIndex = electionIndex;
        this.decided = false;
        this.famous = false;
    }

    @NonNull
    public EventImpl getWitness() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getElectionIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDecided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotDecided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFamous() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fameDecided(final boolean isFamous) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
