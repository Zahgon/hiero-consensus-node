// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import com.swirlds.base.time.Time;
import com.swirlds.base.utility.ToStringBuilder;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.metrics.SpeedometerMetric;
import org.hiero.consensus.metrics.statistics.StatsBuffered;
import org.hiero.consensus.metrics.statistics.StatsSpeedometer;

/**
 * Platform-implementation of {@link SpeedometerMetric}
 */
public class PlatformSpeedometerMetric extends AbstractDistributionMetric implements SpeedometerMetric {

    @SuppressWarnings("removal")
    private final StatsSpeedometer speedometer;

    /**
     * Constructs a new PlatformSpeedometerMetric with the given configuration.
     * @param config the configuration for this speedometer
     */
    public PlatformSpeedometerMetric(@NonNull final SpeedometerMetric.Config config) {
        this(config, Time.getCurrent());
    }

    /**
     * This constructor should only be used for testing.
     */
    @SuppressWarnings("removal")
    public PlatformSpeedometerMetric(final SpeedometerMetric.Config config, final Time time) {
        super(config, config.getHalfLife());
        this.speedometer = new StatsSpeedometer(halfLife, time);
    }

    @NonNull
    @SuppressWarnings("removal")
    @Override
    public StatsBuffered getStatsBuffered() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("removal")
    @Override
    public void update(final double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("removal")
    @Override
    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
