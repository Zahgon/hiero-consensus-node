// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.hashgraph.util;

import com.hedera.hapi.node.state.roster.Roster;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.gui.internal.GuiEventStorage;
import org.hiero.consensus.gui.internal.hashgraph.HashgraphGuiSource;
import org.hiero.consensus.hashgraph.impl.EventImpl;

/**
 * A {@link HashgraphGuiSource} that retrieves events from a stream of events
 */
public class StandardGuiSource implements HashgraphGuiSource {

    private final Roster roster;

    private final GuiEventStorage eventStorage;

    /**
     * Constructor
     *
     * @param roster       the current roster
     * @param eventStorage stores information about events
     */
    public StandardGuiSource(@NonNull final Roster roster, @NonNull final GuiEventStorage eventStorage) {
        this.roster = Objects.requireNonNull(roster);
        this.eventStorage = Objects.requireNonNull(eventStorage);
    }

    @Override
    public long getMaxGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<EventImpl> getEvents(final long startGeneration, final int numGenerations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Roster getRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReady() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GuiEventStorage getEventStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
