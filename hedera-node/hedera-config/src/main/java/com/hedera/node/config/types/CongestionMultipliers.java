// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.config.types;

import java.util.Arrays;
import java.util.Objects;

public record CongestionMultipliers(int[] usagePercentTriggers, long[] multipliers) {

    public static CongestionMultipliers from(final String csv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Long multiplierFrom(final String s) {
        final var multiplier = s.endsWith("x") ? Long.valueOf(TriggeredValuesParser.sansDecimals(s.substring(0, s.length() - 1))) : Long.valueOf(TriggeredValuesParser.sansDecimals(s));
        if (multiplier <= 0) {
            throw new IllegalArgumentException("Cannot use multiplier value " + multiplier + "!");
        }
        return multiplier;
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
