// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.round;

import com.hedera.hapi.platform.state.ConsensusSnapshot;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.hashgraph.EventWindow;

/**
 * Utility class for creating instances of {@link EventWindow}.
 */
public final class EventWindowUtils {

    /**
     * Private constructor to prevent instantiation.
     */
    private EventWindowUtils() {
    }

    @NonNull
    public static EventWindow createEventWindow(@NonNull final ConsensusSnapshot snapshot, final int roundsNonAncient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
