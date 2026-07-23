// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.metrics;

import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.node.state.roster.RosterEntry;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.roster.RosterUtils;

/**
 * Metrics for ISS events.
 */
public class IssMetrics {

    private final Roster roster;

    /**
     * The current number of nodes experiencing an ISS.
     */
    private int issCount;

    /**
     * The highest round number observed so far.
     */
    private long highestRound = Long.MIN_VALUE;

    /**
     * The metric for the current number of nodes in an ISS state.
     */
    private final IntegerGauge issCountGauge;

    /**
     * The current total weight tied up by ISS events.
     */
    private long issWeight;

    /**
     * The metric for the current weight tied up by ISS events.
     */
    private final LongGauge issWeightGage;

    /**
     * The ISS status of a node.
     */
    private static class IssStatus {

        private boolean hasIss = false;

        private long round = Long.MIN_VALUE;

        public boolean hasIss() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setHasIss(final boolean hasIss) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getRound() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setRound(final long round) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The current ISS status of nodes.
     */
    private final Map<NodeId, IssStatus> issDataByNode = new HashMap<>();

    /**
     * Constructor of {@code IssMetrics}
     *
     * @param metrics
     * 		a reference to the metrics-system
     * @param roster the active roster for this network
     * @throws IllegalArgumentException
     * 		if {@code metrics} is {@code null}
     */
    public IssMetrics(@NonNull final Metrics metrics, @NonNull final Roster roster) {
        Objects.requireNonNull(metrics, "metrics must not be null");
        this.roster = Objects.requireNonNull(roster, "roster must not be null");
        issCountGauge = metrics.getOrCreate(new IntegerGauge.Config(Metrics.INTERNAL_CATEGORY, "issCount").withDescription("the number of nodes that currently disagree with the consensus hash"));
        issWeightGage = metrics.getOrCreate(new LongGauge.Config(Metrics.INTERNAL_CATEGORY, "issWeight").withDescription("the amount of weight tied up by ISS events"));
        for (final RosterEntry node : roster.rosterEntries()) {
            issDataByNode.put(NodeId.of(node.nodeId()), new IssStatus());
        }
    }

    public int getIssCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getIssWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stateHashValidityObserver(@NonNull final Long round, @NonNull final NodeId nodeId, @NonNull final Hash nodeHash, @NonNull final Hash consensusHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void catastrophicIssObserver(final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
