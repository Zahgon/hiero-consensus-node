// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal;

import static com.swirlds.virtualmap.internal.Path.INVALID_PATH;
import static com.swirlds.virtualmap.internal.Path.ROOT_PATH;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.virtualmap.datasource.VirtualDataSource;
import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.cache.VirtualNodeCache;
import com.swirlds.virtualmap.internal.merkle.VirtualMapMetadata;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import org.hiero.base.crypto.Hash;

/**
 * Utility class that provides access to virtual records. Recently updated virtual records
 * are in virtual node cache, others are on disk (in the data source). This class provides
 * a layer on top of the cache and the data source. Every request is first sent to the
 * cache. If the cache doesn't contain the requested record, it is looked up in the data
 * source.
 */
@SuppressWarnings("rawtypes")
public final class RecordAccessor {

    private final VirtualMapMetadata state;

    private final int hashChunkHeight;

    private final VirtualNodeCache cache;

    private final VirtualDataSource dataSource;

    /**
     * Create a new {@link RecordAccessor}.
     *
     * @param state
     * 		The state. Cannot be null.
     * @param hashChunkHeight
     *      Hash chunk height
     * @param cache
     * 		The cache. Cannot be null.
     * @param dataSource
     * 		The data source. Can be null.
     */
    public RecordAccessor(@NonNull final VirtualMapMetadata state, final int hashChunkHeight, @NonNull final VirtualNodeCache cache, @NonNull final VirtualDataSource dataSource) {
        this.state = Objects.requireNonNull(state);
        this.hashChunkHeight = hashChunkHeight;
        this.cache = Objects.requireNonNull(cache);
        this.dataSource = dataSource;
    }

    public int getHashChunkHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash rootHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Hash findHash(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VirtualHashChunk findHashChunk(final long chunkPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public VirtualLeafBytes findLeafRecord(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public VirtualLeafBytes findLeafRecord(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long findPath(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
