// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.utility;

import com.swirlds.base.function.CheckedFunction;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.LongToIntFunction;

/**
 * Implements a binary search algorithm on a generic data structure.
 */
public final class BinarySearch {

    private BinarySearch() {
    }

    public static long search(final long minimumIndex, final long maximumIndex, @NonNull final LongToIntFunction compareToDesired) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E extends Exception> long throwingSearch(final long minimumIndex, final long maximumIndex, @NonNull final CheckedFunction<Long, Integer, E> compareToDesired) throws E {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
