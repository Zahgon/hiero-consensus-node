// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.datasource;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.LongFunction;

/**
 * A {@link LongFunction<VirtualHashChunk>} implementation that preloads hash chunks from a {@link VirtualDataSource} and caches them in memory.
 * {@link #clearCache(long)} can be used to clear hash chunk cache when chunk is processed.
 */
public class DataSourceHashChunkPreloader implements LongFunction<VirtualHashChunk> {

    private final VirtualDataSource dataSource;

    private final int hashChunkHeight;

    /**
     * Hash chunk id to chunk map.
     */
    private final Map<Long, VirtualHashChunk> hashChunkMap = new ConcurrentHashMap<>();

    public DataSourceHashChunkPreloader(@NonNull VirtualDataSource dataSource) {
        this.dataSource = Objects.requireNonNull(dataSource, "dataSource must not be null");
        hashChunkHeight = dataSource.getHashChunkHeight();
    }

    public void clearCache(long hashChunkId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public VirtualHashChunk apply(long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
