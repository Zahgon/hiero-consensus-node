// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.wiring;

import static com.swirlds.component.framework.schedulers.builders.TaskSchedulerConfiguration.DIRECT_THREADSAFE_CONFIGURATION;
import com.hedera.hapi.platform.event.StateSignatureTransaction;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.component.framework.component.ComponentWiring;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.platform.SwirldsPlatform;
import com.swirlds.platform.builder.PlatformComponentBuilder;
import com.swirlds.platform.components.AppNotifier;
import com.swirlds.platform.components.EventWindowManager;
import com.swirlds.platform.components.SavedStateController;
import com.swirlds.platform.event.branching.BranchDetector;
import com.swirlds.platform.event.branching.BranchReporter;
import com.swirlds.platform.eventhandling.StateWithHashComplexity;
import com.swirlds.platform.eventhandling.TransactionHandler;
import com.swirlds.platform.eventhandling.TransactionHandlerDataCounter;
import com.swirlds.platform.eventhandling.TransactionHandlerResult;
import com.swirlds.platform.eventhandling.TransactionPrehandler;
import com.swirlds.platform.state.hasher.StateHasher;
import com.swirlds.platform.state.hashlogger.HashLogger;
import com.swirlds.platform.state.iss.IssDetector;
import com.swirlds.platform.state.iss.IssHandler;
import com.swirlds.platform.state.nexus.LatestCompleteStateNexus;
import com.swirlds.platform.state.nexus.SignedStateNexus;
import com.swirlds.platform.state.signed.SignedStateSentinel;
import com.swirlds.platform.state.signed.StateSignatureCollector;
import com.swirlds.platform.state.signer.StateSigner;
import com.swirlds.platform.state.snapshot.StateSnapshotManager;
import com.swirlds.platform.system.PlatformMonitor;
import com.swirlds.platform.wiring.components.RunningEventHashOverrideWiring;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import org.hiero.consensus.event.creator.EventCreatorModule;
import org.hiero.consensus.event.intake.EventIntakeModule;
import org.hiero.consensus.event.stream.ConsensusEventStream;
import org.hiero.consensus.gossip.GossipModule;
import org.hiero.consensus.hashgraph.HashgraphModule;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.notification.IssNotification;
import org.hiero.consensus.model.state.StateSavingResult;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.model.transaction.ScopedSystemTransaction;
import org.hiero.consensus.pces.PcesModule;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.StateGarbageCollector;

/**
 * Encapsulates wiring for {@link SwirldsPlatform}.
 */
public record PlatformComponents(WiringModel model, EventCreatorModule eventCreatorModule, EventIntakeModule eventIntakeModule, PcesModule pcesModule, HashgraphModule hashgraphModule, GossipModule gossipModule, ComponentWiring<TransactionPrehandler, Queue<ScopedSystemTransaction<StateSignatureTransaction>>> applicationTransactionPrehandlerWiring, ComponentWiring<StateSignatureCollector, List<ReservedSignedState>> stateSignatureCollectorWiring, ComponentWiring<StateSnapshotManager, StateSavingResult> stateSnapshotManagerWiring, ComponentWiring<StateSigner, StateSignatureTransaction> stateSignerWiring, ComponentWiring<TransactionHandler, TransactionHandlerResult> transactionHandlerWiring, ComponentWiring<ConsensusEventStream, Void> consensusEventStreamWiring, RunningEventHashOverrideWiring runningEventHashOverrideWiring, ComponentWiring<StateHasher, ReservedSignedState> stateHasherWiring, ComponentWiring<EventWindowManager, EventWindow> eventWindowManagerWiring, ComponentWiring<IssDetector, List<IssNotification>> issDetectorWiring, ComponentWiring<IssHandler, Void> issHandlerWiring, ComponentWiring<HashLogger, Void> hashLoggerWiring, ComponentWiring<SignedStateNexus, Void> latestImmutableStateNexusWiring, ComponentWiring<LatestCompleteStateNexus, Void> latestCompleteStateNexusWiring, ComponentWiring<SavedStateController, StateWithHashComplexity> savedStateControllerWiring, ComponentWiring<AppNotifier, Void> notifierWiring, ComponentWiring<StateGarbageCollector, Void> stateGarbageCollectorWiring, ComponentWiring<SignedStateSentinel, Void> signedStateSentinelWiring, ComponentWiring<PlatformMonitor, PlatformStatus> platformMonitorWiring, ComponentWiring<BranchDetector, PlatformEvent> branchDetectorWiring, ComponentWiring<BranchReporter, Void> branchReporterWiring) {

    public void bind(@NonNull final PlatformComponentBuilder builder, @NonNull final StateSignatureCollector stateSignatureCollector, @NonNull final EventWindowManager eventWindowManager, @NonNull final SignedStateNexus latestImmutableStateNexus, @NonNull final LatestCompleteStateNexus latestCompleteStateNexus, @NonNull final SavedStateController savedStateController, @NonNull final AppNotifier notifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PlatformComponents create(@NonNull final PlatformContext platformContext, @NonNull final WiringModel model, @NonNull final EventCreatorModule eventCreatorModule, @NonNull final EventIntakeModule eventIntakeModule, @NonNull final PcesModule pcesModule, @NonNull final HashgraphModule hashgraphModule, @NonNull final GossipModule gossipModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
