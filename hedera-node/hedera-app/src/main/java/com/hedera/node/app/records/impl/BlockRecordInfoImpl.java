// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records.impl;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.blockrecords.BlockInfo;
import com.hedera.hapi.node.state.blockrecords.RunningHashes;
import com.hedera.node.app.records.BlockRecordService;
import com.hedera.node.app.records.schemas.V0490BlockRecordSchema;
import com.hedera.node.app.spi.records.BlockRecordInfo;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A simple implementation of {@link BlockRecordInfo} that uses the objects stored in state ({@link BlockInfo} and
 * {@link RunningHashes}).
 */
public final class BlockRecordInfoImpl implements BlockRecordInfo {

    private final BlockInfo blockInfo;

    private final RunningHashes runningHashes;

    public static BlockRecordInfoImpl from(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor of {@code BlockRecordInfoImpl}.
     *
     * @param blockInfo the {@link BlockInfo} object
     * @param runningHashes the {@link RunningHashes} object
     */
    public BlockRecordInfoImpl(@NonNull final BlockInfo blockInfo, @NonNull final RunningHashes runningHashes) {
        this.blockInfo = requireNonNull(blockInfo);
        this.runningHashes = requireNonNull(runningHashes);
    }

    @Override
    public Bytes prngSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long blockNo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Timestamp blockTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Bytes blockHashByBlockNumber(final long blockNo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
