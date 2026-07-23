// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.roster;

import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Map;
import org.hiero.base.utility.Threshold;
import org.hiero.consensus.model.node.NodeId;

/**
 * Helper class for looking up information about a roster.
 */
public class RosterLookup {

    /**
     * the roster to look up
     */
    private final Roster roster;

    /**
     * the total weight of all roster entries.
     */
    private final long rosterTotalWeight;

    /**
     * true if at least one node has a supermajority of the weight.
     */
    private final boolean nodeHasSupermajorityWeight;

    /**
     * roster indices map.
     */
    private final Map<Long, Integer> rosterIndicesMap;

    /**
     * Constructor.
     *
     * @param roster the roster to look up
     */
    public RosterLookup(@NonNull final Roster roster) {
        this.roster = roster;
        this.rosterTotalWeight = RosterUtils.computeTotalWeight(roster);
        this.rosterIndicesMap = RosterUtils.toIndicesMap(roster);
        final long maxWeight = roster.rosterEntries().stream().mapToLong(RosterEntry::weight).max().orElse(0);
        this.nodeHasSupermajorityWeight = Threshold.SUPER_MAJORITY.isSatisfiedBy(maxWeight, rosterTotalWeight);
    }

    @NonNull
    public Roster getRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long rosterTotalWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nodeHasSupermajorityWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numMembers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIdAtIndex(@NonNull final NodeId nodeId, final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWeight(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getWeight(final int nodeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRosterIndex(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
