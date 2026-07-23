// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import static com.hedera.statevalidation.util.ConfigUtils.getVirtualMapValueParseMaxSizeBytes;
import static com.hedera.statevalidation.util.LogUtils.printFileDataLocationError;
import com.hedera.hapi.platform.state.StateValue;
import com.hedera.pbj.runtime.Codec;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.buffer.BufferedData;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.merkledb.MerkleDbDataSource;
import com.swirlds.merkledb.collections.LongList;
import com.swirlds.merkledb.files.MemoryIndexDiskKeyValueStore;
import com.swirlds.merkledb.files.hashmap.HalfDiskHashMap;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import com.swirlds.virtualmap.datasource.VirtualLeafBytes;
import com.swirlds.virtualmap.internal.hash.VirtualHasher;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;

/**
 * @see LeafBytesValidator
 */
public class LeafBytesIntegrityValidator implements LeafBytesValidator {

    private static final Logger log = LogManager.getLogger(LeafBytesIntegrityValidator.class);

    public static final String LEAF_GROUP = "leaf";

    private VirtualMap virtualMap;

    private MerkleDbDataSource vds;

    private HalfDiskHashMap keyToPath;

    private LongList pathToDiskLocationLeafNodes;

    private MemoryIndexDiskKeyValueStore keyValueStore;

    private long firstLeafPath;

    private long lastLeafPath;

    private int hashChunkHeight;

    private final AtomicLong processedCount = new AtomicLong(0);

    private final AtomicLong successCount = new AtomicLong(0);

    private final AtomicLong exceptionCount = new AtomicLong(0);

    private final AtomicLong pathMismatchCount = new AtomicLong(0);

    private final AtomicLong valueErrorCount = new AtomicLong(0);

    private final AtomicLong hashMismatchCount = new AtomicLong(0);

    private final AtomicLong indexMismatchCount = new AtomicLong(0);

    private final AtomicLong storeMismatchCount = new AtomicLong(0);

    // A minor optimization to avoid multiple chunk loads from disk
    private final ThreadLocal<VirtualHashChunk> lastChunk = new ThreadLocal<>();

    @Override
    @NonNull
    public String getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(@NonNull final VirtualMapState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processLeafBytes(long dataLocation, @NonNull final VirtualLeafBytes<?> leafBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static StateValue parseValue(Bytes valueBytes) throws ParseException {
        return StateValue.PROTOBUF.parse(valueBytes.toReadableSequentialData(), false, false, Codec.DEFAULT_MAX_DEPTH, getVirtualMapValueParseMaxSizeBytes());
    }
}
