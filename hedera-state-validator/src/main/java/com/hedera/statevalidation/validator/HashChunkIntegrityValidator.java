// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.validator;

import com.hedera.statevalidation.validator.util.ValidationException;
import com.swirlds.merkledb.MerkleDbDataSource;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import com.swirlds.virtualmap.datasource.VirtualHashChunk;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Hash;

/**
 * @see HashChunkValidator
 */
public class HashChunkIntegrityValidator implements HashChunkValidator {

    private static final Logger log = LogManager.getLogger(HashChunkIntegrityValidator.class);

    public static final String INTERNAL_GROUP = "internal";

    private final AtomicLong processedCount = new AtomicLong(0);

    private final AtomicLong successCount = new AtomicLong(0);

    private final AtomicLong exceptionCount = new AtomicLong(0);

    private final AtomicLong idMismatchCount = new AtomicLong(0);

    private final AtomicLong pathMismatchCount = new AtomicLong(0);

    private final AtomicLong hashMismatchCount = new AtomicLong(0);

    private final AtomicLong chunkHeightMismatchCount = new AtomicLong(0);

    private VirtualMap virtualMap;

    private MerkleDbDataSource vds;

    private long firstLeafPath;

    private long lastLeafPath;

    private int hashChunkHeight;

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
    public void processHashChunk(@NonNull final VirtualHashChunk hashChunk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
