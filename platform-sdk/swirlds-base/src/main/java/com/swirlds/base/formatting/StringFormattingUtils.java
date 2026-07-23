// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.formatting;

import static com.swirlds.base.formatting.HorizontalAlignment.ALIGNED_RIGHT;
import java.time.Instant;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Various utilities for formatting strings.
 */
public final class StringFormattingUtils {

    private StringFormattingUtils() {
    }

    public static void addLine(final StringBuilder sb, final String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void formattedList(final StringBuilder sb, final Iterator<?> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void formattedList(final StringBuilder sb, final Iterator<?> iterator, final String separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formattedList(final Iterator<?> iterator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formattedList(final Iterator<?> iterator, final String separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String repeatedChar(final char c, final int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void commaSeparatedNumber(final StringBuilder sb, final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String commaSeparatedNumber(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void commaSeparatedNumber(final StringBuilder sb, final double value, final int decimalPlaces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String commaSeparatedNumber(final double value, final int decimalPlaces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String sanitizeTimestamp(final Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant parseSanitizedTimestamp(final String timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
