// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.builder;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static com.swirlds.platform.builder.ConsensusModuleBuilder.createModule;
import static com.swirlds.platform.builder.PlatformBuildConstants.DEFAULT_SETTINGS_FILE_NAME;
import static com.swirlds.platform.builder.internal.StaticPlatformBuilder.doStaticSetup;
import static com.swirlds.platform.config.internal.PlatformConfigUtils.checkConfiguration;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.file.FileUtils.getAbsolutePath;
import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import static org.hiero.consensus.platformstate.PlatformStateUtils.isInFreezePeriod;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.common.notification.NotificationEngine;
import com.swirlds.component.framework.WiringConfig;
import com.swirlds.component.framework.model.WiringModel;
import com.swirlds.component.framework.model.WiringModelBuilder;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.SwirldsPlatform;
import com.swirlds.platform.metrics.PlatformMetricsConfig;
import com.swirlds.platform.scratchpad.Scratchpad;
import com.swirlds.platform.state.ConsensusStateEventHandler;
import com.swirlds.platform.state.iss.IssScratchpad;
import com.swirlds.platform.state.nexus.LockFreeStateNexus;
import com.swirlds.platform.state.nexus.SignedStateNexus;
import com.swirlds.platform.system.Platform;
import com.swirlds.platform.wiring.PlatformComponents;
import com.swirlds.platform.wiring.PlatformCoordinator;
import com.swirlds.platform.wiring.PlatformWiring;
import com.swirlds.state.StateLifecycleManager;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.lang.Thread.UncaughtExceptionHandler;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.concurrent.BlockingResourceProvider;
import org.hiero.base.concurrent.ExecutorFactory;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.Signature;
import org.hiero.consensus.crypto.PlatformSigner;
import org.hiero.consensus.event.DefaultIntakeEventCounter;
import org.hiero.consensus.event.IntakeEventCounter;
import org.hiero.consensus.event.NoOpIntakeEventCounter;
import org.hiero.consensus.event.creator.EventCreatorModule;
import org.hiero.consensus.event.intake.EventIntakeModule;
import org.hiero.consensus.gossip.GossipModule;
import org.hiero.consensus.gossip.ReservedSignedStateResult;
import org.hiero.consensus.gossip.config.SyncConfig;
import org.hiero.consensus.hashgraph.HashgraphModule;
import org.hiero.consensus.metrics.statistics.EventPipelineTracker;
import org.hiero.consensus.model.event.EventOrigin;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.node.KeysAndCerts;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.monitoring.FallenBehindMonitor;
import org.hiero.consensus.pces.PcesModule;
import org.hiero.consensus.roster.RosterHistory;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * Builds a {@link SwirldsPlatform} instance.
 */
public final class PlatformBuilder {

    private static final Logger logger = LogManager.getLogger(PlatformBuilder.class);

    private final String appName;

    private final SemanticVersion softwareVersion;

    private final ReservedSignedState initialState;

    private final ConsensusStateEventHandler consensusStateEventHandler;

    private final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager;

    private final NodeId selfId;

    private final String swirldName;

    private Configuration configuration;

    private ExecutorFactory executorFactory;

    private EventCreatorModule eventCreatorModule;

    private EventIntakeModule eventIntakeModule;

    private HashgraphModule hashgraphModule;

    private PcesModule pcesModule;

    private GossipModule gossipModule;

    private long transactionOffsetNanos;

    private static final UncaughtExceptionHandler DEFAULT_UNCAUGHT_EXCEPTION_HANDLER = (t, e) -> logger.error(EXCEPTION.getMarker(), "Uncaught exception on thread {}: {}", t, e);

    /**
     * A RosterHistory that allows one to lookup a roster for a given round, or get the active/previous roster.
     */
    private RosterHistory rosterHistory;

    /**
     * A consensusEventStreamName for DefaultConsensusEventStream. See javadoc and comments in
     * AddressBookUtils.formatConsensusEventStreamName() for more details.
     */
    private final String consensusEventStreamName;

    /**
     * This node's cryptographic keys.
     */
    private KeysAndCerts keysAndCerts;

    /**
     * The path to the settings file (i.e. the file with the optional settings).
     */
    private final Path settingsPath = getAbsolutePath(DEFAULT_SETTINGS_FILE_NAME);

    /**
     * The wiring model to use for this platform.
     */
    private WiringModel model;

    /**
     * The supplier of cryptographically secure random number generators.
     */
    private Supplier<SecureRandom> secureRandomSupplier;

    /**
     * The platform context for this platform.
     */
    private PlatformContext platformContext;

    private Consumer<PlatformEvent> preconsensusEventConsumer;

    private Consumer<ConsensusSnapshot> snapshotOverrideConsumer;

    private Consumer<PlatformEvent> staleEventConsumer;

    private ExecutionLayer execution;

    /**
     * False if this builder has not yet been used to build a platform (or platform component builder), true if it has.
     */
    private boolean used;

