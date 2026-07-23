// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.tipset;

import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Stores a weighed tipset advancement score.
 * <p>
 * If zero weight nodes were not a thing, we could use a long as a tipset advancement score. Or, if it was ok to ignore
 * zero weight nodes, we could do the same as well. But since we don't want to allow zero sake nodes to get stale
 * events, we need to have a mechanism for separately tracking when zero weight nodes have advanced.
 *
 * @param advancementWeight          the advancement weight provided by nodes with non-zero weight. Contributes to
 *                                   meeting the threshold required to advance the current snapshot.
 * @param zeroWeightAdvancementCount the advancement provided by nodes with zero weight, this is incremented by one for
 *                                   each zero weight node that advances. Does not contribute to meeting the threshold
 *                                   required to advance the current snapshot.
 */
public record TipsetAdvancementWeight(long advancementWeight, long zeroWeightAdvancementCount) implements Comparable<TipsetAdvancementWeight> {

    /**
     * Zero advancement weight. For convenience.
     */
    public static final TipsetAdvancementWeight ZERO_ADVANCEMENT_WEIGHT = TipsetAdvancementWeight.of(0, 0);

    public static TipsetAdvancementWeight of(final long advancementWeight, final long zeroWeightAdvancementCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TipsetAdvancementWeight minus(@NonNull final TipsetAdvancementWeight that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TipsetAdvancementWeight plus(@NonNull final TipsetAdvancementWeight that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGreaterThan(@NonNull final TipsetAdvancementWeight that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNonZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(final TipsetAdvancementWeight o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
