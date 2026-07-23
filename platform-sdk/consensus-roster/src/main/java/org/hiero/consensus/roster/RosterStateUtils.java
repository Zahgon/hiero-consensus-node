// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RoundRosterPair;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.State;
import com.swirlds.state.spi.CommittableWritableStates;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A utility class for roster operations that depend on the State API.
 * This class is separate from RosterUtils to isolate dependencies on swirlds-state-api.
 */
public final class RosterStateUtils {

    private RosterStateUtils() {
    }

    @NonNull
    public static RosterHistory createRosterHistory(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setActiveRoster(@NonNull final State state, @NonNull final Roster roster, final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
