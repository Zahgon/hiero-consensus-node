// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.uptime;

import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Supplier;
import org.hiero.consensus.metrics.FunctionGauge;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.model.node.NodeId;

/**
 * Metrics that track node uptime.
 */
class UptimeMetrics {

    private static final String CATEGORY = "platform";

    private final Metrics metrics;

    /**
     * A map from node to the number of rounds since the last consensus event was observed from that node.
     */
    private final Map<NodeId, RunningAverageMetric> roundsSinceLastConsensusEvent = new HashMap<>();

    /**
     * A map from node to the number of rounds since the last judge was observed from that node.
     */
    private final Map<NodeId, RunningAverageMetric> roundsSinceLastJudge = new HashMap<>();

    private static final RunningAverageMetric.Config HEALTHY_NETWORK_FRACTION_CONFIG = new RunningAverageMetric.Config(CATEGORY, "healthyNetworkFraction").withUnit("fraction").withDescription("The fraction (out of 1.0) of the network that is alive and healthy, weighted by consensus weight.");

    private final RunningAverageMetric healthyNetworkFraction;

    private static final RunningAverageMetric.Config UPTIME_COMPUTATION_TIME = new RunningAverageMetric.Config(CATEGORY, "uptimeComputationTime").withUnit("microseconds").withDescription("The time, in microseconds, required to compute uptime information each round.");

    private final RunningAverageMetric uptimeComputationTime;

    private static final String ROUNDS_SINCE_LAST_CONSENSUS_EVENT = "roundsSinceLastConsensusEvent_";

    /**
     * Construct a new uptime metrics object.
     *
     * @param metrics     the metrics for this node
     * @param isDegraded  a supplier that returns true if this node is degraded, false otherwise
     */
    public UptimeMetrics(@NonNull final Metrics metrics, @NonNull final Supplier<Boolean> isDegraded) {
        this.metrics = Objects.requireNonNull(metrics);
        Objects.requireNonNull(isDegraded);
        healthyNetworkFraction = metrics.getOrCreate(HEALTHY_NETWORK_FRACTION_CONFIG);
        final FunctionGauge.Config<Boolean> degradedConfig = new FunctionGauge.Config<>(CATEGORY, "degraded", Boolean.class, isDegraded).withUnit("boolean").withDescription("False if this node is healthy, true if this node is degraded.");
        metrics.getOrCreate(degradedConfig);
        uptimeComputationTime = metrics.getOrCreate(UPTIME_COMPUTATION_TIME);
    }

    public void addMetricsForNode(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create the metric that tracks the number of rounds since the last consensus event was observed from a node.
     *
     * @param nodeId the id of the node
     * @return the metric
     */
    private RunningAverageMetric createRoundsSinceLastConsensusMetric(@NonNull final NodeId nodeId) {
        Objects.requireNonNull(nodeId, "nodeId must not be null");
        final RunningAverageMetric.Config roundsSinceLastConensusEventConfig = new RunningAverageMetric.Config(CATEGORY, ROUNDS_SINCE_LAST_CONSENSUS_EVENT + nodeId).withUnit("rounds").withDescription("The number of rounds since the last consensus event created by this node was observed");
        return metrics.getOrCreate(roundsSinceLastConensusEventConfig);
    }

    public void removeMetricsForNode(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RunningAverageMetric getRoundsSinceLastConsensusEventMetric(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RunningAverageMetric getRoundsSinceLastJudgeMetric(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RunningAverageMetric getHealthyNetworkFraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RunningAverageMetric getUptimeComputationTimeMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
