// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.permits;

import static com.swirlds.base.units.TimeUnit.UNIT_NANOSECONDS;
import static com.swirlds.base.units.TimeUnit.UNIT_SECONDS;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.hiero.base.CompareTo.isLessThan;
import com.swirlds.base.time.Time;
import com.swirlds.config.api.Configuration;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import org.hiero.consensus.gossip.config.SyncConfig;

/**
 * Manages sync permits.
 */
public class SyncPermitProvider {

    /**
     * The total number of available permits.
     */
    private int totalPermits;

    private final SyncConfig syncConfig;

    /**
     * The number of permits that are currently held by a sync operation.
     */
    private int usedPermits;

    /**
     * Provides wall clock time.
     */
    private final Time time;

    /**
     * If true, the system is currently in a healthy state.
     */
    private boolean healthy;

    /**
     * If {@link #healthy} is true, this is the time when the system became healthy. If {@link #healthy} is false, this
     * is the time when the system became unhealthy.
     */
    private Instant statusStartTime;

    /**
     * A variable where we accumulate revoked permits. Used to help calculate {@link #revokedPermits}.
     */
    private int revokedPermitsAccumulator;

    /**
     * When the system is in an unhealthy state, revoked permits accumulate here. When the status changes back to
     * healthy, these permits are summed into {@link #revokedPermitsAccumulator}. Used to help calculate
     * {@link #revokedPermits}.
     */
    private double revokedPermitDelta;

    /**
     * When the system is in a healthy state, permits that have been revoked are returned here. When the status changes
     * back to unhealthy, these permits are summed into {@link #revokedPermitsAccumulator}. Used to help calculate
     * {@link #revokedPermits}.
     */
    private double returnedPermitDelta;

    /**
     * The total number of revoked permits.
     */
    private int revokedPermits;

    /**
     * The number of permits that are revoked per second when the system is unhealthy.
     */
    private final double permitsRevokedPerSecond;

    /**
     * The number of revoked permits that are returned per second when the system is healthy.
     */
    private final double permitsReturnedPerSecond;

    /**
     * The grace period that the system is given to become healthy before permits begin to be revoked.
     */
    private final Duration unhealthyGracePeriod;

    /**
     * The minimum number of non-revoked permits while healthy. While unhealthy, the minimum number is always 0.
     */
    private int minimumUnrevokedPermitCount;

    /**
     * The metrics for this class.
     */
    private final SyncPermitMetrics metrics;

    /**
     * When enabled, instead of completely reducing number of syncs when system is unhealthy, we will just stop
     * receiving and processing remote events, while we still continue sending our own events
     */
    private final boolean keepSendingEventsWhenUnhealthy;

    /**
     * Constructor.
     *
     * @param configuration the platform configuration
     * @param metrics the metrics system
     * @param time source of time
     * @param totalPermits the total number of available permits
     */
    public SyncPermitProvider(@NonNull final Configuration configuration, @NonNull final Metrics metrics, @NonNull final Time time, final int totalPermits) {
        this(metrics, time, configuration.getConfigData(SyncConfig.class), totalPermits);
    }

    public SyncPermitProvider(@NonNull final Metrics metrics, @NonNull final Time time, @NonNull final SyncConfig syncConfig, final int totalPermits) {
        this.metrics = new SyncPermitMetrics(metrics);
        this.time = time;
        this.syncConfig = syncConfig;
        permitsRevokedPerSecond = syncConfig.permitsRevokedPerSecond();
        permitsReturnedPerSecond = syncConfig.permitsReturnedPerSecond();
        unhealthyGracePeriod = syncConfig.unhealthyGracePeriod();
        keepSendingEventsWhenUnhealthy = syncConfig.keepSendingEventsWhenUnhealthy();
        setTotalPermits(totalPermits);
        // We are healthy at startup time
        healthy = true;
        statusStartTime = time.now();
    }

    public synchronized boolean acquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void reportUnhealthyDuration(@NonNull final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized boolean isHealthy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void revokeAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void waitForAllPermitsToBeReleased() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the number of permits that are currently available.
     *
     * @return the number of permits that are currently available
     */
    private int getAvailablePermits() {
        computeRevokedPermits();
        return Math.max(0, totalPermits - usedPermits - revokedPermits);
    }

    /**
     * Compute the number of permits that are currently unhealthy.
     */
    private void computeRevokedPermits() {
        if (healthy) {
            // When healthy, permits are gradually returned
            if (revokedPermits == 0) {
                // No permits are currently revoked, no further computation needed.
                return;
            }
            final Duration healthyDuration = Duration.between(statusStartTime, time.now());
            final double healthySeconds = UNIT_NANOSECONDS.convertTo(healthyDuration.toNanos(), UNIT_SECONDS);
            returnedPermitDelta = Math.min(revokedPermitsAccumulator, healthySeconds * permitsReturnedPerSecond);
            if (returnedPermitDelta == revokedPermitsAccumulator) {
                // We have returned all permits that were revoked.
                revokedPermitsAccumulator = 0;
                returnedPermitDelta = 0;
            }
        } else {
            // We mark more permits as unusable the longer the system has been unhealthy
            if (revokedPermits == totalPermits) {
                // All permits are already revoked, no further computation needed.
                return;
            }
            // we cannot revoke permits if we want to keep sending events
            if (!keepSendingEventsWhenUnhealthy) {
                final Duration unhealthyDuration = Duration.between(statusStartTime, time.now());
                final double unhealthySeconds = UNIT_NANOSECONDS.convertTo(unhealthyDuration.toNanos(), UNIT_SECONDS);
                revokedPermitDelta = Math.min(totalPermits, unhealthySeconds * permitsRevokedPerSecond);
            }
            if (revokedPermitDelta == totalPermits) {
                // We have revoked all permits.
                revokedPermitsAccumulator = totalPermits;
                revokedPermitDelta = 0;
            }
        }
        // When healthy there is a hard upper limit on the number of permits that may be revoked.
        final int maximumRevokedCount = healthy ? (totalPermits - minimumUnrevokedPermitCount) : totalPermits;
        // Combine all pieces of the revoked permit calculation into the final count.
        revokedPermits = Math.min(maximumRevokedCount, revokedPermitsAccumulator + (int) revokedPermitDelta - (int) returnedPermitDelta);
    }

    /**
     * Update the metrics with the current permit counts.
     */
    private void updateMetrics() {
        metrics.reportPermits(getAvailablePermits(), revokedPermits, usedPermits);
    }

    public synchronized void setTotalPermits(final int totalPermits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void adjustTotalPermits(final int permitsDifference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
