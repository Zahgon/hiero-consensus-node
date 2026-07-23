// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb;

import static com.swirlds.virtualmap.datasource.VirtualDataSource.INVALID_PATH;
import java.util.Objects;

/**
 * A simple immutable POJO for keeping the min and max valid keys. These values are set atomically and
 * must be read atomically in other parts of the code, which this class facilitates.
 */
public final class KeyRange {

    /**
     * Keys are usually paths in our use cases, so we use INVALID_PATH = -1 here as nominal to indicate an invalid key.
     */
    public static final long INVALID_KEY = INVALID_PATH;

    /**
     * A constant for the invalid key range
     */
    public static final KeyRange INVALID_KEY_RANGE = new KeyRange(INVALID_KEY, INVALID_KEY);

    /**
     * The minimum valid key in the range. Must be less than or equal to the {@code maxValidKey}.
     */
    private final long minValidKey;

    /**
     * The maximum valid key in the range. Must be greater than or equal to the {@code minValidKey}.
     */
    private final long maxValidKey;

    /**
     * Create a new {@link KeyRange}.
     *
     * @param minValidKey
     * 		The minimum valid key in the range. Must be less than or equal to the {@code maxValidKey}.
     * @param maxValidKey
     * 		The maximum valid key in the range. Must be greater than or equal to the {@code minValidKey}.
     */
    public KeyRange(final long minValidKey, final long maxValidKey) {
        if (maxValidKey < minValidKey) {
            throw new IllegalArgumentException("maxValidKey of " + maxValidKey + " must be less than minValidKey of " + minValidKey);
        }
        this.minValidKey = minValidKey;
        this.maxValidKey = maxValidKey;
    }

    public long getMinValidKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMaxValidKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean withinRange(long key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
