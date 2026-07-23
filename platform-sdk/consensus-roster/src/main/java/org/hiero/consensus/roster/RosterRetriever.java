// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterState;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.State;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableSingletonState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A utility class to help retrieve a Roster instance from the state.
 */
public final class RosterRetriever {

    private RosterRetriever() {
    }

    private static final String ROSTER_SERVICE = "RosterService";

    @Nullable
    public static Roster retrieveActive(@NonNull final State state, final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Bytes getActiveRosterHash(@NonNull final State state, final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static Roster retrieveInternal(@NonNull final State state, @Nullable final Bytes activeRosterHash) {
        if (activeRosterHash != null) {
            final ReadableKVState<ProtoBytes, Roster> rosterMap = state.getReadableStates(ROSTER_SERVICE).get(RosterStateId.ROSTERS_STATE_ID);
            return rosterMap.get(new ProtoBytes(activeRosterHash));
        }
        return null;
    }
}
