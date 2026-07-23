// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.compaction;

import static java.util.Objects.requireNonNull;
import com.swirlds.merkledb.MerkleDbDataSource;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import edu.umd.cs.findbugs.annotations.NonNull;

public final class Compaction {

    private Compaction() {
    }

    public static void runCompaction(@NonNull final VirtualMapState virtualMapState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
