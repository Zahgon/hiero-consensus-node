// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import static com.swirlds.logging.legacy.LogMarker.CONSENSUS_VOTING;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.IntReference;
import org.hiero.base.utility.ArrayUtils;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.EventConstants;
import org.hiero.consensus.model.event.NonDeterministicGeneration;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;
import org.hiero.consensus.model.node.NodeId;

/**
 * A round whose witnesses are currently having their fame voted on in elections. This class tracks the witnesses and
 * their decided status.
 */
public class RoundElections {

    private static final Logger logger = LogManager.getLogger(RoundElections.class);

    /**
     * the round number of witnesses we are voting on
     */
    private long round = ConsensusConstants.ROUND_FIRST;

    /**
     * number of known witnesses in this round with unknown fame
     */
    private final IntReference numUnknownFame = new IntReference(0);

    /**
     * these witnesses are the first event in this round by each member (if a member branches, it could have multiple
     * witnesses in a single round)
     */
    private final List<CandidateWitness> elections = new ArrayList<>();

    /**
     * The minimum non-deterministic generation of all the judges. Only set once the judges are found.
     */
    private long minNGen = NonDeterministicGeneration.GENERATION_UNDEFINED;

    /**
     * the minimum birth round of all the judges, this is only set once the judges are found
     */
    private long minBirthRound = EventConstants.BIRTH_ROUND_UNDEFINED;

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRound(final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addWitness(@NonNull final EventImpl witness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numElections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Iterator<CandidateWitness> undecidedWitnesses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDecided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMinNGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the minimum birth round of all the judges(unique famous witnesses) in this round
     */
    private long getMinBirthRound() {
        if (minBirthRound == EventConstants.BIRTH_ROUND_UNDEFINED) {
            throw new IllegalStateException("Cannot provide the minimum birth round until all judges are found");
        }
        return minBirthRound;
    }

    @NonNull
    public MinimumJudgeInfo createMinimumJudgeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventImpl> findAllJudges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a creator has more than one famous witnesses in a round (because he forked), pick which one will be the
     * judge.
     *
     * @param e1 famous witness 1
     * @param e2 famous witness 2
     * @return the witness which should be the judge
     */
    @NonNull
    private static EventImpl uniqueFamous(@NonNull final EventImpl e1, @Nullable final EventImpl e2) {
        if (e2 == null) {
            return e1;
        }
        // if this creator forked, then the judge is the "unique" famous witness, which is the one
        // with minimum hash
        // (where "minimum" is the lexicographically-least signed byte array)
        if (ArrayUtils.arrayCompare(e1.getBaseHash().getBytes(), e2.getBaseHash().getBytes()) < 0) {
            return e1;
        }
        return e2;
    }

    public void startNextElection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
