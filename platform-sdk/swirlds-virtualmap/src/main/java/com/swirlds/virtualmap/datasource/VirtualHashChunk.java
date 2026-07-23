// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.datasource;

import com.hedera.pbj.runtime.FieldDefinition;
import com.hedera.pbj.runtime.FieldType;
import com.hedera.pbj.runtime.ProtoConstants;
import com.hedera.pbj.runtime.ProtoParserTools;
import com.hedera.pbj.runtime.ProtoWriterTools;
import com.hedera.pbj.runtime.io.ReadableSequentialData;
import com.hedera.pbj.runtime.io.WritableSequentialData;
import com.swirlds.virtualmap.internal.Path;
import com.swirlds.virtualmap.internal.hash.VirtualHasher;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.crypto.Hash;

/**
 * A hash chunk is a set of hashes in a virtual sub-tree. Every chunk has 2 hashes at the top level,
 * 4 hashes at the second level, and so on.
 *
 * <p>The number of ranks in a chunk is called chunk height. Minimal chunk height is 1, such chunks
 * contain just two hashes.
 *
 * <p>A chunk is identified by the chunk path, which is a parent of its two top-most hashes. For
 * example, the root chunk is identified with path 0 (0 is a parent of 1 and 2). If chunk height is 2,
 * the root chunk at path 0 contains hashes 1, 2, 3, 4, 5, and 6. Such a chunk has 4 child chunks
 * identified by paths 3, 4, 5, and 6. The chunk at path 4 has hashes 9, 10, 19, 20, 21, and 22.
 * Note that a hash at a chunk path does not belong to the chunk, but to its parent chunk, except
 * the root node hash, which doesn't belong to any chunk.
 *
 * <p>To store chunks, it doesn’t make sense to index them using chunk paths as it would result in
 * index size equal to virtual map size with lots of gaps. Instead, every chunk has an ID, the root
 * chunk has ID=0, the first root child chunk has ID=1, and so on. Chunk paths, IDs, and heights are
 * related. For example, when height is 2, chunk with ID=1 has path=3. When height is 3, chunk with
 * ID=1 has path=7.
 *
 * <p>The number of hashes in a chunk is 2^height, it is called chunk size. Since chunk index is based
 * on chunk IDs, index size is “chunk size” smaller than the size of the virtual map. Chunks closer to
 * the leaf rank may be incomplete, i.e. contain fewer hashes than the full size. The number of hashes
 * in {@link #hashData} is always the full chunk size.
 */
public class VirtualHashChunk {

    // Chunk path field
    public static final FieldDefinition FIELD_HASHCHUNK_PATH = new FieldDefinition("path", FieldType.FIXED64, false, true, false, 1);

    // Chunk height is not serialized
    // Hash data field
    public static final FieldDefinition FIELD_HASHCHUNK_HASHDATA = new FieldDefinition("hashData", FieldType.BYTES, false, false, false, 4);

    // Data rank is not serialized
    // Chunk path
    private final long path;

    // Chunk height. Equal to VirtualMapConfig.hashChunkHeight
    private final int height;

    // Hash data, always 1 << height hashes. However, some hashes at lowest ranks may be null, only
    // hashes at ranks 1 to data rank are actually stored, all other hashes are not used. This
    // lets save tons of space on disk when the chunk is serialized
    @NonNull
    private final byte[] hashData;

    // The lowest rank, 1 to chunk height, where hashes are stored in this chunk
    private int dataRank;

    VirtualHashChunk(final long path, final int height, @NonNull final byte[] hashData, final int dataRank) {
        this.path = path;
        if (height <= 0) {
            throw new IllegalArgumentException("Wrong chunk height: " + height);
        }
        final int rank = Path.getRank(path);
        if (rank % height != 0) {
            throw new IllegalArgumentException("Wrong chunk rank/height: " + rank + "/" + height);
        }
        this.height = height;
        if (hashData == null) {
            throw new IllegalArgumentException("Null hash data");
        }
        final int chunkSize = getChunkSize(height);
        final int dataLength = hashData.length;
        // Hash data length must always be hash length * chunk size, even if the number of hashes
        // is less than chunk size (partial chunks)
        final int singleHashLength = Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        if (dataLength != singleHashLength * chunkSize) {
            throw new IllegalArgumentException("Wrong hash data length: " + dataLength);
        }
        this.hashData = hashData;
        if ((dataRank < 1) || (dataRank > height)) {
            throw new IllegalArgumentException("Wrong data rank: " + dataRank);
        }
        this.dataRank = dataRank;
    }

