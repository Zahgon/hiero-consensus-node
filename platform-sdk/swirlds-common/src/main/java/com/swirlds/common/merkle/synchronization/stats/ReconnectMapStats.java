// SPDX-License-Identifier: Apache-2.0
package com.swirlds.common.merkle.synchronization.stats;

/**
 * An interface that helps gather statistics about the reconnect of tree-like data structures, such as VirtualMaps.
 * <p>
 * An implementation could gather aggregate statistics for all maps, or it could gather the counters for a specific
 * map and then also optionally delegate to another instance of the interface that would compute aggregate stats
 * for all maps.
 * <p>
 * All the methods have default no-op implementations to help with stubbing of the instances until an implementation
 * is ready, or in tests.
 */
public interface ReconnectMapStats {

    default void incrementTransfersFromTeacher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void incrementTransfersFromLearner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void incrementInternalHashes(int hashNum, int cleanHashNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void incrementInternalData(int dataNum, int cleanDataNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void incrementLeafHashes(int hashNum, int cleanHashNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void incrementLeafData(int dataNum, int cleanDataNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String format() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
