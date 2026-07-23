// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterState;
import com.hedera.hapi.node.state.roster.RoundRosterPair;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Optional;

/**
 * Provides read-only methods for interacting with the underlying data storage mechanisms for
 * working with Rosters.
 */
public class ReadableRosterStoreImpl implements ReadableRosterStore {

    /**
     * The roster state singleton. This is the state that holds the candidate roster hash and the list of pairs of round
     * and active roster hashes.
     */
    private final ReadableSingletonState<RosterState> rosterState;

    /**
     * The key-value map of roster hashes and rosters.
     */
    private final ReadableKVState<ProtoBytes, Roster> rosterMap;

    /**
     * Create a new {@link ReadableRosterStore} instance.
     *
     * @param readableStates The state to use.
     */
    public ReadableRosterStoreImpl(@NonNull final ReadableStates readableStates) {
        requireNonNull(readableStates);
        this.rosterState = readableStates.getSingleton(RosterStateId.ROSTER_STATE_STATE_ID);
        this.rosterMap = readableStates.get(RosterStateId.ROSTERS_STATE_ID);
    }

    @Nullable
    @Override
    public Roster getCandidateRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Roster getActiveRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Roster get(@NonNull final Bytes rosterHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes getCurrentRosterHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes getPreviousRosterHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<RoundRosterPair> getRosterHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Bytes getCandidateRosterHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTransplantInProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
