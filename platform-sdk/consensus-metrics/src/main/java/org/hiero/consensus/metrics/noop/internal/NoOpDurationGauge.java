// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.noop.internal;

import com.swirlds.metrics.api.MetricConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import org.hiero.consensus.metrics.DurationGauge;

/**
 * A no-op implementation of a duration gauge.
 */
public class NoOpDurationGauge extends AbstractNoOpMetric implements DurationGauge {

    public NoOpDurationGauge(@NonNull final MetricConfig<?, ?> config) {
        super(config);
    }

    @Override
    public long getNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
