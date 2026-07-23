// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.node;

import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A cache for NodeId objects.
 *
 * It's useful to support code that uses long values to identify nodes (e.g. the Roster)
 * and needs to interact with code that uses NodeId objects for the same purpose
 * as it helps prevent creating many duplicate NodeId instances for the same long id value.
 */
final class NodeIdCache {

    private NodeIdCache() {
    }

    /**
     * Minimum node id to cache. MUST BE non-negative.
     */
    private static final int MIN = 0;

    /**
     * Maximum node id to cache. MUST BE non-negative, &gt;= MIN, and reasonably small.
     */
    private static final int MAX = 63;

    private static final NodeId[] CACHE = new NodeId[MAX - MIN + 1];

    static {
        for (int id = MIN; id <= MAX; id++) {
            CACHE[id - MIN] = new NodeId(id);
        }
    }

    @NonNull
    static NodeId getOrCreate(final long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
