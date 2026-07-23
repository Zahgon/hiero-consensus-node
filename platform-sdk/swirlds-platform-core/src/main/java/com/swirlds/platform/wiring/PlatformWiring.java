// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.wiring;

import static com.swirlds.component.framework.wires.SolderType.INJECT;
import static com.swirlds.component.framework.wires.SolderType.OFFER;
import com.hedera.hapi.platform.event.StateSignatureTransaction;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.component.framework.component.ComponentWiring;
import com.swirlds.component.framework.transformers.WireFilter;
import com.swirlds.component.framework.wires.output.OutputWire;
import com.swirlds.platform.builder.ApplicationCallbacks;
import com.swirlds.platform.builder.ExecutionLayer;
import com.swirlds.platform.components.AppNotifier;
import com.swirlds.platform.components.EventWindowManager;
import com.swirlds.platform.components.SavedStateController;
import com.swirlds.platform.event.branching.BranchDetector;
import com.swirlds.platform.event.branching.BranchReporter;
import com.swirlds.platform.eventhandling.StateWithHashComplexity;
import com.swirlds.platform.eventhandling.TransactionHandler;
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
import com.swirlds.platform.system.state.notifications.StateHashedNotification;
import com.swirlds.platform.system.status.PlatformStatusConfig;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import java.util.Queue;
import org.hiero.consensus.event.stream.ConsensusEventStream;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.ConsensusRound;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.notification.IssNotification;
import org.hiero.consensus.model.transaction.ScopedSystemTransaction;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.StateGarbageCollector;

/**
 * Encapsulates wiring for {@link com.swirlds.platform.SwirldsPlatform}.
 */
public class PlatformWiring {

    public static void wire(@NonNull final PlatformContext platformContext, @NonNull final ExecutionLayer execution, @NonNull final PlatformComponents components, @NonNull final ApplicationCallbacks callbacks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Solder the EventWindow output to all components that need it.
     */
    private static void solderEventWindow(final PlatformComponents components) {
        final OutputWire<EventWindow> eventWindowOutputWire = components.eventWindowManagerWiring().getOutputWire();
        eventWindowOutputWire.solderTo(components.eventIntakeModule().eventWindowInputWire(), INJECT);
        eventWindowOutputWire.solderTo(components.gossipModule().eventWindowInputWire(), INJECT);
        eventWindowOutputWire.solderTo(components.pcesModule().eventWindowInputWire(), INJECT);
        eventWindowOutputWire.solderTo(components.eventCreatorModule().eventWindowInputWire(), INJECT);
        eventWindowOutputWire.solderTo(components.latestCompleteStateNexusWiring().getInputWire(LatestCompleteStateNexus::updateEventWindow));
        eventWindowOutputWire.solderTo(components.branchDetectorWiring().getInputWire(BranchDetector::updateEventWindow), INJECT);
        eventWindowOutputWire.solderTo(components.branchReporterWiring().getInputWire(BranchReporter::updateEventWindow), INJECT);
    }

    /**
     * Solder notifications into the notifier.
     */
    private static void solderNotifier(final PlatformComponents components) {
        components.stateSnapshotManagerWiring().getTransformedOutput(StateSnapshotManager::toNotification).solderTo(components.notifierWiring().getInputWire(AppNotifier::sendStateWrittenToDiskNotification), INJECT);
        final OutputWire<IssNotification> issNotificationOutputWire = components.issDetectorWiring().getSplitOutput();
        issNotificationOutputWire.solderTo(components.notifierWiring().getInputWire(AppNotifier::sendIssNotification));
        components.platformMonitorWiring().getOutputWire().solderTo(components.notifierWiring().getInputWire(AppNotifier::sendPlatformStatusChangeNotification));
    }

    /**
     * {@link ComponentWiring} objects build their input wires when you first request them. Normally that happens when
     * we are soldering things together, but there are a few wires that aren't soldered and aren't used until later in
     * the lifecycle. This method forces those wires to be built.
     */
    private static void buildUnsolderedWires(final PlatformComponents components) {
        components.notifierWiring().getInputWire(AppNotifier::sendReconnectCompleteNotification);
        components.notifierWiring().getInputWire(AppNotifier::sendPlatformStatusChangeNotification);
        components.eventWindowManagerWiring().getInputWire(EventWindowManager::updateEventWindow);
        components.stateSignatureCollectorWiring().getInputWire(StateSignatureCollector::clear);
        components.issDetectorWiring().getInputWire(IssDetector::overridingState);
        components.issDetectorWiring().getInputWire(IssDetector::signalEndOfPreconsensusReplay);
        components.stateSnapshotManagerWiring().getInputWire(StateSnapshotManager::dumpStateTask);
        components.branchDetectorWiring().getInputWire(BranchDetector::clear);
        components.branchReporterWiring().getInputWire(BranchReporter::clear);
        components.platformMonitorWiring().getInputWire(PlatformMonitor::submitStatusAction);
        components.platformMonitorWiring().getInputWire(PlatformMonitor::quiescenceCommand);
    }
}