    public VirtualHashChunk(final long path, final int height) {
        this(path, height, new byte[getChunkSize(height) * Cryptography.DEFAULT_DIGEST_TYPE.digestLength()], 1);
    }

    public VirtualHashChunk copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long path() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int height() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // For testing purposes only
    byte[] hashData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // For testing purposes only
    int dataRank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static VirtualHashChunk parseFrom(final ReadableSequentialData in, final int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSerializedSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(final WritableSequentialData out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long pathToChunkPath(final long path, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getChunkId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long pathToChunkId(final long path, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long chunkPathToChunkId(final long chunkPath, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long chunkIdToChunkPath(final long chunkId, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getChunkSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getChunkSize(final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPathIndexInChunk(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getPathIndexInChunk(long path, final long chunkPath, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long lastChunkIdForPaths(final long maxPath, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean containsPath(final long path, final long chunkPath, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPath(final int pathIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getPathInChunk(int pathIndex, final long chunkPath, final int chunkHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // index must be 0 <= index < chunkSize
    private void setHashImpl(final int index, final Hash hash) {
        final int pos = index * Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        assert pos < hashData.length;
        final int len = Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        // No synchronization for reading or writing hashes. Memory visibility has
        // to be ensured by the caller, typically virtual hashing tasks
        hash.getBytes().getBytes(0, hashData, pos, len);
    }

    // index must be 0 <= index < chunkSize
    private void setHashBytesImpl(final int index, final byte[] hash) {
        final int pos = index * Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        assert pos < hashData.length;
        final int len = Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        // No synchronization for reading or writing hashes. Memory visibility has
        // to be ensured by the caller, typically virtual hashing tasks
        System.arraycopy(hash, 0, hashData, pos, len);
    }

    // index must be 0 <= index < chunkSize
    private Hash getHashImpl(final int index) {
        return new Hash(getHashBytesImpl(index), Cryptography.DEFAULT_DIGEST_TYPE);
    }

    // index must be 0 <= index < chunkSize
    private byte[] getHashBytesImpl(final int index) {
        final int pos = index * Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        assert pos < hashData.length;
        final int len = Cryptography.DEFAULT_DIGEST_TYPE.digestLength();
        final byte[] hashBytes = new byte[len];
        // No synchronization for reading or writing hashes. Memory visibility has
        // to be ensured by the caller, typically virtual hashing tasks
        System.arraycopy(hashData, pos, hashBytes, 0, len);
        return hashBytes;
    }

    public void setHashAtPath(final long path, final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashBytesAtPath(final long path, final byte[] hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates this chunk's data rank, given that a hash at the given path is stored
     * in the chunk.
     */
    private void updateDataRank(final long hashPath) {
        final int chunkRank = Path.getRank(this.path);
        final int pathRank = Path.getRank(hashPath);
        // No synchronization as setHashAtPath() / setHashBytesAtPath() should not be called
        // in parallel for paths at different ranks. Field visibility is guaranteed by the
        // caller, typically VirtualHasher fork-join tasks
        dataRank = Math.max(dataRank, pathRank - chunkRank);
    }

    public Hash getHashAtPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getHashBytesAtPath(final long path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash getHashAtIndex(final int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash chunkRootHash(final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Hash calcHash(final long path, final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] calcHashBytes(final long path, final long firstLeafPath, final long lastLeafPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] calcHashBytes(final long h, final long path, final long firstLeafPath, final long lastLeafPath) {
        if (path > lastLeafPath) {
            assert path == 2;
            return null;
        }
        if ((h == 0) || ((path >= firstLeafPath))) {
            return getHashBytesAtPath(path);
        }
        assert h > 0;
        final long leftPath = Path.getLeftChildPath(path);
        final byte[] leftHash = calcHashBytes(h - 1, leftPath, firstLeafPath, lastLeafPath);
        final long rightPath = Path.getRightChildPath(path);
        final byte[] rightHash = calcHashBytes(h - 1, rightPath, firstLeafPath, lastLeafPath);
        return VirtualHasher.hashInternal(leftHash, rightHash);
    }

    public static Hash hashInternal(final Hash left, final Hash right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
