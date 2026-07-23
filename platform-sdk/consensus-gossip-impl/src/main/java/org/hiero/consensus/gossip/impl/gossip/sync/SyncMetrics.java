// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.sync;

import static com.swirlds.metrics.api.FloatFormats.FORMAT_10_0;
import static com.swirlds.metrics.api.FloatFormats.FORMAT_10_3;
import static com.swirlds.metrics.api.FloatFormats.FORMAT_15_3;
import static com.swirlds.metrics.api.FloatFormats.FORMAT_8_1;
import static com.swirlds.metrics.api.Metrics.INTERNAL_CATEGORY;
import static com.swirlds.metrics.api.Metrics.PLATFORM_CATEGORY;
import com.swirlds.base.time.Time;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.hiero.consensus.concurrent.framework.queue.MeasuredBlockingQueue;
import org.hiero.consensus.concurrent.framework.queue.MeasuredBlockingQueue.Config;
import org.hiero.consensus.gossip.impl.gossip.shadowgraph.ShadowgraphSynchronizer;
import org.hiero.consensus.gossip.impl.gossip.shadowgraph.SyncPhase;
import org.hiero.consensus.gossip.impl.gossip.shadowgraph.SyncResult;
import org.hiero.consensus.gossip.impl.network.PeerInfo;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.metrics.extensions.CountPerSecond;
import org.hiero.consensus.metrics.extensions.PhaseTimer;
import org.hiero.consensus.metrics.extensions.PhaseTimerBuilder;
import org.hiero.consensus.metrics.statistics.AverageAndMax;
import org.hiero.consensus.metrics.statistics.AverageStat;
import org.hiero.consensus.metrics.statistics.MaxStat;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;

/**
 * Interface to update relevant sync statistics
 */
public class SyncMetrics {

    private static final RunningAverageMetric.Config TIPS_PER_SYNC_CONFIG = new RunningAverageMetric.Config(INTERNAL_CATEGORY, "tips_per_sync").withDescription("the average number of tips per sync at the start of each sync").withFormat(FORMAT_15_3);

