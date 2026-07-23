// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl.consensus;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * Used when initializing consensus from a set of judges. Consensus starts without any events and
 * only a set of judge hashes from the last decided round. Once a judge is found, its round created
 * is set and its hash is removed from the list.
 */
public final class InitJudges {

    /**
     * the roundCreated to set for a new event, if its hash is here (used during restart and
     * reconnect)
     */
    private final long round;

    private final Set<Hash> judgeHashes;

    /**
     * all judges in round hashRound that have been added so far (still need numInitJudgesMissing
     * more)
     */
    private final List<EventImpl> judges;

    /**
     * Create a new instance that handles init judges
     *
     * @param round the round created of the init judges
     * @param judgeHashes the hashes of the init judges
     */
    public InitJudges(final long round, @NonNull final Set<Hash> judgeHashes) {
        this.round = round;
        this.judgeHashes = judgeHashes;
        this.judges = new ArrayList<>();
    }

    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitJudge(@NonNull final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void judgeFound(@NonNull final EventImpl judge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean initJudgesMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numMissingJudges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<EventImpl> getJudges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
