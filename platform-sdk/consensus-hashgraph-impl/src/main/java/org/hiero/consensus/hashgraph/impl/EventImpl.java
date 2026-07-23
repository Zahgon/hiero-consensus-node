// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.hiero.base.Clearable;
import org.hiero.consensus.hashgraph.impl.consensus.CandidateWitness;
import org.hiero.consensus.hashgraph.impl.consensus.DeGen;
import org.hiero.consensus.hashgraph.impl.consensus.LocalConsensusGeneration;
import org.hiero.consensus.hashgraph.impl.metrics.Sequencer;
import org.hiero.consensus.model.event.EventDescriptorWrapper;
import org.hiero.consensus.model.event.LinkedEvent;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;
import org.hiero.consensus.model.node.NodeId;

/**
 * An internal platform event. This class that stores temporary data that is used while calculating consensus inside the
 * platform. This data is not relevant after consensus has been calculated.
 */
public class EventImpl extends LinkedEvent<EventImpl> implements Clearable {

    /**
     * the round number in which this event reached a consensus order
     */
    private long roundReceived = ConsensusConstants.ROUND_UNDEFINED;

    /**
     * is this a witness? (is round > selfParent's round, or there is no self parent?)
     */
    private boolean isWitness;

    /**
     * has this witness decided as famous?
     */
    private boolean isFamous;

    /**
     * is this both a witness and the fame election is over?
     */
    private boolean isFameDecided;

    /**
     * is this event a judge?
     */
    private boolean isJudge;

    /**
     * is this part of the consensus order yet?
     */
    private boolean isConsensus;

    /**
     * a field used to store consensus time while it is still not finalized. depending on the phase of consensus
     * calculation, this field may or may not store the final consensus time.
     */
    private Instant preliminaryConsensusTimestamp;

    /**
     * lastSee[m] is the last ancestor created by m (memoizes function from Swirlds-TR-2020-01)
     */
    private EventImpl[] lastSee;

    /**
     * stronglySeeP[m] is strongly-seen witness in parent round by m (memoizes function from Swirlds-TR-2020-01)
     */
    private EventImpl[] stronglySeeP;

    /**
     * The first witness that's a self-ancestor in the self round (memoizes function from Swirlds-TR-2020-01)
     */
    private EventImpl firstSelfWitnessS;

    /**
     * the first witness that's an ancestor in the self round (memoizes function from Swirlds-TR-2020-01)
     */
    private EventImpl firstWitnessS;

    /**
     * temporarily used during any graph algorithm that needs to mark vertices (events) already visited
     */
    private int mark;

    /**
     * the time at which each unique famous witness in the received round first received this event
     */
    private List<Instant> recTimes;

    /**
     * the created round of this event (max of parents', plus either 0 or 1. 1 if no parents. 0 if neg infinity)
     */
    private long roundCreated = ConsensusConstants.ROUND_UNDEFINED;

    /**
     * an array that holds votes for witness elections. the index for each vote matches the index of the witness in the
     * current election
     */
    private boolean[] votes;

    /**
     * Local consensus generation, for more info, see {@link LocalConsensusGeneration}
     */
    private int cGen = LocalConsensusGeneration.GENERATION_UNDEFINED;

    /**
     * The deterministic generation, see {@link DeGen}
     */
    private int deGen = 0;

    /**
     * A unique sequence number determining the order in which this event was processed
     */
    private long consensusSequence = Sequencer.NO_SEQUENCE;

    /**
     * Constructor
     *
     * @param platformEvent the event we are wrapping
     * @param allParents    pointers to all parent events
     */
    public EventImpl(@NonNull final PlatformEvent platformEvent, @NonNull final List<EventImpl> allParents) {
        super(platformEvent, allParents);
        // ConsensusImpl.currMark starts at 1 and counts up, so all events initially count as
        // unmarked
        this.mark = ConsensusConstants.EVENT_UNMARKED;
    }

    //
    // Getters and setters
    //
    @NonNull
    public PlatformEvent getBaseEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRoundReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRoundReceived(final long roundReceived) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWitness() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWitness(final boolean witness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFamous() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFamous(final boolean famous) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFameDecided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFameDecided(final boolean fameDecided) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJudge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJudgeTrue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConsensus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensus(final boolean consensus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Instant getPreliminaryConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPreliminaryConsensusTimestamp(@Nullable final Instant preliminaryConsensusTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventImpl getLastSee(final int m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastSee(final int m, @Nullable final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initLastSee(final int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int sizeLastSee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventImpl getStronglySeeP(final int m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EventImpl[] getStronglySeeP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStronglySeeP(final int m, @Nullable final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initStronglySeeP(final int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int sizeStronglySeeP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventImpl getFirstSelfWitnessS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstSelfWitnessS(@Nullable final EventImpl firstSelfWitnessS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public EventImpl getFirstWitnessS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstWitnessS(@Nullable final EventImpl firstWitnessS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMark(final int mark) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Instant> getRecTimes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRecTimes(@Nullable final List<Instant> recTimes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRoundCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRoundCreated(final long roundCreated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initVoting(final int numWitnesses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getVote(@NonNull final CandidateWitness witness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getVote(final int electionIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getVotesSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVote(@NonNull final CandidateWitness witness, final boolean vote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Clear methods
    //
    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void clearJudgeFlags() {
        setWitness(false);
        setFamous(false);
        setFameDecided(false);
        isJudge = false;
    }

    private void clearNonJudgeMetadata() {
        initLastSee(0);
        initStronglySeeP(0);
        setFirstSelfWitnessS(null);
        setFirstWitnessS(null);
        setRecTimes(null);
    }

    //
    // Convenience methods for data inside platform event
    //
    public boolean hasSelfParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getTimeCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSequenceNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getBirthRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public NodeId getCreatorId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCGen(final int cGen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDeGen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeGen(final int deGen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getConsensusSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensusSequence(final long consensusSequence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Overrides
    //
    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String shortString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
