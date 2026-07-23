// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.blocks.impl.streaming;

/**
 * Result of a status check for a specific Block Node.
 *
 * @param wasReachable true if the Block Node was reachable, else false
 * @param latencyMillis the duration the status check took to complete, or -1 if unreachable
 * @param latestBlockAvailable the latest block available on the Block Node, or -1 if unreachable
 */
public record BlockNodeStatus(boolean wasReachable, long latencyMillis, long latestBlockAvailable) {

    private static final BlockNodeStatus NOT_REACHABLE = new BlockNodeStatus(false, -1L, -1L);

    public static BlockNodeStatus notReachable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BlockNodeStatus reachable(final long latencyMillis, final long latestBlockAvailable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
