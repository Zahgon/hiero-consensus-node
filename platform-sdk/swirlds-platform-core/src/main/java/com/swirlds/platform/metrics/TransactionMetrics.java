// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.metrics;

import static com.swirlds.metrics.api.FloatFormats.FORMAT_10_3;
import static com.swirlds.metrics.api.FloatFormats.FORMAT_10_6;
import static com.swirlds.metrics.api.FloatFormats.FORMAT_9_6;
import static com.swirlds.metrics.api.Metrics.INTERNAL_CATEGORY;
import static com.swirlds.metrics.api.Metrics.PLATFORM_CATEGORY;
import com.swirlds.metrics.api.Metrics;
import com.swirlds.state.State;
import org.hiero.consensus.metrics.RunningAverageMetric;
import org.hiero.consensus.metrics.SpeedometerMetric;

/**
 * Collection of metrics related to transactions
 */
public class TransactionMetrics {

    /**
     * number of consensus transactions per second handled by ConsensusStateEventHandler.onHandleConsensusRound()
     */
    public static final String TRANSACTIONS_HANDLED_PER_SECOND = "transH_per_sec";

    private static final RunningAverageMetric.Config AVG_SEC_TRANS_HANDLED_CONFIG = new RunningAverageMetric.Config(INTERNAL_CATEGORY, "secTransH").withDescription("avg time to handle a consensus transaction in ConsensusStateEventHandler.onHandleTransaction " + "(in seconds)").withFormat(FORMAT_10_6);

    private final RunningAverageMetric avgSecTransHandled;

    private static final RunningAverageMetric.Config AVG_CONS_HANDLE_TIME_CONFIG = new RunningAverageMetric.Config(PLATFORM_CATEGORY, "SecC2H").withDescription("time from knowing consensus for a transaction to handling it (in seconds)").withFormat(FORMAT_10_3);

    private final RunningAverageMetric avgConsHandleTime;

    private static final SpeedometerMetric.Config TRANS_HANDLED_PER_SECOND_CONFIG = new SpeedometerMetric.Config(INTERNAL_CATEGORY, TRANSACTIONS_HANDLED_PER_SECOND).withDescription("number of consensus transactions per second handled " + "by ConsensusStateEventHandler.onHandleTransaction()").withFormat(FORMAT_9_6);

    private final SpeedometerMetric transHandledPerSecond;

    public TransactionMetrics(final Metrics metrics) {
        avgSecTransHandled = metrics.getOrCreate(AVG_SEC_TRANS_HANDLED_CONFIG);
        avgConsHandleTime = metrics.getOrCreate(AVG_CONS_HANDLE_TIME_CONFIG);
        transHandledPerSecond = metrics.getOrCreate(TRANS_HANDLED_PER_SECOND_CONFIG);
    }

    public void consensusTransHandleTime(final double seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void consensusToHandleTime(final double seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void consensusTransHandled(final int numTrans) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
