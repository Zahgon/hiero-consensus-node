// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterState;
import com.hedera.hapi.node.state.roster.RosterState.Builder;
import com.hedera.hapi.node.state.roster.RoundRosterPair;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableSingletonState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.LinkedList;
import java.util.List;

/**
 * Read-write implementation for accessing rosters states.
 */
public class WritableRosterStore extends ReadableRosterStoreImpl {

    /**
     * The maximum number of active rosters to keep in the roster state.
     */
    public static final int MAXIMUM_ROSTER_HISTORY_SIZE = 2;

    /**
     * The roster state singleton. This is the state that holds the candidate roster hash and the list of pairs of
     * active roster hashes and the round number in which those rosters became active.
     */
    private final WritableSingletonState<RosterState> rosterState;

    private final WritableKVState<ProtoBytes, Roster> rosterMap;

    /**
     * Constructs a new {@link WritableRosterStore} instance.
     *
     * @param writableStates the readable states
     */
    public WritableRosterStore(@NonNull final WritableStates writableStates) {
        super(writableStates);
        requireNonNull(writableStates);
        this.rosterState = writableStates.getSingleton(RosterStateId.ROSTER_STATE_STATE_ID);
        this.rosterMap = writableStates.get(RosterStateId.ROSTERS_STATE_ID);
    }

    public void adoptCandidateRoster(final long roundNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putCandidateRoster(@NonNull final Roster candidateRoster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putActiveRoster(@NonNull final Roster roster, final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTransplantInProgress(final boolean inProgress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetRosters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the roster state; or the default roster state if the roster state is not yet set at genesis.
     *
     * @return the roster state
     */
    @NonNull
    private RosterState rosterStateOrDefault() {
        RosterState state;
        return (state = rosterState.get()) == null ? RosterState.DEFAULT : state;
    }

    /**
     * Removes a roster from the roster map, but only if it doesn't match any of the active roster hashes in
     * the roster state. The check ensures we don't inadvertently remove a roster still in use.
     *
     * @param rosterHash the hash of the roster
     */
    private void removeRoster(@NonNull final Bytes rosterHash) {
        if (rosterHash.equals(Bytes.EMPTY)) {
            return;
        }
        final List<RoundRosterPair> activeRosterHistory = rosterStateOrDefault().roundRosterPairs();
        if (activeRosterHistory.stream().noneMatch(rosterPair -> rosterPair.activeRosterHash().equals(rosterHash))) {
            this.rosterMap.remove(ProtoBytes.newBuilder().value(rosterHash).build());
        }
    }
}
