// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.hashgraph.FreezePeriodChecker;
import org.hiero.consensus.model.hashgraph.ConsensusRound;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * A class that controls freeze rounds. It filters out rounds if multiple rounds reach consensus when the freeze period
 * is reached, and modifies the {@link org.hiero.consensus.model.hashgraph.EventWindow} of the freeze round.
 */
public class FreezeRoundController {

    /**
     * Checks if consensus time has reached the freeze period
     */
    private final FreezePeriodChecker freezeChecker;

    /**
     * Indicates if the freeze period has been reached.
     */
    private boolean isFrozen = false;

    public FreezeRoundController(@NonNull final FreezePeriodChecker freezeChecker) {
        this.freezeChecker = Objects.requireNonNull(freezeChecker);
    }

    public List<ConsensusRound> filterAndModify(@NonNull final List<ConsensusRound> consensusRounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Modifies the freeze round to change the event birth round to the latest consensus round. This is to ensure that
     * events created pre-upgrade and post-upgrade can be distinguished in case some migration logic is needed.
     * @param round the round to modify
     * @return the modified round
     */
    private static ConsensusRound modifyFreezeRound(@NonNull final ConsensusRound round) {
        final EventWindow modifiedWindow = new EventWindow(round.getEventWindow().latestConsensusRound(), // the event window is modified so that the event birth round is the same as the latest consensus round.
        // this is to ensure that events created pre-upgrade and post-upgrade can be distinguished in case some
        // migration logic is needed.
        round.getEventWindow().latestConsensusRound(), round.getEventWindow().ancientThreshold(), round.getEventWindow().expiredThreshold());
        return new ConsensusRound(round.getConsensusRoster(), round.getConsensusEvents(), modifiedWindow, round.getSnapshot(), round.isPcesRound(), round.getReachedConsTimestamp());
    }

    public boolean isFrozen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
