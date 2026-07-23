// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gui.internal;

import static org.hiero.consensus.model.event.EventConstants.FIRST_GENERATION;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.platform.event.GossipEvent;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.hiero.consensus.hashgraph.config.ConsensusConfig;
import org.hiero.consensus.hashgraph.impl.EventImpl;
import org.hiero.consensus.hashgraph.impl.consensus.Consensus;
import org.hiero.consensus.hashgraph.impl.consensus.ConsensusImpl;
import org.hiero.consensus.hashgraph.impl.linking.ConsensusLinker;
import org.hiero.consensus.hashgraph.impl.linking.NoOpLinkerLogsAndMetrics;
import org.hiero.consensus.hashgraph.impl.metrics.NoOpConsensusMetrics;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.ConsensusRound;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.round.EventWindowUtils;

/**
 * This class is responsible for storing events utilized by the GUI.
 */
public class GuiEventStorage {

    // A note on concurrency: although all input to this class is sequential and thread safe, access to this class
    // happens asynchronously. This requires all methods to be synchronized.
    private long maxGeneration = FIRST_GENERATION;

    private final Consensus consensus;

    private final ConsensusLinker linker;

    private final Configuration configuration;

    private ConsensusRound lastConsensusRound;

    private final GuiBranchDetector branchDetector = new GuiBranchDetector();

    /**
     * Creates an empty instance
     *
     * @param configuration this node's configuration
     * @param roster the network's roster
     */
    public GuiEventStorage(@NonNull final Configuration configuration, @NonNull final Roster roster) {
        this.configuration = Objects.requireNonNull(configuration);
        this.consensus = new ConsensusImpl(configuration, Time.getCurrent(), new NoOpConsensusMetrics(), roster, 0L);
        this.linker = new ConsensusLinker(NoOpLinkerLogsAndMetrics.getInstance());
    }

    /**
     * Creates an instance with the given consensus, linker, and configuration.
     *
     * @param consensus the consensus object
     * @param linker the linker object
     * @param configuration the configuration object
     */
    public GuiEventStorage(@NonNull final Consensus consensus, @NonNull final ConsensusLinker linker, @NonNull final Configuration configuration) {
        this.consensus = consensus;
        this.linker = linker;
        this.configuration = configuration;
        maxGeneration = linker.getNonAncientEvents().stream().mapToLong(EventImpl::getNGen).max().orElse(FIRST_GENERATION);
    }

    @NonNull
    public Consensus getConsensus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void handlePreconsensusEvent(@NonNull final PlatformEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void handleSnapshotOverride(@NonNull final ConsensusSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized long getMaxGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public synchronized List<EventImpl> getNonAncientEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public synchronized ConsensusRound getLastConsensusRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Map<GossipEvent, BranchedEventMetadata> getBranchedEventsMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
