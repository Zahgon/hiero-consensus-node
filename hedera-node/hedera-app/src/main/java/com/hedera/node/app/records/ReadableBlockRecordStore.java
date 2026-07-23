// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.records;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.state.blockrecords.BlockInfo;
import com.hedera.hapi.node.state.blockrecords.MigrationWrappedHashes;
import com.hedera.hapi.node.state.blockrecords.NodeMigrationRootHashVote;
import com.hedera.node.app.records.schemas.V0490BlockRecordSchema;
import com.swirlds.state.spi.ReadableSingletonState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Comparator;
import java.util.List;

public class ReadableBlockRecordStore {

    /**
     * The underlying data storage class that holds the block info data.
     */
    private final ReadableSingletonState<BlockInfo> blockInfo;

    public ReadableBlockRecordStore(@NonNull final ReadableStates states) {
        requireNonNull(states);
        this.blockInfo = states.getSingleton(V0490BlockRecordSchema.BLOCKS_STATE_ID);
    }

    @NonNull
    public BlockInfo getLastBlockInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVotingComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<NodeMigrationRootHashVote> votes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public List<MigrationWrappedHashes> wrappedHashesInOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
