// SPDX-License-Identifier: Apache-2.0
package org.hiero.base;

/**
 * Contains utility methods for comparing values.
 */
public final class CompareTo {

    private CompareTo() {
    }

    public static <A extends Comparable<B>, B> boolean isLessThan(final A a, final B b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends Comparable<B>, B> boolean isLessThanOrEqualTo(final A a, final B b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends Comparable<B>, B> boolean isGreaterThan(final A a, final B b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends Comparable<B>, B> boolean isGreaterThanOrEqualTo(final A a, final B b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Comparable<T>> T max(final T a, final T b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Comparable<T>> T min(final T a, final T b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
