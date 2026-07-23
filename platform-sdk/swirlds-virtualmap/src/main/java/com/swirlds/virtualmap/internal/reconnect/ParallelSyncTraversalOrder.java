// SPDX-License-Identifier: Apache-2.0
/*
 * Copyright (C) 2024 Hedera Hashgraph, LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.swirlds.virtualmap.internal.reconnect;

import static com.swirlds.virtualmap.internal.Path.ROOT_PATH;
import com.swirlds.virtualmap.internal.Path;
import java.util.Deque;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/**
 * Virtual node traversal policy to traverse the virtual tree bottom-up. It contains two phases,
 * the first includes internal nodes, the second is for leaves.
 *
 * <p>The first phase. At the leaf parent rank (the rank of the first leaf path, minus 1) all
 * internal nodes are split into chunks. Every chunk has a start rank (leaf parent rank, or
 * first leaf rank for the part of the tree on top of the last rank leaves) and width (number
 * of internal nodes in the chunk at its rank). For every chunk, its starting path is sent first,
 * this is the first path at chunk's rank.
 *
 * <p>When a response for an internal node is received from the teacher: if the node is clean,
 * and it's the left child, a request for its parent node is sent. If the parent is clean and
 * left, a request is sent for the grand parent, and so on. If the node is dirty, the next
 * request for this chunk is sent at its starting rank again, skipping all nodes in clear
 * sub-trees.
 *
 * <p>Since responses are received independently of requests, it may happen that a request
 * for every chunk are sent, but no responses are there yet. In this case, this class makes a
 * pessimistic assumption that the previously sent path is dirty, and proceeds to the next
 * path at chunk's starting rank. It may result in redundant nodes sent (a clean node is sent
 * before a response for one of its clean parents is received), but it increases overall
 * throughput.
 *
 * <p>The second phase starts when requests for all internal nodes in all chunks have been
 * sent (but responses may not have been recorded). At this phase, all leaves are traversed
 * from the first leaf path to the last leaf path, skipping paths with clean parents. At
 * this step some clean leaves may be sent redundantly, too.
 */
public class ParallelSyncTraversalOrder implements NodeTraversalOrder {

    // FUTURE WORK: make it configurable
    private static final int DEFAULT_CHUNK_ROOT_RANK = 16;

    private volatile long reconnectFirstLeafPath;

    private volatile long reconnectLastLeafPath;

    private final Set<Long> cleanNodes = ConcurrentHashMap.newKeySet();

    // Number of parent node chunks processed in parallel
    private volatile int chunkCount;

    // The rank of top-most nodes in every chunk. For example, if chunks are started at
    // rank 20, and there are 512 chunks, it means chunk height is 11, and chunk stop
    // rank is 9. Top-most paths of all chunks are at rank 9
    private volatile int chunksRootRank;

    // Start ranks for every chunk. A chunk may start at first leaf rank or first leaf rank - 1
    private AtomicReferenceArray<Integer> chunkStartRanks;

    // Start path for every chunk. This path is on the chunk's start rank
    private AtomicReferenceArray<Long> chunkStartPaths;

    // Chunk width, i.e. number of paths in the chunk, at the chunk's start rank
    private AtomicReferenceArray<Long> chunkWidths;

    // For every chunk, a list of paths to check next. Initially this is a starting
    // path for every chunk. Then this list may contain clean nodes' parents
    private final Deque<Long> internalsToCheck = new ConcurrentLinkedDeque<>();

    private final Set<Integer> chunksInProgress = ConcurrentHashMap.newKeySet();

    private final AtomicLong nextLeafPath = new AtomicLong();

    /**
     * Constructor.
     */
    public ParallelSyncTraversalOrder() {
    }

    @Override
    public void start(final long oldFirstLeafPath, final long oldLastLeafPath, final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void nodeReceived(final long path, final boolean isClean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNextInternalPathToSend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNextLeafPathToSend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getPathChunk(long path) {
        int rank = Path.getRank(path);
        if (rank < chunksRootRank) {
            // This may happen if the whole chunk is clean
            path = Path.getLeftGrandChildPath(path, chunksRootRank - rank);
            rank = chunksRootRank;
        }
        final long pathAtTopRank = Path.getGrandParentPath(path, rank - chunksRootRank);
        return (int) (pathAtTopRank - Path.getLeftGrandChildPath(0, chunksRootRank));
    }

    private long getLastChunkPath(final int chunk) {
        return chunkStartPaths.get(chunk) + chunkWidths.get(chunk) - 1;
    }

    /**
     * Skip all clean paths starting from the given path at the same rank, un until the limit. If
     * all paths are clean to the very limit, Path.INVALID_PATH is returned
     */
    private long skipCleanPaths(long path, final long limit) {
        long result = skipCleanPaths(path);
        while ((result < limit) && (result != path)) {
            path = result;
            result = skipCleanPaths(path);
        }
        return (result <= limit) ? result : Path.INVALID_PATH;
    }

    /**
     * For a given path, find its highest parent path in cleanNodes. If such a parent exists,
     * skip all paths at the original paths's rank in the parent sub-tree and return the first
     * path after that. If no clean parent is found, the original path is returned
     */
    private long skipCleanPaths(final long path) {
        assert path > 0;
        long parent = Path.getParentPath(path);
        long cleanParent = Path.INVALID_PATH;
        int parentRanksAbove = 1;
        int cleanParentRanksAbove = 1;
        while (parent != ROOT_PATH) {
            if (cleanNodes.contains(parent)) {
                cleanParent = parent;
                cleanParentRanksAbove = parentRanksAbove;
            }
            parentRanksAbove++;
            parent = Path.getParentPath(parent);
        }
        final long result;
        if (cleanParent == Path.INVALID_PATH) {
            // no clean parent found
            result = path;
        } else {
            result = Path.getRightGrandChildPath(cleanParent, cleanParentRanksAbove) + 1;
        }
        assert result >= path;
        return result;
    }
}
