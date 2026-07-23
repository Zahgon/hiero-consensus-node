// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.time;

import com.swirlds.base.units.UnitConstants;

/**
 * A wrapper around a {@link Time} instance that provides the lower 31 bits of the epoch, and calculates elapsed time.
 * Useful when storing the epoch in an int.
 */
public class IntegerEpochTime {

    private final Time time;

    /**
     * @param time the clock to use for the epoch
     */
    public IntegerEpochTime(final Time time) {
        this.time = time;
    }

    public int getMilliTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMicroTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int millisElapsed(final int startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int microsElapsed(final int startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int elapsed(final int startTime, final int endTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
