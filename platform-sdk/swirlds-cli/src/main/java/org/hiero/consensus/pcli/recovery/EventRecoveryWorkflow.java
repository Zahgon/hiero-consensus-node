// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.pcli.recovery;

import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static com.swirlds.platform.eventhandling.DefaultTransactionPrehandler.NO_OP_CONSUMER;
import static com.swirlds.platform.util.BootstrapUtils.setupConstructableRegistry;
import static org.hiero.consensus.model.PbjConverters.toPbjTimestamp;
import static org.hiero.consensus.platformstate.PlatformStateUtils.bulkUpdateOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.consensusTimestampOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.creationSoftwareVersionOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.freezeTimeOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.legacyRunningEventHashOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.updateLastFrozenTime;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.hapi.platform.state.JudgeId;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import com.hedera.pbj.runtime.ParseException;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.common.notification.NotificationEngine;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.recovery.internal.EventStreamRoundIterator;
import com.swirlds.platform.recovery.internal.StreamedRound;
import com.swirlds.platform.state.ConsensusStateEventHandler;
import com.swirlds.platform.state.snapshot.DeserializedSignedState;
import com.swirlds.platform.state.snapshot.SignedStateFileReader;
import com.swirlds.platform.state.snapshot.SignedStateFileWriter;
import com.swirlds.platform.system.InitTrigger;
import com.swirlds.platform.system.SwirldMain;
import com.swirlds.platform.system.state.notifications.NewRecoveredStateListener;
import com.swirlds.platform.system.state.notifications.NewRecoveredStateNotification;
import com.swirlds.platform.util.HederaUtils;
import com.swirlds.state.StateLifecycleManager;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.state.merkle.VirtualMapStateLifecycleManager;
import com.swirlds.virtualmap.VirtualMap;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.LongStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.CompareTo;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.Hash;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.crypto.DefaultEventHasher;
import org.hiero.consensus.event.stream.RunningHashCalculatorForStream;
import org.hiero.consensus.hashgraph.config.ConsensusConfig;
import org.hiero.consensus.hashgraph.impl.consensus.Consensus;
import org.hiero.consensus.hashgraph.impl.consensus.ConsensusUtils;
import org.hiero.consensus.io.IOIterator;
import org.hiero.consensus.model.event.CesEvent;
import org.hiero.consensus.model.event.ConsensusEvent;
import org.hiero.consensus.model.event.PlatformEvent;
import org.hiero.consensus.model.hashgraph.Round;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.pces.config.PcesConfig;
import org.hiero.consensus.pces.config.PcesFileWriterType;
import org.hiero.consensus.pces.impl.common.PcesFile;
import org.hiero.consensus.pces.impl.common.PcesMutableFile;
import org.hiero.consensus.round.RoundCalculationUtils;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.SignedState;

/**
 * Handles the event stream recovery workflow.
 */
public final class EventRecoveryWorkflow {

    private static final Logger logger = LogManager.getLogger(EventRecoveryWorkflow.class);

    private EventRecoveryWorkflow() {
    }

    public static void recoverState(@NonNull final PlatformContext platformContext, @NonNull final Path signedStateDir, @NonNull final Path eventStreamDirectory, @NonNull final Boolean allowPartialRounds, @NonNull final Long finalRound, @NonNull final Path resultingStateDirectory, @NonNull final NodeId selfId, final boolean loadSigningKeys, final long transactionOffsetNanos) throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Send a notification that the recovered state has been calculated.
     *
     * @param notificationEngine the notification engine used to dispatch the notification
     * @param recoveredState     the recovered state
     */
    private static void notifyStateRecovered(final NotificationEngine notificationEngine, final SignedState recoveredState) {
        final NewRecoveredStateNotification notification = new NewRecoveredStateNotification(recoveredState.getState(), recoveredState.getRound(), recoveredState.getConsensusTimestamp());
        notificationEngine.dispatch(NewRecoveredStateListener.class, notification);
    }

    @NonNull
    public static RecoveredState reapplyTransactions(@NonNull final PlatformContext platformContext, @NonNull final ReservedSignedState initialSignedState, @NonNull final SwirldMain appMain, @NonNull final IOIterator<StreamedRound> roundIterator, final long finalRound, @NonNull final NodeId selfId, final boolean loadSigningKeys) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ReservedSignedState ensureMutableState(@NonNull final ReservedSignedState initialSignedState, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager, @NonNull final Configuration configuration) {
        final SignedState signedState = initialSignedState.get();
        final SignedState mutableSignedState = new SignedState(configuration, CryptoUtils::verifySignature, stateLifecycleManager.getMutableState(), "EventRecoveryWorkflow.ensureMutableState()", signedState.isFreezeState(), false, signedState.isPcesRound());
        mutableSignedState.setSigSet(signedState.getSigSet().copy());
        initialSignedState.close();
        return mutableSignedState.reserve("EventRecoveryWorkflow.ensureMutableState()");
    }