    @NonNull
    public static PlatformBuilder create(@NonNull final String appName, @NonNull final String swirldName, @NonNull final SemanticVersion softwareVersion, @NonNull final ReservedSignedState initialState, @NonNull final ConsensusStateEventHandler consensusStateEventHandler, @NonNull final NodeId selfId, @NonNull final String consensusEventStreamName, @NonNull final RosterHistory rosterHistory, @NonNull final StateLifecycleManager stateLifecycleManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor.
     *
     * @param appName the name of the application, currently used for deciding where to store states on disk
     * @param swirldName the name of the swirld, currently used for deciding where to store states on disk
     * @param softwareVersion the software version of the application
     * @param initialState the genesis state supplied by application
     * @param consensusStateEventHandler the state lifecycle events handler
     * @param selfId the ID of this node
     * @param consensusEventStreamName a part of the name of the directory where the consensus event stream is written
     * @param rosterHistory the roster history provided by the application to use at startup
     * @param stateLifecycleManager the state lifecycle manager, used to instantiate the state object from a {@link com.swirlds.virtualmap.VirtualMap} and manage the state lifecycle
     */
    private PlatformBuilder(@NonNull final String appName, @NonNull final String swirldName, @NonNull final SemanticVersion softwareVersion, @NonNull final ReservedSignedState initialState, @NonNull final ConsensusStateEventHandler consensusStateEventHandler, @NonNull final NodeId selfId, @NonNull final String consensusEventStreamName, @NonNull final RosterHistory rosterHistory, @NonNull final StateLifecycleManager stateLifecycleManager) {
        this.appName = requireNonNull(appName);
        this.swirldName = requireNonNull(swirldName);
        this.softwareVersion = requireNonNull(softwareVersion);
        this.initialState = requireNonNull(initialState);
        this.consensusStateEventHandler = requireNonNull(consensusStateEventHandler);
        this.selfId = requireNonNull(selfId);
        this.consensusEventStreamName = requireNonNull(consensusEventStreamName);
        this.rosterHistory = requireNonNull(rosterHistory);
        this.stateLifecycleManager = requireNonNull(stateLifecycleManager);
    }

    @NonNull
    public PlatformBuilder withConfiguration(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withStaleEventCallback(@NonNull final Consumer<PlatformEvent> staleEventConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withExecutionLayer(@NonNull final ExecutionLayer execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withKeysAndCerts(@NonNull final KeysAndCerts keysAndCerts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PlatformBuilder withModel(@NonNull final WiringModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withSecureRandomSupplier(@NonNull final Supplier<SecureRandom> secureRandomSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withPlatformContext(@NonNull final PlatformContext platformContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withEventCreatorModule(@NonNull final EventCreatorModule eventCreatorModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initializeEventCreatorModule() {
        eventCreatorModule.initialize(model, platformContext.getConfiguration(), platformContext.getMetrics(), platformContext.getTime(), secureRandomSupplier.get(), keysAndCerts, rosterHistory.getCurrentRoster(), selfId, execution, execution);
    }

    @NonNull
    public PlatformBuilder withHashgraphModule(@NonNull final HashgraphModule hashgraphModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initializeHashgraphModule(@Nullable final EventPipelineTracker pipelineTracker) {
        hashgraphModule.initialize(model, platformContext.getConfiguration(), platformContext.getMetrics(), platformContext.getTime(), rosterHistory.getCurrentRoster(), selfId, instant -> isInFreezePeriod(instant, stateLifecycleManager.getMutableState()), pipelineTracker, transactionOffsetNanos);
    }

    @NonNull
    public PlatformBuilder withEventIntakeModule(@NonNull final EventIntakeModule eventIntakeModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initializeEventIntakeModule(@NonNull final IntakeEventCounter intakeEventCounter, @Nullable final EventPipelineTracker pipelineTracker) {
        eventIntakeModule.initialize(model, platformContext.getConfiguration(), platformContext.getMetrics(), platformContext.getTime(), rosterHistory, intakeEventCounter, execution.getTransactionLimits(), pipelineTracker);
    }

    private void initializePcesModule(@NonNull final PlatformCoordinator platformCoordinator, @NonNull final Supplier<ReservedSignedState> latestStateSupplier, @Nullable final EventPipelineTracker pipelineTracker) {
        pcesModule.initialize(model, platformContext.getConfiguration(), platformContext.getMetrics(), platformContext.getTime(), selfId, platformContext.getRecycleBin(), platformContext.getFileSystemManager(), initialState.get().getRound(), platformCoordinator::flushIntakePipeline, platformCoordinator::flushTransactionHandler, latestStateSupplier, platformCoordinator::submitStatusAction, platformCoordinator::flushStateHasher, platformCoordinator::signalEndOfPcesReplay, pipelineTracker);
    }

    @NonNull
    public PlatformBuilder withGossipModule(@NonNull final GossipModule gossipModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformBuilder withTransactionOffsetNanos(final long transactionOffsetNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initializeGossipModule(@NonNull final IntakeEventCounter intakeEventCounter, @NonNull final AtomicReference<Supplier<ReservedSignedState>> getLatestCompleteStateReference, @NonNull final BlockingResourceProvider<ReservedSignedStateResult> reservedSignedStateResultPromise, @NonNull final FallenBehindMonitor fallenBehindMonitor) {
        if (this.gossipModule == null) {
            this.gossipModule = createModule(GossipModule.class, configuration);
        }
        gossipModule.initialize(model, platformContext.getConfiguration(), platformContext.getMetrics(), platformContext.getTime(), keysAndCerts, rosterHistory.getCurrentRoster(), selfId, softwareVersion, intakeEventCounter, () -> getLatestCompleteStateReference.get().get(), reservedSignedStateResultPromise, fallenBehindMonitor, stateLifecycleManager);
    }

    /**
     * Throw an exception if this builder has been used to build a platform or a platform factory.
     */
    private void throwIfAlreadyUsed() {
        if (used) {
            throw new IllegalStateException("PlatformBuilder has already been used");
        }
    }

    @NonNull
    public PlatformComponentBuilder buildComponentBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Platform build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
