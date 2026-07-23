// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io.counting.internal;

/**
 * A counting result that is fast, but not thread safe.
 */
public class FastByteCounter implements ModifiableByteCounter {

    private long count;

    @Override
    public void addToCount(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getAndReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
