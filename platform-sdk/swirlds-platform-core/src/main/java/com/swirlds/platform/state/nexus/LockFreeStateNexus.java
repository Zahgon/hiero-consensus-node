// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.nexus;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * A lock-free implementation of {@link SignedStateNexus}. This implementation is the most efficient, but it makes it
 * more complicated to add additional functionality to the nexus.
 */
public class LockFreeStateNexus implements SignedStateNexus {

    private final AtomicReference<ReservedSignedState> currentState = new AtomicReference<>();

    private final AtomicLong currentStateRound = new AtomicLong(ConsensusConstants.ROUND_UNDEFINED);

    @Override
    @Nullable
    public ReservedSignedState getState(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setState(@Nullable final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
