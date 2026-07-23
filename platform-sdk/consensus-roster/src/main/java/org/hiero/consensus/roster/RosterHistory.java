// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RoundRosterPair;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Map;

/**
 * A Roster History object that encapsulates information about the current active roster
 * and the previous active roster, and their corresponding starting round numbers.
 */
public class RosterHistory {

    private final List<RoundRosterPair> history;

    private final Map<Bytes, Roster> rosters;

    public static RosterHistory fromGenesis(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a RosterHistory out of the RosterState and RosterMap inputs.
     * @param history a non-empty list of round number/roster hash pairs
     * @param rosters a map from roster hash to roster objects which must contain all the roster hashes found in the history.
     */
    public RosterHistory(@NonNull final List<RoundRosterPair> history, @NonNull final Map<Bytes, Roster> rosters) {
        this.history = history;
        this.rosters = rosters;
        if (history.isEmpty()) {
            throw new IllegalArgumentException("Roster history is empty");
        }
        if (history.stream().map(RoundRosterPair::activeRosterHash).anyMatch(hash -> !rosters.containsKey(hash))) {
            throw new IllegalArgumentException("Roster history refers to roster hashes not found in the roster map: history: " + history + ", rosters: " + rosters);
        }
    }

    @NonNull
    public Roster getCurrentRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Roster getPreviousRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Roster getRosterForRound(final long roundNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
