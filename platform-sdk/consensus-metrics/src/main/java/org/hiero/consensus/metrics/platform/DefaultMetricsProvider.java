// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import com.sun.net.httpserver.HttpServer;
import com.swirlds.base.state.Lifecycle;
import com.swirlds.base.state.LifecyclePhase;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.utility.FileUtils;
import org.hiero.consensus.metrics.PlatformMetricsFactory;
import org.hiero.consensus.metrics.PlatformMetricsProvider;
import org.hiero.consensus.metrics.config.MetricsConfig;
import org.hiero.consensus.metrics.platform.prometheus.PrometheusConfig;
import org.hiero.consensus.metrics.platform.prometheus.PrometheusEndpoint;
import org.hiero.consensus.model.node.NodeId;

/**
 * The default implementation of {@link PlatformMetricsProvider}
 * FUTURE: Follow our naming patterns and rename to PlatformMetricsProviderImpl
 */
public class DefaultMetricsProvider implements PlatformMetricsProvider, Lifecycle {

    private static final Logger logger = LogManager.getLogger(DefaultMetricsProvider.class);

    @NonNull
    private final PlatformMetricsFactory factory;

    @NonNull
    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(getStaticThreadManager().createThreadFactory("platform-core", "MetricsThread"));

    @NonNull
    private final MetricKeyRegistry metricKeyRegistry = new MetricKeyRegistry();

    @NonNull
    private final DefaultPlatformMetrics globalMetrics;

    @NonNull
    private final ConcurrentMap<NodeId, DefaultPlatformMetrics> platformMetrics = new ConcurrentHashMap<>();

    @NonNull
    private final Map<NodeId, List<Runnable>> unsubscribers = new HashMap<>();

    @Nullable
    private final PrometheusEndpoint prometheusEndpoint;

    @NonNull
    private final SnapshotService snapshotService;

    @NonNull
    private final MetricsConfig metricsConfig;

    @NonNull
    private final Configuration configuration;

    @NonNull
    private LifecyclePhase lifecyclePhase = LifecyclePhase.NOT_STARTED;

    /**
     * Constructor of {@code DefaultMetricsProvider}
     */
    public DefaultMetricsProvider(@NonNull final Configuration configuration) {
        this.configuration = requireNonNull(configuration, "configuration must not be null");
        metricsConfig = configuration.getConfigData(MetricsConfig.class);
        final PrometheusConfig prometheusConfig = configuration.getConfigData(PrometheusConfig.class);
        factory = new PlatformMetricsFactoryImpl(metricsConfig);
        globalMetrics = new DefaultPlatformMetrics(null, metricKeyRegistry, executor, factory, metricsConfig);
        // setup SnapshotService
        snapshotService = new SnapshotService(globalMetrics, executor, metricsConfig.getMetricsSnapshotDuration());
        // setup Prometheus endpoint
        PrometheusEndpoint endpoint = null;
        if (!metricsConfig.disableMetricsOutput() && prometheusConfig.endpointEnabled()) {
            final InetSocketAddress address = new InetSocketAddress(prometheusConfig.endpointPortNumber());
            try {
                final HttpServer httpServer = HttpServer.create(address, prometheusConfig.endpointMaxBacklogAllowed());
                endpoint = new PrometheusEndpoint(httpServer);
                globalMetrics.subscribe(endpoint::handleMetricsChange);
                snapshotService.subscribe(endpoint::handleSnapshots);
            } catch (final IOException e) {
                logger.error(EXCEPTION.getMarker(), "Exception while setting up Prometheus endpoint", e);
            }
        }
        prometheusEndpoint = endpoint;
    }

    @Override
    @NonNull
    public Metrics createGlobalMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Metrics createPlatformMetrics(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removePlatformMetrics(@NonNull final NodeId nodeId) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void subscribeSnapshot(@NonNull final Consumer<? super SnapshotEvent> subscriber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public LifecyclePhase getLifecyclePhase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
