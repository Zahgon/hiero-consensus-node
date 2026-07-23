// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.utility;

import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A simple class to hold a pair of values.
 *
 * @param left value for the left/key side of the pair
 * @param right value for the right/value side of the pair
 * @param <L> type of the left/key side of the pair
 * @param <R> type of the right/value side of the pair
 */
public record Pair<L, R>(L left, R right) {

    @NonNull
    public static <L, R> Pair<L, R> of(@Nullable final L left, @Nullable final R right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public L key() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
