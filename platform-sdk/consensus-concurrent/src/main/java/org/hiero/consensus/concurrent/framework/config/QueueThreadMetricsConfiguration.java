// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.concurrent.framework.config;

import com.swirlds.base.time.Time;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * Configuration for the metrics that will be applied to a queue thread
 */
public class QueueThreadMetricsConfiguration {

    /**
     * The metrics system that will hold metrics
     */
    private final Metrics metrics;

    /**
     * The category to use for metrics
     */
    private String category = Metrics.INTERNAL_CATEGORY;

    /**
     * The time object to use for metrics
     */
    private Time time = Time.getCurrent();

    /**
     * If enabled, the max size metric will be applied to the queue.
     */
    private boolean maxSizeMetricEnabled;

    /**
     * If enabled, the min size metric will be applied to the queue.
     */
    private boolean minSizeMetricEnabled;

    /**
     * If true, this thread will add a busy time metric
     */
    private boolean busyTimeMetricEnabled;

    /**
     * Create a new configuration object
     *
     * @param metrics
     * 		The metrics system that will hold metrics
     */
    public QueueThreadMetricsConfiguration(@NonNull final Metrics metrics) {
        this.metrics = Objects.requireNonNull(metrics, "metrics must not be null");
    }

    @NonNull
    public QueueThreadMetricsConfiguration setCategory(@NonNull final String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public QueueThreadMetricsConfiguration setTime(@NonNull final Time time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Metrics getMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Time getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMaxSizeMetricEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMinSizeMetricEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBusyTimeMetricEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
