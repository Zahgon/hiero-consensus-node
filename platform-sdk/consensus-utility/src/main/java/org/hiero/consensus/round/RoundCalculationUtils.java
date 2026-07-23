// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.round;

import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.NoSuchElementException;
import org.hiero.consensus.model.event.EventConstants;

/**
 * Utilities for calculating round numbers
 */
public final class RoundCalculationUtils {

    private RoundCalculationUtils() {
    }

    public static long getOldestNonAncientRound(final int roundsNonAncient, final long lastRoundDecided) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getAncientThreshold(final int roundsNonAncient, @NonNull final ConsensusSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getMinimumJudgeAncientThreshold(final long round, @NonNull final ConsensusSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
