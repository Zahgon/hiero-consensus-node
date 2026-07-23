// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.IntegerPairAccumulator;

/**
 * A no-op implementation of an integer pair accumulator.
 */
public class NoOpIntegerPairAccumulator<T> extends AbstractNoOpMetric implements IntegerPairAccumulator<T> {

    @NonNull
    private final T value;

    public NoOpIntegerPairAccumulator(@NonNull final MetricConfig<?, ?> config, @NonNull final T value) {
        super(config);
        this.value = value;
    }

    @NonNull
    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(final int leftValue, final int rightValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
