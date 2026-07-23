// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.recovery.internal;

import com.hedera.hapi.node.state.roster.Roster;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.hiero.consensus.io.IOIterator;
import org.hiero.consensus.model.event.CesEvent;

/**
 * Takes an iterator that walks over events and returns an iterator that walks over rounds.
 */
public class EventStreamRoundIterator implements IOIterator<StreamedRound> {

    private final IOIterator<CesEvent> eventIterator;

    private final boolean allowPartialRound;

    private final Roster consensusRoster;

    private final long transactionOffsetNanos;

    private StreamedRound next;

    private boolean ended = false;

    /**
     * Create a new iterator that walks over rounds.
     *
     * @param consensusRoster      the consensus roster
     * @param eventStreamDirectory a directory containing event stream files
     * @param startingRound        the round to start iterating at, or
     *                             {@link EventStreamPathIterator#FIRST_ROUND_AVAILABLE} if all available rounds should
     *                             be returned.
     * @param allowPartialRound    if true then allow the last round to contain just some of the events from that round.
     *                             If false then do not return a round that does not have all of its events.
     * @param transactionOffsetNanos   nanoseconds to offset user transactions from the event consensus timestamp
     */
    public EventStreamRoundIterator(@NonNull final Roster consensusRoster, final Path eventStreamDirectory, final long startingRound, final boolean allowPartialRound, final long transactionOffsetNanos) throws IOException {
        this(consensusRoster, new EventStreamMultiFileIterator(eventStreamDirectory, new EventStreamRoundLowerBound(startingRound)), allowPartialRound, transactionOffsetNanos);
    }

    /**
     * Create a new iterator that walks over rounds.
     *
     * @param consensusRoster    the consensus roster
     * @param eventIterator      an iterator that walks over events
     * @param transactionOffsetNanos nanoseconds to offset user transactions from the event consensus timestamp
     */
    public EventStreamRoundIterator(@NonNull final Roster consensusRoster, final IOIterator<CesEvent> eventIterator, final boolean allowPartialRound, final long transactionOffsetNanos) {
        this.consensusRoster = Objects.requireNonNull(consensusRoster);
        this.eventIterator = Objects.requireNonNull(eventIterator);
        this.allowPartialRound = allowPartialRound;
        this.transactionOffsetNanos = transactionOffsetNanos;
    }

    @Override
    public boolean hasNext() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamedRound peek() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StreamedRound next() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
