// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import com.swirlds.logging.legacy.LogMarker;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.LongStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.structures.SequentialRingBuffer;
import org.hiero.consensus.hashgraph.config.ConsensusConfig;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.EventConstants;
import org.hiero.consensus.model.event.NonDeterministicGeneration;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;
import org.hiero.consensus.roster.RosterUtils;
import org.hiero.consensus.round.RoundCalculationUtils;

/**
 * Stores all hashgraph round information in a single place.
 *
 * <p>It keeps track of what rounds are stored and creates elections when needed.
 */
public class ConsensusRounds {

    private static final Logger logger = LogManager.getLogger(ConsensusRounds.class);

    /**
     * consensus configuration
     */
    private final ConsensusConfig config;

    /**
     * stores the minimum judge ancient identifier for all decided and non-expired rounds
     */
    private final SequentialRingBuffer<MinimumJudgeInfo> minimumJudgeStorage;

    /**
     * a derivative of the only roster currently in use, until roster changes are implemented
     */
    private final Map<Long, RosterEntry> rosterEntryMap;

    /**
     * The maximum round created of all the known witnesses
     */
    private long maxRoundCreated = ConsensusConstants.ROUND_UNDEFINED;

    /**
     * The round we are currently voting on
     */
    private final RoundElections roundElections = new RoundElections();

    /**
     * the current threshold below which all events are ancient
     */
    private long ancientThreshold = EventConstants.ANCIENT_THRESHOLD_UNDEFINED;

    /**
     * The minimum non-deterministic generation of all the judges in the latest decided round. events with a lower
     * non-deterministic generation than this do not affect any consensus calculations and do not have their metadata
     * recalculated.
     */
    private long consensusRelevantNGen = NonDeterministicGeneration.GENERATION_UNDEFINED;

    /**
     * Constructs an empty object
     */
    public ConsensusRounds(@NonNull final ConsensusConfig config, @NonNull final Roster roster) {
        this.config = Objects.requireNonNull(config);
        this.minimumJudgeStorage = new SequentialRingBuffer<>(ConsensusConstants.ROUND_FIRST, config.roundsExpired() * 2);
        this.rosterEntryMap = RosterUtils.toMap(Objects.requireNonNull(roster));
        reset();
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getFameDecidedBelow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void newWitness(@NonNull final EventImpl witness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recalculating() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOlderThanDecidedRoundGeneration(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensusRelevantNGen(final long consensusRelevantNGen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return true if we have decided fame for at least one round, this is false only at genesis
     */
    private boolean isAnyRoundDecided() {
        return roundElections.getRound() > ConsensusConstants.ROUND_FIRST;
    }

    public void currentElectionDecided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLastDecidedJudge(@NonNull final EventImpl event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getLastRoundDecided() {
        return roundElections.getRound() - 1;
    }

    public long getElectionRoundNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RoundElections getElectionRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Is the supplied round number the current election round
     *
     * @param round the round number being queried
     * @return true if this is the election round number
     */
    private boolean isElectionRound(final long round) {
        return getElectionRoundNumber() == round;
    }

    public void loadFromMinimumJudge(@NonNull final List<MinimumJudgeInfo> minimumJudgeInfos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<MinimumJudgeInfo> getMinimumJudgeInfoList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MinimumJudgeInfo getMinimumJudgeIndicator(final long round) {
        final MinimumJudgeInfo minimumJudgeInfo = minimumJudgeStorage.get(round);
        if (minimumJudgeInfo == null) {
            logger.error(LogMarker.EXCEPTION.getMarker(), "Missing round {}. Fame decided below {}, oldest non-ancient round {}", round, getFameDecidedBelow(), RoundCalculationUtils.getOldestNonAncientRound(config.roundsNonAncient(), getLastRoundDecided()));
            return null;
        }
        return minimumJudgeInfo;
    }

    public long getMaxRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getExpiredThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Update the current ancient threshold based on the latest round decided.
     */
    private void updateAncientThreshold() {
        if (!isAnyRoundDecided()) {
            // if no round has been decided, no events are ancient yet
            ancientThreshold = EventConstants.ANCIENT_THRESHOLD_UNDEFINED;
            return;
        }
        final long nonAncientRound = RoundCalculationUtils.getOldestNonAncientRound(config.roundsNonAncient(), getLastRoundDecided());
        final MinimumJudgeInfo info = minimumJudgeStorage.get(nonAncientRound);
        ancientThreshold = info.minimumJudgeBirthRound();
    }

    public long getAncientThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
