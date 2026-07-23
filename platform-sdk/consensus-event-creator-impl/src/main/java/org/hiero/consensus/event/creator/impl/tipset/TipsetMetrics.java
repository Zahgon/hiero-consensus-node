// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.event.creator.impl.tipset;

import static com.swirlds.metrics.api.FloatFormats.FORMAT_4_2;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.metrics.SpeedometerMetric;
import org.hiero.consensus.metrics.statistics.AverageStat;
import org.hiero.consensus.model.node.NodeId;

/**
 * Encapsulates metrics for the tipset event creator.
 */
public class TipsetMetrics {

    private static final RunningAverageMetric.Config TIPSET_ADVANCEMENT_CONFIG = new RunningAverageMetric.Config("platform", "tipsetAdvancement").withDescription("The score, based on tipset advancement weight, of each new event created by this " + "node. A score of 0.0 means the an event has zero advancement weight, while a score " + "of 1.0 means that the event had the maximum possible advancement weight.");

    private final RunningAverageMetric tipsetAdvancementMetric;

    private static final RunningAverageMetric.Config SELFISHNESS_CONFIG = new RunningAverageMetric.Config("platform", "selfishness").withDescription("The score, based on tipset advancements, of how much this node is being selfish. " + "Selfishness is defined as refusing to use another node's events as other parents.");

    private final RunningAverageMetric selfishnessMetric;

    private final Map<NodeId, SpeedometerMetric> tipsetParentMetrics = new HashMap<>();

    private final Map<NodeId, SpeedometerMetric> pityParentMetrics = new HashMap<>();

    private final AverageStat mopMetric;

    /**
     * Create metrics for the tipset event creator.
     *
     * @param metrics the metrics instance to use
     * @param roster  the roster of nodes in the network
     */
    public TipsetMetrics(@NonNull final Metrics metrics, @NonNull final Roster roster) {
        tipsetAdvancementMetric = metrics.getOrCreate(TIPSET_ADVANCEMENT_CONFIG);
        selfishnessMetric = metrics.getOrCreate(SELFISHNESS_CONFIG);
        mopMetric = new AverageStat(metrics, "platform", "createdEventParents", "Amount of parents newly created events have", FORMAT_4_2, AverageStat.WEIGHT_VOLATILE);
        for (final RosterEntry address : roster.rosterEntries()) {
            final NodeId nodeId = NodeId.of(address.nodeId());
            final SpeedometerMetric.Config parentConfig = new SpeedometerMetric.Config("platform", "tipsetParent" + nodeId.id()).withDescription("Cycled when an event from that node is used as a " + "parent because it optimized the tipset advancement weight.");
            final SpeedometerMetric parentMetric = metrics.getOrCreate(parentConfig);
            tipsetParentMetrics.put(nodeId, parentMetric);
            final SpeedometerMetric.Config pityParentConfig = new SpeedometerMetric.Config("platform", "pityParent" + nodeId.id()).withDescription("Cycled when an event from that node is used as a " + "parent without consideration of tipset advancement weight optimization " + "(i.e. taking 'pity' on a node that isn't getting its events chosen as parents).");
            final SpeedometerMetric pityParentMetric = metrics.getOrCreate(pityParentConfig);
            pityParentMetrics.put(nodeId, pityParentMetric);
        }
    }

    @NonNull
    public RunningAverageMetric getTipsetAdvancementMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public RunningAverageMetric getSelfishnessMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SpeedometerMetric getTipsetParentMetric(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SpeedometerMetric getPityParentMetric(@NonNull final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public AverageStat getMopMetric() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
