// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

import java.util.Arrays;
import java.util.function.Supplier;
import org.hiero.base.UniqueId;
import org.hiero.consensus.metrics.StatEntry;

/**
 * Used to construct different types types of StatEntry instances
 */
@SuppressWarnings("removal")
public class StatConstructor {

    /**
     * A reserved value used when none is set
     */
    private static final int NO_VALUE = 0;

    public static <T extends Enum<T> & UniqueId> StatEntry.Config<Integer> createEnumStat(final String name, final String category, final T[] enumValues, final Supplier<T> enumSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
