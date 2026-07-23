// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.hashgraph.util;

import com.hedera.hapi.node.state.roster.Roster;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import org.hiero.consensus.gui.internal.GuiEventStorage;
import org.hiero.consensus.gui.internal.hashgraph.HashgraphGuiConstants;
import org.hiero.consensus.gui.internal.hashgraph.HashgraphGuiSource;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.model.event.EventConstants;

/**
 * A {@link HashgraphGuiSource} that wraps another source but caches the results until {@link #refresh()} is called
 */
public class CachingGuiSource implements HashgraphGuiSource {

    private final HashgraphGuiSource source;

    private List<EventImpl> events = null;

    private Roster roster = null;

    private final GuiEventStorage eventStorage;

    private long maxGeneration = EventConstants.GENERATION_UNDEFINED;

    private long startGeneration = EventConstants.FIRST_GENERATION;

    private int numGenerations = HashgraphGuiConstants.DEFAULT_GENERATIONS_TO_DISPLAY;

    public CachingGuiSource(final HashgraphGuiSource source) {
        this.source = source;
        this.eventStorage = source.getEventStorage();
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

    public void refresh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
