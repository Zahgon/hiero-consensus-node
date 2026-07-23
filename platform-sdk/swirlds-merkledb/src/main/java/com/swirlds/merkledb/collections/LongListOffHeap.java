// SPDX-License-Identifier: Apache-2.0
package com.swirlds.merkledb.collections;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static java.lang.Math.toIntExact;
import static java.util.Objects.requireNonNullElse;
import com.swirlds.config.api.Configuration;
import com.swirlds.merkledb.utilities.MerkleDbFileUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.utility.MemoryUtils;

/**
 * A {@link LongList} that stores its contents off-heap via a {@link AtomicReferenceArray} of direct
 * {@link ByteBuffer}s. Each {@link ByteBuffer} is the same size, so the "chunk" containing the
 * value for any given index is easily found using modular arithmetic. Note that <br>
 * to reduce memory consumption one can use {@link LongList#updateValidRange(long, long)}.
 * A call to this method discards memory chunks reserved for the indices that are before the index
 * passed as an argument subtracted by {@link AbstractLongList#reservedBufferSize}. The idea is to
 * keep the amount of memory defined by {@link AbstractLongList#reservedBufferSize} reserved even
 * though it serves indices that are before the minimal index. It may be a good idea because there
 * is a good chance that the indices in this range may be used (e.g. in case of mass deletion from
 * an instance of {@link com.swirlds.merkledb.files.MemoryIndexDiskKeyValueStore})
 *
 * <p>Per the {@link LongList} contract, this class is thread-safe for both concurrent reads and
 * writes.
 */
public final class LongListOffHeap extends AbstractLongList<ByteBuffer> implements OffHeapUser {

    private static final Logger logger = LogManager.getLogger(LongListOffHeap.class);

    /**
     * Create a new off-heap long list with the specified capacity. Number of longs per chunk and
     * reserved buffer size are read from the provided configuration.
     *
     * @param capacity Maximum number of longs permissible for this long list
     * @param configuration Platform configuration
     */
    public LongListOffHeap(final long capacity, final Configuration configuration) {
        super(capacity, configuration);
    }

    /**
     * Create a new off-heap long list with the specified chunk size, capacity, and reserved
     * buffer size.
     *
     * @param longsPerChunk Number of longs to store in each chunk of memory allocated
     * @param capacity Maximum number of longs permissible for this long list
     * @param reservedBufferSize Reserved buffer length that the list should have before
     *                           minimal index in the list
     */
    public LongListOffHeap(final int longsPerChunk, final long capacity, final long reservedBufferSize) {
        super(longsPerChunk, capacity, reservedBufferSize);
    }

    /**
     * Create a new off-heap long list from a file that was saved and the specified capacity. Number of
     * longs per chunk and reserved buffer size are read from the provided configuration.
     *
     * <p>If the list size in the file is greater than the capacity, an {@link IllegalArgumentException}
     * is thrown.
     *
     * @param file The file to load the long list from
     * @param capacity Maximum number of longs permissible for this long list
     * @param configuration Platform configuration
     *
     * @throws IOException If the file doesn't exist or there was a problem reading the file
     */
    public LongListOffHeap(@NonNull final Path file, final long capacity, @NonNull final Configuration configuration) throws IOException {
        super(file, capacity, configuration);
    }

    /**
     * Create a long list from the specified file with the specified chunk size, capacity, and reserved
     * buffer size. The file must exist.
     *
     * <p>If the list size in the file is greater than the capacity, an {@link IllegalArgumentException}
     * is thrown.
     *
     * @param path The file to load the long list from
     * @param longsPerChunk Number of longs to store in each chunk
     * @param capacity Maximum number of longs permissible for this long list
     * @param reservedBufferSize Reserved buffer length that the list should have before minimal index in the list
     * @param configuration Platform configuration
     *
     * @throws IOException If the file doesn't exist or there was a problem reading the file
     */
    public LongListOffHeap(@NonNull final Path path, final int longsPerChunk, final long capacity, final long reservedBufferSize, @NonNull final Configuration configuration) throws IOException {
        super(path, longsPerChunk, capacity, reservedBufferSize, configuration);
    }

    @Override
    protected ByteBuffer readChunkData(FileChannel fileChannel, int chunkIndex, int startIndex, int endIndex) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void closeChunk(@NonNull final ByteBuffer directBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void putToChunk(ByteBuffer chunk, int subIndex, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean putIfEqual(@NonNull ByteBuffer chunk, int subIndex, long oldValue, long newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void writeLongsData(final FileChannel fc) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long lookupInChunk(@NonNull final ByteBuffer chunk, final long subIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ByteBuffer createChunk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void partialChunkCleanup(@NonNull final ByteBuffer chunk, final boolean leftSide, final long entriesToCleanUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getOffHeapConsumption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
