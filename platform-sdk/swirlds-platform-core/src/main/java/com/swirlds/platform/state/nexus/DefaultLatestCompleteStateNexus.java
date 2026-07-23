// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.nexus;

import static com.swirlds.metrics.api.Metrics.PLATFORM_CATEGORY;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;
import org.hiero.consensus.model.hashgraph.EventWindow;
import org.hiero.consensus.model.status.PlatformStatus;
import org.hiero.consensus.state.config.StateConfig;
import org.hiero.consensus.state.signed.ReservedSignedState;

/**
 * The default implementation of {@link LatestCompleteStateNexus}.
 */
public class DefaultLatestCompleteStateNexus implements LatestCompleteStateNexus {

    private static final RunningAverageMetric.Config AVG_ROUND_SUPERMAJORITY_CONFIG = new RunningAverageMetric.Config(PLATFORM_CATEGORY, "roundSup").withDescription("latest round with state signed by a supermajority").withUnit("round");

    private final StateConfig stateConfig;

    private ReservedSignedState currentState;

    /**
     * Create a new nexus that holds the latest complete signed state.
     *
     * @param platformContext the platform context
     */
    public DefaultLatestCompleteStateNexus(@NonNull final PlatformContext platformContext) {
        this.stateConfig = platformContext.getConfiguration().getConfigData(StateConfig.class);
        final Metrics metrics = platformContext.getMetrics();
        final RunningAverageMetric avgRoundSupermajority = metrics.getOrCreate(AVG_ROUND_SUPERMAJORITY_CONFIG);
        metrics.addUpdater(() -> avgRoundSupermajority.update(getRound()));
    }

    @Override
    public synchronized void setState(@Nullable final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void setStateIfNewer(@NonNull final ReservedSignedState reservedSignedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updatePlatformStatus(@NonNull final PlatformStatus platformStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void updateEventWindow(@NonNull final EventWindow eventWindow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public synchronized ReservedSignedState getState(@NonNull final String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
