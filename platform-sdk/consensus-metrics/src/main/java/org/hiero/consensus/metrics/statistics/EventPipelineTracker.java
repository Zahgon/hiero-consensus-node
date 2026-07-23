// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.statistics;

import static com.swirlds.metrics.api.Metrics.PLATFORM_CATEGORY;
import static java.util.Objects.requireNonNull;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.temporal.ChronoUnit;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hiero.consensus.model.event.EventOrigin;
import org.hiero.consensus.model.event.PlatformEvent;

/**
 * Tracks the delay experienced by events at each stage of the event processing pipeline.
 * <p>
 * Metrics are split by {@link EventOrigin}, with a dedicated suffix for each origin:
 * <ul>
 *   <li>{@code _runtime} — events created by this runtime ({@link EventOrigin#RUNTIME})</li>
 *   <li>{@code _gossip} — events received through gossip ({@link EventOrigin#GOSSIP})</li>
 *   <li>{@code _storage} — events read from storage ({@link EventOrigin#STORAGE})</li>
 * </ul>
 */
public class EventPipelineTracker {

    private record MetricKey(@NonNull String name, @NonNull EventOrigin origin) {
    }

    private final Metrics metrics;

    private final Map<MetricKey, AverageAndMaxTimeStat> metricMap = new HashMap<>();

    private final Map<EventOrigin, Integer> stepCounters = new EnumMap<>(EventOrigin.class);

    /**
     * Constructor.
     *
     * @param metrics the metrics system
     */
    public EventPipelineTracker(@NonNull final Metrics metrics) {
        this.metrics = requireNonNull(metrics);
    }

    public void registerMetric(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerMetric(@NonNull final String name, @NonNull final EventOrigin... origins) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordEvent(@NonNull final String name, @NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordEvents(@NonNull final String name, @NonNull final List<PlatformEvent> events) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
