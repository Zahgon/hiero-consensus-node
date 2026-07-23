// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.metrics;

import static com.swirlds.metrics.api.Metrics.INTERNAL_CATEGORY;
import static com.swirlds.platform.eventhandling.TransactionHandlerPhase.IDLE;
import com.swirlds.base.time.Time;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.metrics.api.LongGauge;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.platform.eventhandling.DefaultTransactionHandler;
import com.swirlds.platform.eventhandling.TransactionHandlerPhase;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.Objects;
import org.hiero.consensus.metrics.extensions.PhaseTimer;
import org.hiero.consensus.metrics.extensions.PhaseTimerBuilder;

/**
 * Provides access to statistics relevant to {@link DefaultTransactionHandler}
 */
public class RoundHandlingMetrics {

    private static final LongGauge.Config consensusTimeConfig = new LongGauge.Config(INTERNAL_CATEGORY, "consensusTime").withDescription("The consensus timestamp of the round currently being handled.").withUnit("milliseconds");

    private final LongGauge consensusTime;

    private static final LongGauge.Config consensusTimeDeviationConfig = new LongGauge.Config(INTERNAL_CATEGORY, "consensusTimeDeviation").withDescription("The difference between the consensus time of the round currently being handled and this" + " node's wall clock time. Positive values mean that this node's clock is behind the consensus" + "time, negative values mean that it's ahead.").withUnit("milliseconds");

    private final LongGauge consensusTimeDeviation;

    private static final LongGauge.Config eventsPerRoundConfig = new LongGauge.Config(INTERNAL_CATEGORY, "eventsPerRound").withDescription("The number of events per round").withUnit("count");

    private final LongGauge eventsPerRound;

    private final PhaseTimer<TransactionHandlerPhase> roundHandlerPhase;

    private final Time time;

    /**
     * Constructor
     *
     * @param platformContext the platform context
     */
    public RoundHandlingMetrics(@NonNull final PlatformContext platformContext) {
        this.time = platformContext.getTime();
        final Metrics metrics = platformContext.getMetrics();
        consensusTime = metrics.getOrCreate(consensusTimeConfig);
        consensusTimeDeviation = metrics.getOrCreate(consensusTimeDeviationConfig);
        eventsPerRound = metrics.getOrCreate(eventsPerRoundConfig);
        this.roundHandlerPhase = new PhaseTimerBuilder<>(metrics, time, "platform", TransactionHandlerPhase.class).enableAbsoluteTimeMetrics().enableFractionalMetrics().setInitialPhase(IDLE).setMetricsNamePrefix("consensus").build();
    }

    public void recordEventsPerRound(final int eventCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordConsensusTime(@NonNull final Instant consensusTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPhase(@NonNull final TransactionHandlerPhase phase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
