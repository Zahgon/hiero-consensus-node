// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform.prometheus;

import static java.lang.Boolean.TRUE;
import static org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.AdapterType.GLOBAL;
import static org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.AdapterType.PLATFORM;
import static org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.NODE_LABEL;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.snapshot.Snapshot;
import io.prometheus.client.Collector;
import io.prometheus.client.CollectorRegistry;
import io.prometheus.client.Gauge;
import java.util.Objects;
import org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.AdapterType;
import org.hiero.consensus.model.node.NodeId;

/**
 * Adapter that synchronizes a {@link Metric} with a single value of {@link Metric#getDataType() type} {@code boolean}
 * with the corresponding Prometheus {@link Collector}.
 */
public class BooleanAdapter extends AbstractMetricAdapter {

    private static final double TRUE_VALUE = 1.0;

    private static final double FALSE_VALUE = 0.0;

    private final Gauge gauge;

    /**
     * Constructor of {@code BooleanAdapter}.
     *
     * @param registry
     * 		The {@link CollectorRegistry} with which the Prometheus {@link Collector} should be registered
     * @param metric
     * 		The {@link Metric} which value should be reported to Prometheus
     * @param adapterType
     * 		Scope of the {@link Metric}, either {@link AdapterType#GLOBAL} or {@link AdapterType#PLATFORM}
     * @throws NullPointerException if any of the following parameters are {@code null}.
     *     <ul>
     *       <li>{@code registry}</li>
     *       <li>{@code metric}</li>
     *     </ul>
     */
    public BooleanAdapter(final CollectorRegistry registry, final Metric metric, final AdapterType adapterType) {
        super(adapterType, metric, false);
        Objects.requireNonNull(registry, "registry must not be null");
        Objects.requireNonNull(metric, "metric must not be null");
        final Gauge.Builder builder = assignCommonValues(new Gauge.Builder());
        if (adapterType == PLATFORM) {
            builder.labelNames(NODE_LABEL);
        }
        this.gauge = builder.register(registry);
    }

    @Override
    public void update(final Snapshot snapshot, final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregister(final CollectorRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
