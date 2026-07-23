// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.FunctionGauge;

/**
 * A no-op implementation of a function gauge.
 *
 * @param <T>
 * 		the type of the function gauge
 */
public class NoOpFunctionGauge<T> extends AbstractNoOpMetric implements FunctionGauge<T> {

    private final T value;

    public NoOpFunctionGauge(@NonNull final MetricConfig<?, ?> config, @NonNull final T value) {
        super(config);
        this.value = value;
    }

    @Override
    @NonNull
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
