// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.tipset;

import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.hiero.consensus.model.event.EventConstants;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterUtils;

/**
 * Represents a slice of the hashgraph, containing one "tip" from each event creator.
 */
public class Tipset {

    private final Roster roster;

    /**
     * The tip generations, indexed by node index.
     */
    private final long[] tips;

    /**
     * Create an empty tipset.
     *
     * @param roster the current address book
     */
    public Tipset(@NonNull final Roster roster) {
        this.roster = Objects.requireNonNull(roster);
        tips = new long[roster.rosterEntries().size()];
        Arrays.fill(tips, PlatformEvent.UNASSIGNED_SEQUENCE_NUMBER);
    }

    /**
     * Build an empty tipset (i.e. where all generations are {@link EventConstants#GENERATION_UNDEFINED}) using another
     * tipset as a template.
     *
     * @param tipset the tipset to use as a template
     * @return a new empty tipset
     */
    @NonNull
    private static Tipset buildEmptyTipset(@NonNull final Tipset tipset) {
        return new Tipset(tipset.roster);
    }

    @NonNull
    public Tipset merge(@NonNull final List<Tipset> tipsets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTipSequenceNumberForNode(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Tipset advance(@NonNull final NodeId creator, final long generation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TipsetAdvancementWeight getTipAdvancementWeight(@NonNull final NodeId selfId, @NonNull final Tipset that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
