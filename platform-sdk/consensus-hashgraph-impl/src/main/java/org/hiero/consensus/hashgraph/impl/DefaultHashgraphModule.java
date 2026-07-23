// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.hashgraph.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.swirlds.base.time.Time;
import com.swirlds.component.framework.component.ComponentWiring;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.wires.input.InputWire;
import com.swirlds.component.framework.wires.output.OutputWire;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.consensus.hashgraph.FreezePeriodChecker;
import org.hiero.consensus.hashgraph.HashgraphModule;
import org.hiero.consensus.hashgraph.config.HashgraphWiringConfig;
import org.hiero.consensus.metrics.statistics.EventPipelineTracker;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.ConsensusRound;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.model.status.PlatformStatus;

/**
 * Default implementation of the {@link HashgraphModule}.
 */
public class DefaultHashgraphModule implements HashgraphModule {

    @Nullable
    private ComponentWiring<ConsensusEngine, ConsensusEngineOutput> consensusEngineWiring;

    @Nullable
    private OutputWire<ConsensusRound> consensusRoundOutputWire;

    @Nullable
    private OutputWire<PlatformEvent> preconsensusEventOutputWire;

    @Nullable
    private OutputWire<PlatformEvent> staleEventOutputWire;

    @Override
    public void initialize(@NonNull final WiringModel model, @NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, @NonNull final Roster roster, @NonNull final NodeId selfId, @NonNull final FreezePeriodChecker freezeChecker, @Nullable final EventPipelineTracker pipelineTracker, final long transactionOffsetNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public InputWire<PlatformEvent> eventInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public OutputWire<ConsensusRound> consensusRoundOutputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public OutputWire<PlatformEvent> preconsensusEventOutputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public OutputWire<PlatformEvent> staleEventOutputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public InputWire<PlatformStatus> platformStatusInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public InputWire<ConsensusSnapshot> consensusSnapshotInputWire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stopSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
