// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl;

import static org.hiero.consensus.model.status.PlatformStatus.REPLAYING_EVENTS;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import org.hiero.consensus.event.FutureEventBuffer;
import org.hiero.consensus.event.FutureEventBufferingOption;
import org.hiero.consensus.hashgraph.FreezePeriodChecker;
import org.hiero.consensus.hashgraph.config.ConsensusConfig;
import org.hiero.consensus.hashgraph.impl.consensus.Consensus;
import org.hiero.consensus.hashgraph.impl.consensus.ConsensusImpl;
import org.hiero.consensus.hashgraph.impl.linking.ConsensusLinker;
import org.hiero.consensus.hashgraph.impl.linking.DefaultLinkerLogsAndMetrics;
import org.hiero.consensus.hashgraph.impl.metrics.ConsensusEngineMetrics;
import org.hiero.consensus.hashgraph.impl.metrics.ConsensusMetrics;
import org.hiero.consensus.hashgraph.impl.metrics.ConsensusMetricsImpl;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.ConsensusRound;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.round.EventWindowUtils;

/**
 * The default implementation of the {@link ConsensusEngine} interface
 */
public class DefaultConsensusEngine implements ConsensusEngine {

    /**
     * Stores non-ancient events and manages linking and unlinking.
     */
    private final ConsensusLinker linker;

    /**
     * Buffers events until needed by the consensus algorithm based on their birth round
     */
    private final FutureEventBuffer futureEventBuffer;

    /**
     * Executes the hashgraph consensus algorithm.
     */
    private final Consensus consensus;

    private final int roundsNonAncient;

    private final ConsensusEngineMetrics consensusEngineMetrics;

    private final FreezeRoundController freezeRoundController;

    /**
     * Constructor
     *
     * @param configuration          the configuration
     * @param metrics                the metrics registry
     * @param time                   the time source
     * @param roster                 the current roster
     * @param selfId                 the ID of the node
     * @param freezeChecker          checks if the consensus time has reached the freeze period
     * @param transactionOffsetNanos nanoseconds to add to the first transaction's timestamp in an event
     */
    public DefaultConsensusEngine(@NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final Roster roster, @NonNull final NodeId selfId, @NonNull final FreezePeriodChecker freezeChecker, final long transactionOffsetNanos) {
        final ConsensusMetrics consensusMetrics = new ConsensusMetricsImpl(selfId, metrics);
        consensus = new ConsensusImpl(configuration, time, consensusMetrics, roster, transactionOffsetNanos);
        linker = new ConsensusLinker(new DefaultLinkerLogsAndMetrics(metrics, time));
        futureEventBuffer = new FutureEventBuffer(metrics, FutureEventBufferingOption.PENDING_CONSENSUS_ROUND, "consensus");
        roundsNonAncient = configuration.getConfigData(ConsensusConfig.class).roundsNonAncient();
        consensusEngineMetrics = new ConsensusEngineMetrics(selfId, metrics);
        this.freezeRoundController = new FreezeRoundController(freezeChecker);
    }

    @Override
    public void updatePlatformStatus(@NonNull final PlatformStatus platformStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public ConsensusEngineOutput addEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void outOfBandSnapshotUpdate(@NonNull final ConsensusSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
