// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal.hashgraph.util;

import com.hedera.hapi.node.state.roster.Roster;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.roster.RosterUtils;

/**
 * Metadata that is calculated based on a {@link Roster} that is used to aid in drawing a hashgraph
 */
public class RosterMetadata {

    /**
     * the roster that this metadata is based on
     */
    private final Roster roster;

    /**
     * the number of members in the roster
     */
    private final int numMembers;

    /**
     * the labels of all the members
     */
    private final String[] memberLabels;

    public RosterMetadata(@NonNull final Roster roster) {
        this.roster = Objects.requireNonNull(roster, "roster must not be null");
        final int m = roster.rosterEntries().size();
        numMembers = m;
        memberLabels = new String[m];
        for (int i = 0; i < m; i++) {
            memberLabels[i] = "ID:%d W:%d".formatted(roster.rosterEntries().get(i).nodeId(), roster.rosterEntries().get(i).weight());
        }
    }

    public int getNumMembers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int mems2col(@NonNull final EventImpl e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLabel(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
