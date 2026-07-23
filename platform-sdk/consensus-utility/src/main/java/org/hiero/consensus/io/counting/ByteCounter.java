// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io.counting;

import com.swirlds.base.units.UnitConstants;

/**
 * An interface for getting the number of bytes that have passed through a stream since the last reset
 */
public interface ByteCounter {

    /**
     * The number of bytes that have passed by this stream since the last reset
     *
     * @return the number of bytes that have passed by this stream since the last reset
     */
    long getCount();

    default double getKibiBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default double getMebiBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default double getGibiBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number bytes read and resets the count to 0
     *
     * @return the number of bytes read since the last reset
     */
    long getAndReset();
}
