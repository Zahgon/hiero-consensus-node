// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform.prometheus;

import static org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.AdapterType.GLOBAL;
import static org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.AdapterType.PLATFORM;
import static org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.NODE_LABEL;
import com.swirlds.metrics.api.Metric;
import com.swirlds.metrics.api.snapshot.Snapshot;
import io.prometheus.client.Collector;
import io.prometheus.client.CollectorRegistry;
import io.prometheus.client.Counter;
import java.util.Objects;
import org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint.AdapterType;
import org.hiero.consensus.model.node.NodeId;

/**
 * Adapter that synchronizes a {@link Counter}
 * with the corresponding Prometheus {@link Collector}.
 */
public class CounterAdapter extends AbstractMetricAdapter {

    private final Counter counter;

    /**
     * Constructor of {@code CounterAdapter}.
     *
     * @param registry
     * 		The {@link CollectorRegistry} with which the Prometheus {@link Collector} should be registered
     * @param metric
     * 		The {@link Counter} which value should be reported to Prometheus
     * @param adapterType
     * 		Scope of the {@link Counter},
     * 		either {@link AdapterType#GLOBAL} or {@link AdapterType#PLATFORM}
     * @throws NullPointerException if any of the following parameters are {@code null}.
     *     <ul>
     *       <li>{@code registry}</li>
     *       <li>{@code metric}</li>
     *     </ul>
     */
    public CounterAdapter(final CollectorRegistry registry, final Metric metric, final AdapterType adapterType) {
        super(adapterType, metric);
        Objects.requireNonNull(registry, "registry must not be null");
        Objects.requireNonNull(metric, "metric must not be null");
        final Counter.Builder builder = super.assignCommonValues(new Counter.Builder()).withoutExemplars();
        if (adapterType == PLATFORM) {
            builder.labelNames(NODE_LABEL);
        }
        this.counter = builder.register(registry);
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
