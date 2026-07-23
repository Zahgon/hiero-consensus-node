// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Simple data object used to capture connection-specific statistics.
 * <p>
 * A note on block sent and block acknowledgement counters: In general the number of blocks sent and the number of
 * blocks acknowledged should match, with a slight delay between when the block is sent vs when the acknowledgement is
 * received. However, there is a very real scenario where the consensus node may prematurely send a full block (and thus
 * the number of blocks sent being incremented) before the block node responds with a message to switch to an earlier
 * block via something like a BehindPublisher response. In this case, the number of blocks sent may be higher than the
 * number of blocks acknowledged forever.
 */
public class StreamingConnectionStatistics {

    /**
     * Counter to track the total number of blocks sent by the connection.
     */
    private final AtomicInteger numBlocksSent = new AtomicInteger(0);

    /**
     * Reference to track the latest block sent by the connection.
     */
    private final AtomicLong lastBlockSent = new AtomicLong(-1);

    /**
     * Counter to track the total number of blocks acknowledged by the connection
     */
    private final AtomicInteger numBlocksAcked = new AtomicInteger(0);

    /**
     * Reference to track the latest block acknowledged by the connection.
     */
    private final AtomicLong lastBlockAcked = new AtomicLong(-1);

    /**
     * Timestamp that represents the most recent time the connection has executed the worker loop.
     */
    private final AtomicLong lastHeartbeatMillis = new AtomicLong(-1);

    /**
     * Counter to track the number of attempts made to send requests by the connection.
     */
    private final AtomicLong numRequestSendAttempts = new AtomicLong(0);

    /**
     * Counter to track the number of successful attempts to send requests by the connection.
     */
    private final AtomicLong numRequestSendSuccesses = new AtomicLong(0);

    int numBlocksSent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long lastBlockSent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int numBlocksAcked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long lastBlockAcked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long lastHeartbeatMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long numRequestSendAttempts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long numRequestSendSuccesses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void recordHeartbeat(final long heartbeatMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void recordAcknowledgement(final long ackedBlockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void recordBlockSent(final long blockNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void recordRequestSendAttempt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void recordRequestSendSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
