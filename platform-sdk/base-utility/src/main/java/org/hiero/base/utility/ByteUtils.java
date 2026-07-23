// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.utility;

import static com.swirlds.base.units.UnitConstants.BYTES_PER_INT;
import static com.swirlds.base.units.UnitConstants.BYTES_PER_LONG;
import static com.swirlds.base.units.UnitConstants.BYTES_PER_SHORT;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Utility class for byte operations
 */
public final class ByteUtils {

    /**
     * The number of bits in an int
     */
    private static final int INT_BITS = 32;

    private ByteUtils() {
    }

    public static long byteArrayToLong(final byte[] data, final int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] longToByteArray(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void longToByteArray(final long value, final byte[] data, final int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int byteArrayToInt(final byte[] data, final int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] intToByteArray(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void intToByteArray(final int value, final byte[] data, final int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short byteArrayToShort(final byte[] data, final int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] shortToByteArray(final short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void shortToByteArray(final short value, final byte[] data, final int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int extractLeftInt(final long pair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int extractRightInt(final long pair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long combineInts(final int left, final int right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] reverseByteArray(@NonNull final byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
