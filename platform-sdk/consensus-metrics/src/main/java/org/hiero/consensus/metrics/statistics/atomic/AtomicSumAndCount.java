// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics.atomic;

import org.hiero.base.concurrent.atomic.AtomicIntPair;

/**
 * Atomically sums the values provided as well as counting the number of additions
 */
public class AtomicSumAndCount {

    final AtomicIntPair sumAndCount = new AtomicIntPair();

    private static double average(final int sum, final int count) {
        if (count == 0) {
            // avoid division by 0
            return 0;
        }
        return ((double) sum) / count;
    }

    public void add(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double average() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double averageAndReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
