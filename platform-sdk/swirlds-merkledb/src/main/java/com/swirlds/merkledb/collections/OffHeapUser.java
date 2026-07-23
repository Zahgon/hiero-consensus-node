// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.collections;

/**
 * This interface is implemented by classes that use off-heap memory.
 */
public interface OffHeapUser {

    default long getOffHeapConsumption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
