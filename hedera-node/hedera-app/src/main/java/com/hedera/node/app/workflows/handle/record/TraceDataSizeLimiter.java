// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.workflows.handle.record;

import static java.util.Objects.requireNonNull;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Tracks an estimated serialized contract trace data size and marks builders exceeded once the configured limit is hit.
 */
public class TraceDataSizeLimiter {

    private static final Logger log = LogManager.getLogger(TraceDataSizeLimiter.class);

    /**
     * A limit value that will not be exceeded by any positive PBJ record size estimate.
     */
    public static final int NO_LIMIT = Integer.MAX_VALUE;

    /**
     * Clipping state that can be shared by paired record/block stream delegates for the same transaction.
     */
    public static class ClippingState {

        private boolean traceDataSizeLimitExceeded;
    }

    private final int maxSerializedTraceDataBytes;

    private final ClippingState clippingState;

    private long serializedTraceDataBytes;

    /**
     * Constructs a limiter with its own independent clipping state.
     *
     * @param maxSerializedTraceDataBytes the maximum estimated serialized trace data size in bytes
     * @throws IllegalArgumentException if {@code maxSerializedTraceDataBytes} is negative
     */
    public TraceDataSizeLimiter(final int maxSerializedTraceDataBytes) {
        this(maxSerializedTraceDataBytes, new ClippingState());
    }

    /**
     * Constructs a limiter with shared clipping state.
     *
     * @param maxSerializedTraceDataBytes the maximum estimated serialized trace data size in bytes
     * @param clippingState the clipping state to share with a paired limiter for the same transaction
     * @throws IllegalArgumentException if {@code maxSerializedTraceDataBytes} is negative
     * @throws NullPointerException if {@code clippingState} is {@code null}
     */
    public TraceDataSizeLimiter(final int maxSerializedTraceDataBytes, @NonNull final ClippingState clippingState) {
        if (maxSerializedTraceDataBytes < 0) {
            throw new IllegalArgumentException("maxSerializedTraceDataBytes must be non-negative");
        }
        this.maxSerializedTraceDataBytes = maxSerializedTraceDataBytes;
        this.clippingState = requireNonNull(clippingState);
    }

    public boolean tryAdd(final int serializedBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean tryReplace(final int previousSerializedBytes, final int newSerializedBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean ensureWithinLimitWith(final long additionalSerializedBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasExceededTraceDataSizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean markExceeded(final long previousSerializedBytes, final long newSerializedBytes, final long attemptedTotal) {
        log.warn("Clearing contract trace data because estimated serialized size {} bytes exceeds " + "contracts.maxSerializedTraceDataBytes={} bytes; previousSerializedBytes={}, " + "newSerializedBytes={}", attemptedTotal, maxSerializedTraceDataBytes, previousSerializedBytes, newSerializedBytes);
        clippingState.traceDataSizeLimitExceeded = true;
        serializedTraceDataBytes = 0;
        return false;
    }
}
