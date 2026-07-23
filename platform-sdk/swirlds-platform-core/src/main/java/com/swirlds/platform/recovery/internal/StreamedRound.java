// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.recovery.internal;

import com.hedera.hapi.node.state.roster.Roster;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.hiero.base.iterator.TypedIterator;
import org.hiero.consensus.model.event.CesEvent;
import org.hiero.consensus.model.event.ConsensusEvent;
import org.hiero.consensus.model.hashgraph.Round;

/**
 * An implementation of a {@link Round} used by streaming classes.
 */
public class StreamedRound implements Round {

    private final List<CesEvent> events;

    private final long roundNumber;

    private final Instant consensusTimestamp;

    private final Roster consensusRoster;

    public StreamedRound(@NonNull final Roster consensusRoster, @NonNull final List<CesEvent> events, final long roundNumber, final long transactionOffsetNanos) {
        this.events = events;
        this.roundNumber = roundNumber;
        events.stream().map(CesEvent::getPlatformEvent).forEach(e -> e.setConsensusTimestampsOnTransactions(transactionOffsetNanos));
        consensusTimestamp = events.get(events.size() - 1).getPlatformEvent().getConsensusTimestamp();
        this.consensusRoster = Objects.requireNonNull(consensusRoster);
    }

    @Override
    @NonNull
    public Iterator<ConsensusEvent> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<CesEvent> getEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRoundNum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getEventCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Roster getConsensusRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
