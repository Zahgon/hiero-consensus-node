// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.hashgraph;

import static org.hiero.consensus.model.PbjConverters.fromPbjTimestamp;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.hiero.base.iterator.TypedIterator;
import org.hiero.consensus.model.event.CesEvent;
import org.hiero.consensus.model.event.ConsensusEvent;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.transaction.Transaction;

/**
 * A consensus round with events and all other relevant data.
 */
public class ConsensusRound implements Round {

    /**
     * an unmodifiable list of consensus events in this round, in consensus order
     */
    private final List<PlatformEvent> consensusEvents;

    /**
     * the same events that are stored in {@link #consensusEvents} but repackaged for the Consensus Event Stream. since
     * the CES is something that will be removed as soon as possible, this additional list allows us to decouple the CES
     * from the rest of the event structure.
     */
    private final List<CesEvent> streamedEvents;

    /**
     * the event window for this round
     */
    private final EventWindow eventWindow;

    /**
     * The number of application transactions in this round
     */
    private int numAppTransactions = 0;

    /**
     * A snapshot of consensus at this consensus round
     */
    private final ConsensusSnapshot snapshot;

    /**
     * The consensus roster for this round.
     */
    private final Roster consensusRoster;

    /**
     * True if this round reached consensus during the replaying of the preconsensus event stream.
     */
    private final boolean pcesRound;

    /**
     * the local time (not consensus time) at which this round reached consensus
     */
    private final Instant reachedConsTimestamp;

    /**
     * Create a new instance with the provided consensus events.
     *
     * @param consensusRoster      the consensus roster for this round
     * @param consensusEvents      the events in the round, in consensus order
     * @param eventWindow          the event window for this round
     * @param snapshot             snapshot of consensus at this round
     * @param pcesRound            true if this round reached consensus during the replaying of the preconsensus event
     *                             stream
     * @param reachedConsTimestamp the local time (not consensus time) at which this round reached consensus
     */
    public ConsensusRound(@NonNull final Roster consensusRoster, @NonNull final List<PlatformEvent> consensusEvents, @NonNull final EventWindow eventWindow, @NonNull final ConsensusSnapshot snapshot, final boolean pcesRound, @NonNull final Instant reachedConsTimestamp) {
        this.consensusRoster = Objects.requireNonNull(consensusRoster);
        this.consensusEvents = Collections.unmodifiableList(Objects.requireNonNull(consensusEvents));
        this.eventWindow = Objects.requireNonNull(eventWindow);
        this.snapshot = Objects.requireNonNull(snapshot);
        this.pcesRound = pcesRound;
        this.reachedConsTimestamp = Objects.requireNonNull(reachedConsTimestamp);
        this.streamedEvents = new ArrayList<>(consensusEvents.size());
        for (final Iterator<PlatformEvent> iterator = consensusEvents.iterator(); iterator.hasNext(); ) {
            final PlatformEvent e = iterator.next();
            final Iterator<Transaction> ti = e.transactionIterator();
            while (ti.hasNext()) {
                ti.next();
                numAppTransactions++;
            }
            streamedEvents.add(new CesEvent(e, snapshot.round(), !iterator.hasNext()));
        }
    }

    public int getNumAppTransactions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<PlatformEvent> getConsensusEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<CesEvent> getStreamedEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public EventWindow getEventWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ConsensusSnapshot getSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Iterator<ConsensusEvent> iterator() {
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

    @Override
    @NonNull
    public Roster getConsensusRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Instant getReachedConsTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPcesRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
