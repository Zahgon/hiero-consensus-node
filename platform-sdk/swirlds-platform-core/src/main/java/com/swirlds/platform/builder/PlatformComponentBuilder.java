// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.builder;

import static com.swirlds.platform.builder.internal.StaticPlatformBuilder.getMetricsProvider;
import static com.swirlds.platform.state.iss.IssDetector.DO_NOT_IGNORE_ROUNDS;
import static org.hiero.consensus.platformstate.PlatformStateUtils.latestFreezeRoundOf;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.component.framework.component.ComponentWiring;
import com.swirlds.platform.SwirldsPlatform;
import com.swirlds.platform.event.branching.BranchDetector;
import com.swirlds.platform.event.branching.BranchReporter;
import com.swirlds.platform.event.branching.DefaultBranchDetector;
import com.swirlds.platform.event.branching.DefaultBranchReporter;
import com.swirlds.platform.eventhandling.DefaultTransactionHandler;
import com.swirlds.platform.eventhandling.DefaultTransactionPrehandler;
import com.swirlds.platform.eventhandling.TransactionHandler;
import com.swirlds.platform.eventhandling.TransactionPrehandler;
import com.swirlds.platform.state.hasher.DefaultStateHasher;
import com.swirlds.platform.state.hasher.StateHasher;
import com.swirlds.platform.state.hashlogger.DefaultHashLogger;
import com.swirlds.platform.state.hashlogger.HashLogger;
import com.swirlds.platform.state.iss.DefaultIssDetector;
import com.swirlds.platform.state.iss.IssDetector;
import com.swirlds.platform.state.iss.IssHandler;
import com.swirlds.platform.state.iss.IssScratchpad;
import com.swirlds.platform.state.iss.internal.DefaultIssHandler;
import com.swirlds.platform.state.signed.DefaultSignedStateSentinel;
import com.swirlds.platform.state.signed.SignedStateSentinel;
import com.swirlds.platform.state.signer.DefaultStateSigner;
import com.swirlds.platform.state.signer.StateSigner;
import com.swirlds.platform.state.snapshot.DefaultStateSnapshotManager;
import com.swirlds.platform.state.snapshot.StateSnapshotManager;
import com.swirlds.platform.system.DefaultPlatformMonitor;
import com.swirlds.platform.system.Platform;
import com.swirlds.platform.system.PlatformMonitor;
import com.swirlds.platform.system.SystemExitUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;
import org.hiero.base.io.SerializableLong;
import org.hiero.consensus.crypto.PlatformSigner;
import org.hiero.consensus.event.stream.ConsensusEventStream;
import org.hiero.consensus.event.stream.DefaultConsensusEventStream;
import org.hiero.consensus.model.event.CesEvent;
import org.hiero.consensus.pces.config.PcesConfig;
import org.hiero.consensus.state.config.StateConfig;
import org.hiero.consensus.state.signed.DefaultStateGarbageCollector;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.StateGarbageCollector;

/**
 * The advanced platform builder is responsible for constructing platform components. This class is exposed so that
 * individual components can be replaced with alternate implementations.
 * <p>
 * In order to be considered a "component", an object must meet the following criteria:
 * <ul>
 *     <li>A component must not require another component as a constructor argument.</li>
 *     <li>A component's constructor should only use things from the {@link PlatformBuildingBlocks} or things derived
 *     from things from the {@link PlatformBuildingBlocks}.</li>
 *     <li>A component must not communicate with other components except through the wiring framework
 *         (with a very small number of exceptions due to tech debt that has not yet been paid off).</li>
 *     <li>A component should have an interface and at default implementation.</li>
 *     <li>A component should use {@link ComponentWiring ComponentWiring} to define
 *         wiring API.</li>
 *     <li>The order in which components are constructed should not matter.</li>
 *     <li>A component must not be a static singleton or use static stateful variables in any way.</li>
 * </ul>
 */
public class PlatformComponentBuilder {

    private final PlatformBuildingBlocks blocks;

    private StateGarbageCollector stateGarbageCollector;

    private ConsensusEventStream consensusEventStream;

    private SignedStateSentinel signedStateSentinel;

    private PlatformMonitor platformMonitor;

    private TransactionPrehandler transactionPrehandler;

    private IssDetector issDetector;

    private IssHandler issHandler;

    private StateHasher stateHasher;

    private StateSnapshotManager stateSnapshotManager;

    private HashLogger hashLogger;

    private BranchDetector branchDetector;

    private BranchReporter branchReporter;

    private StateSigner stateSigner;

    private TransactionHandler transactionHandler;

    private SwirldsPlatform swirldsPlatform;

    /**
     * False if this builder has not yet been used to build a platform (or platform component builder), true if it has.
     */
    private boolean used;

    /**
     * Constructor.
     *
     * @param blocks the build context for the platform under construction, contains all data needed to construct
     * platform components
     */
    public PlatformComponentBuilder(@NonNull final PlatformBuildingBlocks blocks) {
        this.blocks = Objects.requireNonNull(blocks);
    }

    @NonNull
    public PlatformBuildingBlocks getBuildingBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public Platform build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PlatformComponentBuilder withStateGarbageCollector(@NonNull final StateGarbageCollector stateGarbageCollector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public StateGarbageCollector buildStateGarbageCollector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withConsensusEventStream(@NonNull final ConsensusEventStream consensusEventStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public ConsensusEventStream buildConsensusEventStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withPlatformMonitor(@NonNull final PlatformMonitor platformMonitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformMonitor buildPlatformMonitor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withSignedStateSentinel(@NonNull final SignedStateSentinel signedStateSentinel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SignedStateSentinel buildSignedStateSentinel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withTransactionPrehandler(@NonNull final TransactionPrehandler transactionPrehandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TransactionPrehandler buildTransactionPrehandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withIssDetector(@NonNull final IssDetector issDetector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public IssDetector buildIssDetector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withIssHandler(@NonNull final IssHandler issHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public IssHandler buildIssHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withStateHasher(@NonNull final StateHasher stateHasher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public StateHasher buildStateHasher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withStateSnapshotManager(@NonNull final StateSnapshotManager stateSnapshotManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public StateSnapshotManager buildStateSnapshotManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withHashLogger(@NonNull final HashLogger hashLogger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public HashLogger buildHashLogger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withBranchDetector(@NonNull final BranchDetector branchDetector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BranchDetector buildBranchDetector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withBranchReporter(@NonNull final BranchReporter branchReporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public BranchReporter buildBranchReporter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PlatformComponentBuilder withStateSigner(@NonNull final StateSigner stateSigner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public StateSigner buildStateSigner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public PlatformComponentBuilder withTransactionHandler(@NonNull final TransactionHandler transactionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TransactionHandler buildTransactionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
