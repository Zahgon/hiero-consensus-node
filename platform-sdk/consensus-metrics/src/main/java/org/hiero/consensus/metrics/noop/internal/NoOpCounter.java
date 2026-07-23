// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.Counter;
import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A no-op counter.
 */
public class NoOpCounter extends AbstractNoOpMetric implements Counter {

    public NoOpCounter(@NonNull final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public long get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void increment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
