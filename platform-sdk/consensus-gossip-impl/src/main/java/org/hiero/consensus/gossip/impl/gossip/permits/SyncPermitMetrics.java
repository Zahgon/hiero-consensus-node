// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.gossip.permits;

import static com.swirlds.metrics.api.Metrics.PLATFORM_CATEGORY;
import com.swirlds.metrics.api.IntegerGauge;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Encapsulates metrics for sync permits.
 */
public class SyncPermitMetrics {

    private static final IntegerGauge.Config PERMITS_AVAILABLE_CONFIG = new IntegerGauge.Config(PLATFORM_CATEGORY, "syncPermitsAvailable").withDescription("number of sync permits available");

    private final IntegerGauge permitsAvailable;

    private static final IntegerGauge.Config REVOKED_PERMITS_CONFIG = new IntegerGauge.Config(PLATFORM_CATEGORY, "syncPermitsRevoked").withDescription("number of sync permits revoked");

    private final IntegerGauge revokedPermits;

    private static final IntegerGauge.Config UTILIZED_PERMITS_CONFIG = new IntegerGauge.Config(PLATFORM_CATEGORY, "syncPermitsUtilized").withDescription("number of sync permits utilized");

    private final IntegerGauge utilizedPermits;

    /**
     * Constructor.
     *
     * @param metrics metrics for the system
     */
    public SyncPermitMetrics(@NonNull final Metrics metrics) {
        permitsAvailable = metrics.getOrCreate(PERMITS_AVAILABLE_CONFIG);
        revokedPermits = metrics.getOrCreate(REVOKED_PERMITS_CONFIG);
        utilizedPermits = metrics.getOrCreate(UTILIZED_PERMITS_CONFIG);
    }

    public void reportPermits(final int permitsAvailable, final int permitsRevoked, final int permitsUsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
