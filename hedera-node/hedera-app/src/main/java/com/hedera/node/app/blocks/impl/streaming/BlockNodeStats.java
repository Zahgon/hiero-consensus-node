// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Duration;
import java.time.Instant;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Tracks information for a block node across multiple connection instances.
 * This data persists beyond individual BlockNodeConnection lifecycles to properly
 * implement rate limiting and health monitoring.
 */
public class BlockNodeStats {

    /**
     * Queue for tracking EndOfStream response timestamps for rate limiting.
     */
    private final Queue<Instant> endOfStreamTimestamps = new ConcurrentLinkedQueue<>();

    /**
     * Queue for tracking BehindPublisher response timestamps for rate limiting.
     */
    private final Queue<Instant> behindPublisherTimestamps = new ConcurrentLinkedQueue<>();

    /**
     * Timestamp when the current BehindPublisher ignore period ends. Null if not currently ignoring.
     */
    private Instant behindPublisherIgnoreUntil;

    /**
     * Map for tracking the timestamps when blocks are sent to the block node.
     * The key is the block number and the value is the timestamp when the block was sent.
     */
    private final Map<Long, Instant> blockProofSendTimestamps = new ConcurrentHashMap<>();

    /**
     * Counter for tracking consecutive high-latency events.
     */
    private final AtomicInteger consecutiveHighLatencyEvents = new AtomicInteger(0);

    public int getEndOfStreamCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBehindPublisherCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addEndOfStreamAndCheckLimit(@NonNull final Instant timestamp, final int maxAllowed, @NonNull final Duration timeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addBehindPublisherAndCheckLimit(@NonNull final Instant timestamp, final int maxAllowed, @NonNull final Duration timeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldIgnoreBehindPublisher(@NonNull final Instant now, @NonNull final Duration ignorePeriod, @NonNull final Duration timeFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recordBlockProofSent(final long blockNumber, @NonNull final Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HighLatencyResult recordAcknowledgementAndEvaluate(final long blockNumber, @NonNull final Instant acknowledgedTime, final Duration highLatencyThreshold, final int eventsBeforeSwitching) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A simple immutable result describing the outcome of a latency evaluation.
     * @param latencyMs the latency in milliseconds
     * @param consecutiveHighLatencyEvents the number of consecutive high-latency events
     * @param isHighLatency whether the latency is considered high enough to trigger a switch
     * @param shouldSwitch whether the latency should trigger a switch
     */
    public record HighLatencyResult(long latencyMs, int consecutiveHighLatencyEvents, boolean isHighLatency, boolean shouldSwitch) {
    }
}