    /**
     * Apply a single round and generate a new state. The previous state is released.
     *
     * @param platformContext the current context
     * @param stateLifecycleManager the state lifecycle manager used to manage the states
     * @param round           the next round
     * @return the resulting signed state
     */
    private static ReservedSignedState handleNextRound(@NonNull final ConsensusStateEventHandler consensusStateEventHandler, @NonNull final PlatformContext platformContext, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager, @NonNull final StreamedRound round) {
        final Instant currentRoundTimestamp = getRoundTimestamp(round);
        final VirtualMapState newState = stateLifecycleManager.copyMutableState();
        final VirtualMapState latestImmutableState = stateLifecycleManager.getLatestImmutableState();
        final PlatformEvent lastEvent = ((CesEvent) getLastEvent(round)).getPlatformEvent();
        final ConsensusConfig config = platformContext.getConfiguration().getConfigData(ConsensusConfig.class);
        new DefaultEventHasher().hashEvent(lastEvent);
        bulkUpdateOf(newState, v -> {
            v.setRound(round.getRoundNum());
            v.setLegacyRunningEventHash(getHashEventsCons(legacyRunningEventHashOf(newState), round));
            v.setConsensusTimestamp(currentRoundTimestamp);
            v.setSnapshot(generateSyntheticSnapshot(round.getRoundNum(), lastEvent.getConsensusOrder(), currentRoundTimestamp, config, lastEvent));
            v.setCreationSoftwareVersion(creationSoftwareVersionOf(latestImmutableState));
        });
        applyTransactions(consensusStateEventHandler, latestImmutableState, newState, round);
        final boolean isFreezeState = isFreezeState(consensusTimestampOf(latestImmutableState), currentRoundTimestamp, freezeTimeOf(newState));
        if (isFreezeState) {
            updateLastFrozenTime(newState);
        }
        final SignedState signedState = new SignedState(platformContext.getConfiguration(), CryptoUtils::verifySignature, newState, "EventRecoveryWorkflow.handleNextRound()", isFreezeState, false, false);
        final ReservedSignedState reservedSignedState = signedState.reserve("recovery");
        return reservedSignedState;
    }

    static Hash getHashEventsCons(final Hash previousRunningHash, final StreamedRound round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Instant getRoundTimestamp(final Round round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ConsensusEvent getLastEvent(final Round round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void applyTransactions(final ConsensusStateEventHandler consensusStateEventHandler, final VirtualMapState immutableState, final VirtualMapState mutableState, final Round round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isFreezeState(final Instant previousRoundTimestamp, final Instant currentRoundTimestamp, final Instant freezeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate a {@link ConsensusSnapshot} based on the supplied data. This snapshot is not the result of consensus
     * but is instead generated to be used as a starting point for consensus. The snapshot will contain a single
     * judge whose generation will be almost ancient. All events older than the judge will be considered ancient.
     * The judge is the only event needed to continue consensus operations. Once the judge is added to
     * {@link Consensus}, it will be marked as already having reached consensus beforehand, so it
     * will not reach consensus again.
     *
     * @param round              the round of the snapshot
     * @param lastConsensusOrder the last consensus order of all events that have reached consensus
     * @param roundTimestamp     the timestamp of the round
     * @param config             the consensus configuration
     * @param judge              the judge event
     * @return the synthetic snapshot
     */
    @NonNull
    private static ConsensusSnapshot generateSyntheticSnapshot(final long round, final long lastConsensusOrder, @NonNull final Instant roundTimestamp, @NonNull final ConsensusConfig config, @NonNull final PlatformEvent judge) {
        final List<MinimumJudgeInfo> minimumJudgeInfos = LongStream.range(RoundCalculationUtils.getOldestNonAncientRound(config.roundsNonAncient(), round), round + 1).mapToObj(r -> new MinimumJudgeInfo(r, judge.getBirthRound())).toList();
        return ConsensusSnapshot.newBuilder().round(round).judgeIds(List.of(JudgeId.newBuilder().creatorId(judge.getCreatorId().id()).judgeHash(judge.getHash().getBytes()).build())).minimumJudgeInfoList(minimumJudgeInfos).nextConsensusNumber(lastConsensusOrder + 1).consensusTimestamp(toPbjTimestamp(ConsensusUtils.calcMinTimestampForNextEvent(roundTimestamp))).build();
    }
}
