// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator.model;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Thread-safe container for collecting validation statistics across different data types.
 */
public final class DataStats {

    private final StatGroup p2kv = new StatGroup();

    private final StatGroup id2c = new StatGroup();

    private final StatGroup k2p = new StatGroup();

    public StatGroup getP2kv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatGroup getId2c() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatGroup getK2p() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Aggregations ---
    public long getTotalSpaceSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalItemCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getObsoleteSpaceSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getObsoleteItemCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasErrorReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Grouping of statistics for a single data type.
     */
    public static final class StatGroup {

        private final AtomicLong spaceSize = new AtomicLong();

        private final AtomicLong itemCount = new AtomicLong();

        private final AtomicLong obsoleteSpaceSize = new AtomicLong();

        private final AtomicLong obsoleteItemCount = new AtomicLong();

        private final AtomicLong parseErrorCount = new AtomicLong();

        public void addSpaceSize(long bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void incrementItemCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addObsoleteSpaceSize(long bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void incrementObsoleteItemCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void incrementParseErrorCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getSpaceSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getItemCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getObsoleteSpaceSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getObsoleteItemCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getParseErrorCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasErrors() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // Helper for the parent toString
        public String toStringContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
