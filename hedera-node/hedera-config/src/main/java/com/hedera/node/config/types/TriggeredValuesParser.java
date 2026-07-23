// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.config.types;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class TriggeredValuesParser {

    private TriggeredValuesParser() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public record TriggeredValues<T>(List<Integer> triggers, List<T> values) {
    }

    public static <T extends Comparable<T>> TriggeredValues<T> parseFrom(final String csv, final Function<String, T> valueParser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> void append(final List<Integer> triggers, final List<T> values, final Function<String, T> valueParser, final String token, final boolean nextTokenIsTrigger) {
        if (nextTokenIsTrigger) {
            triggers.add(triggerFrom(token));
        } else {
            values.add(valueParser.apply(token));
        }
    }

    private static <T extends Comparable<T>> void assertIncreasing(final List<T> vals, final String desc) {
        for (int i = 0, n = vals.size() - 1; i < n; i++) {
            final var a = vals.get(i);
            final var b = vals.get(i + 1);
            if (a.compareTo(b) >= 0) {
                throw new IllegalArgumentException("Given " + desc + " are not strictly increasing!");
            }
        }
    }

    private static Integer triggerFrom(final String s) {
        final var trigger = Integer.valueOf(sansDecimals(s));
        if (trigger < 0 || trigger > 100) {
            throw new IllegalArgumentException("Cannot use trigger value " + trigger + "!");
        }
        return trigger;
    }

    public static String sansDecimals(final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
