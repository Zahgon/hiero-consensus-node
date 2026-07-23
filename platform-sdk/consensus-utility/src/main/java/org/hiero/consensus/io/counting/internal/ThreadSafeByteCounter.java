// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.io.counting.internal;

import java.util.concurrent.atomic.AtomicLong;

/**
 * A thread-safe implementation of the {@link ModifiableByteCounter}
 */
public class ThreadSafeByteCounter implements ModifiableByteCounter {

    private final AtomicLong count = new AtomicLong(0);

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
