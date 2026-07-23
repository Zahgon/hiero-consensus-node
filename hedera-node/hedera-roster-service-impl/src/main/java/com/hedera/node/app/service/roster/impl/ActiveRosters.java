// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.roster.impl;

import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toCollection;
import static java.util.stream.Collectors.toMap;
import static java.util.stream.Collectors.toSet;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Optional;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import org.hiero.consensus.roster.ReadableRosterStore;

/**
 * Contains the active rosters for the {@link RosterServiceImpl}'s current phase.
 * <p>
 * Recall the {@link RosterServiceImpl} has three phases, each of which involves either one or two rosters; and
 * <i>may</i> imply a roster transition that requires TSS work supporting the network's chain of trust.
 * <ol>
 *     <li>{@link Phase#BOOTSTRAP} - Uses a single roster, the <b>genesis roster</b>. For a network with TSS enabled
 *     from genesis, this is the initial roster (i.e., the previous roster hash is {@code null}); for a network with
 *     TSS enabled at an upgrade boundary, this is the active roster at the time of the upgrade (i.e., the previous
 *     roster hash is non-{@code null}).
 *     <p>This phase's TSS work is to <i>initialize</i> the network's chain of trust; the nodes in the genesis roster
 *     build the genesis WRAPS proof which grounds the recursive proofs to be used by all future roster transitions.
 *     <b>Important:</b>
 *         <ul>
 *             <li>This is the only case where the TSS work is using the {@code ACTIVE} construction instead of the
 *             {@code NEXT} construction. (I.e., unless the implied phase is {@link Phase#BOOTSTRAP}, neither the
 *             {@code activeHintsInProgress} nor {@code activeProofsInProgress} predicates in
 *             {@link #from(ReadableRosterStore, boolean, BooleanSupplier, BooleanSupplier)} can ever return true.)</li>
 *             <li>Because all further TSS work depends on finishing bootstrap work, even if the stake period changes
 *             and upstream code sets a new candidate roster during this TSS initialization work, we must ignore that
 *             candidate roster until finishing bootstrap work.</li>
 *         </ul>
 *     </li>
 *     <li>{@link Phase#TRANSITION} - Uses two rosters, the <b>current roster</b> and the <b>candidate roster</b>; and
 *     owns TSS work to extend the chain of trust from the former to the latter.</li>
 *     <li>{@link Phase#HANDOFF} - There is only one roster involved, the current roster; and there is no transition
 *     that requires TSS work at this time.</li>
 * </ol>
 */
public class ActiveRosters {

    private static final int HEX_PREFIX_LENGTH = 6;

    private final Phase phase;

    @Nullable
    private final Bytes sourceRosterHash;

    private final Bytes targetRosterHash;

    private final Function<Bytes, Roster> lookup;

    /**
     * The phase of the {@link RosterServiceImpl} in which these active rosters are being used.
     */
    public enum Phase {

        /**
         * The {@link RosterServiceImpl} is in the bootstrap phase.
         */
        BOOTSTRAP,
        /**
         * The {@link RosterServiceImpl} is in a transition phase.
         */
        TRANSITION,
        /**
         * The {@link RosterServiceImpl} is in a handoff phase.
         */
        HANDOFF
    }

    public static ActiveRosters from(@NonNull final ReadableRosterStore rosterStore, final boolean historyEnabled, @NonNull final BooleanSupplier activeHintsInProgress, @Nullable final BooleanSupplier activeProofInProgress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ActiveRosters(@NonNull final Phase phase, @Nullable final Bytes sourceRosterHash, @NonNull final Bytes targetRosterHash, @NonNull final Function<Bytes, Roster> lookup) {
        this.phase = requireNonNull(phase);
        this.lookup = requireNonNull(lookup);
        this.sourceRosterHash = sourceRosterHash;
        this.targetRosterHash = requireNonNull(targetRosterHash);
    }

    public Phase phase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Roster findRelatedRoster(@NonNull final Bytes rosterHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Bytes currentRosterHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Bytes sourceRosterHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Bytes targetRosterHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Roster targetRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Roster currentRoster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RosterTransitionWeights transitionWeights(@Nullable final SortedMap<Long, Long> sourceWeights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortedSet<Long> removedNodeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static SortedMap<Long, Long> weightsFrom(@NonNull final Roster roster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String toHex(@NonNull final Bytes bytes) {
        return bytes.toHex().substring(0, HEX_PREFIX_LENGTH) + "...";
    }
}