    private static final CountPerSecond.Config INCOMING_SYNC_REQUESTS_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "incomingSyncRequests_per_sec").withDescription("Incoming sync requests received per second");

    private final CountPerSecond incomingSyncRequestsPerSec;

    private static final CountPerSecond.Config ACCEPTED_SYNC_REQUESTS_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "acceptedSyncRequests_per_sec").withDescription("Incoming sync requests accepted per second");

    private final CountPerSecond acceptedSyncRequestsPerSec;

    private static final CountPerSecond.Config OUTGOING_SYNC_REQUESTS_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "outgoingSyncRequests_per_sec").withDescription("Outgoing sync requests sent per second");

    private final CountPerSecond outgoingSyncRequestsPerSec;

    private static final CountPerSecond.Config SYNCS_PER_SECOND_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "syncs_per_sec").withDescription("Total number of syncs completed per second");

    private final CountPerSecond syncsPerSec;

    private static final CountPerSecond.Config CALL_SYNCS_PER_SECOND_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "sync_per_secC").withDescription("(call syncs) syncs completed per second initiated by this member");

    private final CountPerSecond callSyncsPerSecond;

    private static final CountPerSecond.Config REC_SYNCS_PER_SECOND_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "sync_per_secR").withDescription("(receive syncs) syncs completed per second initiated by other member");

    private final CountPerSecond recSyncsPerSecond;

    private static final RunningAverageMetric.Config SYNC_FILTER_TIME_CONFIG = new RunningAverageMetric.Config(PLATFORM_CATEGORY, "syncFilterTime").withDescription("the average time spent filtering events during a sync").withUnit("nanoseconds");

    private static final CountPerSecond.Config DO_NOT_SYNC_PLATFORM_STATUS = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncPlatformStatus").withUnit("hz").withDescription("Number of times per second we do not sync because the platform status doesn't permit it");

    private final CountPerSecond doNoSyncPlatformStatus;

    private static final CountPerSecond.Config DO_NOT_SYNC_COOLDOWN_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncCooldown").withUnit("hz").withDescription("Number of times per second we do not sync because we are in sync cooldown");

    private final CountPerSecond doNotSyncCooldown;

    private static final CountPerSecond.Config DO_NOT_SYNC_HALTED_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncHalted").withUnit("hz").withDescription("Number of times per second we do not sync because gossip is halted");

    private final CountPerSecond doNotSyncHalted;

    private static final CountPerSecond.Config DO_NOT_SYNC_FALLEN_BEHIND_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncFallenBehind").withUnit("hz").withDescription("Number of times per second we do not sync because we have fallen behind");

    private final CountPerSecond doNotSyncFallenBehind;

    private static final CountPerSecond.Config DO_NOT_SYNC_PEER_FALLEN_BEHIND_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncRemoteFallenBehind").withUnit("hz").withDescription("Number of times per second we do not sync because peer node has fallen behind");

    private final CountPerSecond doNotSyncPeerFallenBehind;

    private static final CountPerSecond.Config DO_NOT_SYNC_PEER_PROCESSING_EVENTS_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncRemoteProcessingEvents").withUnit("hz").withDescription("Number of times per second we do not initiate sync because peer node is still processing our events");

    private final CountPerSecond doNotSyncPeerProcessingEvents;

    private static final CountPerSecond.Config DO_NOT_SYNC_ALREADY_STARTED_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncAlreadyStarted").withUnit("hz").withDescription("Number of times per second we do not sync because we have already started sync");

    private final CountPerSecond doNotSyncAlreadyStarted;

    private static final CountPerSecond.Config DO_NOT_SYNC_NO_PERMITS_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncNoPermits").withUnit("hz").withDescription("Number of times per second we do not sync because we have no permits");

    private final CountPerSecond doNotSyncNoPermits;

    private static final CountPerSecond.Config DO_NOT_SYNC_INTAKE_COUNTER_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncIntakeCounter").withUnit("hz").withDescription("Number of times per second we do not sync because the intake counter is too high");

    private final CountPerSecond doNotSyncIntakeCounter;

    private static final CountPerSecond.Config DO_NOT_SYNC_FAIR_SELECTOR_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "doNotSyncFairSelector").withUnit("hz").withDescription("Number of times per second we do not sync because of the fair selector");

    private final CountPerSecond doNotSyncFairSelector;

    private static final CountPerSecond.Config BROADCAST_EVENTS_SENT_COUNTER_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "broadcastEventsSent").withUnit("hz").withDescription("Number of times per second an event was considered being eligible for being sent over broadcast (once per event, not per peer)");

    private final CountPerSecond broadcastEventsSentCounter;

    private static final CountPerSecond.Config BROADCAST_EVENTS_RECEIVED_COUNTER_CONFIG = new CountPerSecond.Config(PLATFORM_CATEGORY, "broadcastEventsReceived").withUnit("hz").withDescription("Number of times per second an event was received by broadcast from the remote nodes");

    private final CountPerSecond broadcastEventsReceivedCounter;

    private final IntegerGauge.Config RPC_READ_THREAD_RUNNING_CONFIG = new IntegerGauge.Config(Metrics.PLATFORM_CATEGORY, "rpcReadThreadRunning").withDescription("number of rpc thread running in read mode");

    private final IntegerGauge.Config RPC_WRITE_THREAD_RUNNING_CONFIG = new IntegerGauge.Config(Metrics.PLATFORM_CATEGORY, "rpcWriteThreadRunning").withDescription("number of rpc thread running in write mode");

    private final IntegerGauge.Config RPC_DISPATCH_THREAD_RUNNING_CONFIG = new IntegerGauge.Config(Metrics.PLATFORM_CATEGORY, "rpcDispatchThreadRunning").withDescription("number of rpc thread running in dispatch mode");

    private final IntegerGauge.Config SYNCS_IN_PROGRESS_CONFIG = new IntegerGauge.Config(Metrics.PLATFORM_CATEGORY, "syncs_in_progress").withDescription("number of syncs running concurrently");

    private final RunningAverageMetric tipsPerSync;

    private static final IntegerGauge.Config BROADCAST_DISABLED_DUE_TO_LAG_CONFIG = new IntegerGauge.Config(Metrics.PLATFORM_CATEGORY, "broadcastDisabledDueToLag").withDescription("For how many peers broadcast is disabled due to the too large ping");

    private static final IntegerGauge.Config BROADCAST_DISABLED_DUE_TO_OVERLOAD_CONFIG = new IntegerGauge.Config(Metrics.PLATFORM_CATEGORY, "broadcastDisabledDueToOverload").withDescription("For how many peers broadcast is disabled due to the output queue being too large");

    private final IntegerGauge broadcastDisabledDueToLag;

    private final IntegerGauge broadcastDisabledDueToOverload;

    private final AverageStat syncIndicatorDiff;

    private final AverageStat eventRecRate;

    private final AverageStat knownSetSize;

    private final AverageAndMax avgEventsPerSyncSent;

    private final AverageAndMax avgEventsPerSyncRec;

    private final MaxStat multiTipsPerSync;

    private final RunningAverageMetric syncFilterTime;

    private final ConcurrentHashMap<NodeId, PhaseTimer<SyncPhase>> syncPhasePerNode = new ConcurrentHashMap<>();

    private final Metrics metrics;

    private final AverageAndMax outputQueuePollTime;

    private final Time time;

    private final IntegerGauge rpcReadThreadRunning;

    private final IntegerGauge rpcWriteThreadRunning;

    private final IntegerGauge rpcDispatchThreadRunning;

    private final IntegerGauge syncsInProgress;

    /**
     * Constructor of {@code SyncMetrics}
     *
     * @param metrics a reference to the metrics-system
     * @param time    time source for the system
     * @param peers   list of all peers to pre-create dynamic metrics
     * @throws IllegalArgumentException if {@code metrics} is {@code null}
     */
    public SyncMetrics(final Metrics metrics, final Time time, final List<PeerInfo> peers) {
        this.metrics = Objects.requireNonNull(metrics);
        this.time = Objects.requireNonNull(time);
        callSyncsPerSecond = new CountPerSecond(metrics, CALL_SYNCS_PER_SECOND_CONFIG);
        recSyncsPerSecond = new CountPerSecond(metrics, REC_SYNCS_PER_SECOND_CONFIG);
        tipsPerSync = metrics.getOrCreate(TIPS_PER_SYNC_CONFIG);
        incomingSyncRequestsPerSec = new CountPerSecond(metrics, INCOMING_SYNC_REQUESTS_CONFIG);
        acceptedSyncRequestsPerSec = new CountPerSecond(metrics, ACCEPTED_SYNC_REQUESTS_CONFIG);
        outgoingSyncRequestsPerSec = new CountPerSecond(metrics, OUTGOING_SYNC_REQUESTS_CONFIG);
        syncsPerSec = new CountPerSecond(metrics, SYNCS_PER_SECOND_CONFIG);
        syncFilterTime = metrics.getOrCreate(SYNC_FILTER_TIME_CONFIG);
        doNoSyncPlatformStatus = new CountPerSecond(metrics, DO_NOT_SYNC_PLATFORM_STATUS);
        doNotSyncCooldown = new CountPerSecond(metrics, DO_NOT_SYNC_COOLDOWN_CONFIG);
        doNotSyncHalted = new CountPerSecond(metrics, DO_NOT_SYNC_HALTED_CONFIG);
        doNotSyncFallenBehind = new CountPerSecond(metrics, DO_NOT_SYNC_FALLEN_BEHIND_CONFIG);
        doNotSyncPeerFallenBehind = new CountPerSecond(metrics, DO_NOT_SYNC_PEER_FALLEN_BEHIND_CONFIG);
        doNotSyncPeerProcessingEvents = new CountPerSecond(metrics, DO_NOT_SYNC_PEER_PROCESSING_EVENTS_CONFIG);
        doNotSyncAlreadyStarted = new CountPerSecond(metrics, DO_NOT_SYNC_ALREADY_STARTED_CONFIG);
        doNotSyncNoPermits = new CountPerSecond(metrics, DO_NOT_SYNC_NO_PERMITS_CONFIG);
        doNotSyncIntakeCounter = new CountPerSecond(metrics, DO_NOT_SYNC_INTAKE_COUNTER_CONFIG);
        doNotSyncFairSelector = new CountPerSecond(metrics, DO_NOT_SYNC_FAIR_SELECTOR_CONFIG);
        broadcastEventsSentCounter = new CountPerSecond(metrics, BROADCAST_EVENTS_SENT_COUNTER_CONFIG);
        broadcastEventsReceivedCounter = new CountPerSecond(metrics, BROADCAST_EVENTS_RECEIVED_COUNTER_CONFIG);
        rpcReadThreadRunning = metrics.getOrCreate(RPC_READ_THREAD_RUNNING_CONFIG);
        rpcWriteThreadRunning = metrics.getOrCreate(RPC_WRITE_THREAD_RUNNING_CONFIG);
        rpcDispatchThreadRunning = metrics.getOrCreate(RPC_DISPATCH_THREAD_RUNNING_CONFIG);
        syncsInProgress = metrics.getOrCreate(SYNCS_IN_PROGRESS_CONFIG);
        broadcastDisabledDueToLag = metrics.getOrCreate(BROADCAST_DISABLED_DUE_TO_LAG_CONFIG);
        broadcastDisabledDueToOverload = metrics.getOrCreate(BROADCAST_DISABLED_DUE_TO_OVERLOAD_CONFIG);
        avgEventsPerSyncSent = new AverageAndMax(metrics, PLATFORM_CATEGORY, "ev_per_syncS", "number of events sent per successful sync", FORMAT_8_1);
        avgEventsPerSyncRec = new AverageAndMax(metrics, PLATFORM_CATEGORY, "ev_per_syncR", "number of events received per successful sync", FORMAT_8_1);
        syncIndicatorDiff = new AverageStat(metrics, INTERNAL_CATEGORY, "syncIndicatorDiff", "number of ancient indicators ahead (positive) or behind (negative) when syncing", FORMAT_8_1, AverageStat.WEIGHT_VOLATILE);
        eventRecRate = new AverageStat(metrics, INTERNAL_CATEGORY, "eventRecRate", "the rate at which we receive and enqueue events in ev/sec", FORMAT_8_1, AverageStat.WEIGHT_VOLATILE);
        knownSetSize = new AverageStat(metrics, PLATFORM_CATEGORY, "knownSetSize", "the average size of the known set during a sync", FORMAT_10_3, AverageStat.WEIGHT_VOLATILE);
        multiTipsPerSync = new MaxStat(metrics, PLATFORM_CATEGORY, "multiTips_per_sync", "the number of creators that have more than one tip at the start of each sync", "%5d");
        outputQueuePollTime = new AverageAndMax(metrics, PLATFORM_CATEGORY, "rpc_output_queue_poll_time", "amount of us spent sleeping waiting for poll to happen or timeout on rpc output queue", FORMAT_10_0);
        precreateDynamicMetrics(peers);
    }

    /**
     * Out metric csv report needs all the metrics upfront to not get confused
     *
     * @param peers list of all peers to pre-create dynamic metrics
     */
    private void precreateDynamicMetrics(final List<PeerInfo> peers) {
        for (final PeerInfo peer : peers) {
            final NodeId nodeId = peer.nodeId();
            reportSyncPhase(nodeId, SyncPhase.OUTSIDE_OF_RPC);
        }
    }

    public void eventWindow(@NonNull final EventWindow self, @NonNull final EventWindow other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void eventsReceived(final long nanosStart, final int numberReceived) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void knownSetSize(final int knownSetSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void syncDone(final SyncResult info, @Nullable final Boolean usedOutgoingConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateMultiTipsPerSync(final int multiTipCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTipsPerSync(final int tipCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incomingSyncRequestReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void acceptedSyncRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void outgoingSyncRequestSent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordSyncFilterTime(final long nanoseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncPlatformStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncCooldown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncHalted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncFallenBehind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncPeerFallenBehind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncPeerProcessingEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncAlreadyStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncNoPermits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncIntakeCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doNotSyncFairSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void broadcastEventSent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void broadcastEventReceived() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void outputQueuePollTime(final long nanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SyncPhase reportSyncPhase(@NonNull final NodeId node, @NonNull final SyncPhase syncPhase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rpcReadThreadRunning(final int change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rpcWriteThreadRunning(final int change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void rpcDispatchThreadRunning(final int change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void syncStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void syncFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> BlockingQueue<T> createMeasuredQueue(@NonNull final String name, @NonNull final LinkedBlockingQueue<T> underlyingQueue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disabledBroadcastDueToLag(final boolean disabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disabledBroadcastDueToOverload(final boolean disabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
