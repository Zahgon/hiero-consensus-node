// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.hevm;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.node.app.spi.records.BlockRecordInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Optional;
import org.apache.tuweni.bytes.Bytes;
import org.hyperledger.besu.datatypes.Wei;
import org.hyperledger.besu.evm.frame.BlockValues;

/**
 * @param gasLimit the effective gas limit
 * @param blockNo the block number
 * @param blockTime the block time
 */
public record HevmBlockValues(long gasLimit, long blockNo, @NonNull Timestamp blockTime) implements BlockValues {

    private static final Optional<Wei> ZERO_BASE_FEE = Optional.of(Wei.ZERO);

    public static HevmBlockValues from(@NonNull final BlockRecordInfo blockRecordInfo, final long gasLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param gasLimit the effective gas limit
     * @param blockNo the block number
     * @param blockTime the block time
     */
    public HevmBlockValues {
        requireNonNull(blockTime);
    }

    @Override
    public long getGasLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Wei> getBaseFee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bytes getDifficultyBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
