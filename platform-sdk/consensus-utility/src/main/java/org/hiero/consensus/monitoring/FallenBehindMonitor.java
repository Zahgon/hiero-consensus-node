// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.monitoring;

import static com.swirlds.metrics.api.Metrics.INTERNAL_CATEGORY;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.roster.Roster;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.concurrent.GuardedBy;
import org.hiero.consensus.config.FallenBehindConfig;
import org.hiero.consensus.metrics.FunctionGauge;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.node.NodeId;

/**
 * Detects when this node has fallen behind the network.
 * <p>This monitor tracks reports from peer nodes by comparing event windows' ancient and
 * expired thresholds. When the number of reporting peers exceeds a configurable threshold (as a proportion of total
 * peers), all interested clients are notified.
 *
 * <p>The monitor can be queried if a particular peer reported this node as behind and it also provides
 * a blocking {@link #awaitFallenBehind()} method that suspends calling threads until the fallen-behind condition is
 * detected that allow interested parties to be notified without the need of polling for the information.
 */
public class FallenBehindMonitor {

    private final Lock lock = new ReentrantLock();

    private final Condition fallenBehindCondition = lock.newCondition();

    private final Condition gossipSyncPausedCondition = lock.newCondition();

    /**
     * the number of peers in the roster
     */
    private final int peersSize;

    /**
     * set of peers that reported this node has fallen behind
     */
    private final Set<NodeId> reportFallenBehind = new HashSet<>();

    @GuardedBy("lock")
    private final double fallenBehindThreshold;

    @GuardedBy("lock")
    private boolean isBehind;

    @GuardedBy("lock")
    private boolean pausedNotificationReceived;

    public FallenBehindMonitor(@NonNull final Roster roster, @NonNull final Configuration config, @NonNull final Metrics metrics) {
        this(requireNonNull(roster).rosterEntries().size() - 1, requireNonNull(config).getConfigData(FallenBehindConfig.class).fallenBehindThreshold());
        requireNonNull(metrics).getOrCreate(new FunctionGauge.Config<>(INTERNAL_CATEGORY, "hasFallenBehind", Object.class, this::hasFallenBehind).withDescription("has this node fallen behind?"));
        metrics.getOrCreate(new FunctionGauge.Config<>(INTERNAL_CATEGORY, "numReportFallenBehind", Integer.class, this::reportedSize).withDescription("the number of nodes that have fallen behind").withUnit("count"));
    }

    public FallenBehindMonitor(final int peersSize, final double fallenBehindThreshold) {
        this.peersSize = peersSize;
        this.fallenBehindThreshold = fallenBehindThreshold;
    }

    private void checkAndNotify() {
        boolean wasNotBehind = !isBehind;
        // Fall behind if reports > threshold OR if all peers have reported (handles threshold = 1.0 edge case)
        isBehind = peersSize * fallenBehindThreshold < reportFallenBehind.size() || (peersSize > 0 && reportFallenBehind.size() == peersSize);
        if (wasNotBehind && isBehind) {
            // notify waiting threads
            fallenBehindCondition.signalAll();
        }
    }

    public void report(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clear(@NonNull final NodeId id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasFallenBehind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBehindPeer(@NonNull final NodeId peerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int reportedSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void awaitFallenBehind() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FallenBehindStatus check(@NonNull final EventWindow self, @NonNull final EventWindow other, @NonNull final NodeId peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void notifySyncProtocolPaused() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void awaitGossipPaused() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
