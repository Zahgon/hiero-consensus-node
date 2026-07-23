// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.utility;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Locale;

/**
 * Utility class for other operations
 */
public class CommonUtils {

    private CommonUtils() {
    }

    /**
     * the default charset used by swirlds
     */
    private static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

    /**
     * lower characters for hex conversion
     */
    private static final char[] DIGITS_LOWER = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    @Nullable
    public static byte[] getNormalisedStringBytes(final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String getNormalisedStringFromBytes(final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String hex(@Nullable final byte[] bytes, final int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String hex(@Nullable final Bytes bytes, final int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String hex(@Nullable final Bytes bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String hex(@Nullable final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static byte[] unhex(@Nullable final String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int toDigit(final char ch, final int index) throws IllegalArgumentException {
        final int digit = Character.digit(ch, 16);
        if (digit == -1) {
            throw new IllegalArgumentException("Illegal hexadecimal character " + ch + " at index " + index);
        }
        return digit;
    }

    private static void throwRangeInvalid(final String name, final int value, final int minValue, final int maxValue) {
        if (value < minValue || value > maxValue) {
            throw new IllegalArgumentException(String.format("The argument '%s' should have a value between %d and %d! Value provided is %d", name, minValue, maxValue, value));
        }
    }

    public static void tellUserConsole(final String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void tellUserConsoleHighlighted(final String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String nameToAlias(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
