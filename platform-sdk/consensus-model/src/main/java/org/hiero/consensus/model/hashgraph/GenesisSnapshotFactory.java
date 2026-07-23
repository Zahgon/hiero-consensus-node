// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.hashgraph;

import static org.hiero.consensus.model.PbjConverters.toPbjTimestamp;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;
import java.util.List;

/**
 * Utility class for generating snapshots
 */
public final class GenesisSnapshotFactory {

    /**
     * Utility class, should not be instantiated
     */
    private GenesisSnapshotFactory() {
    }

    @NonNull
    public static ConsensusSnapshot newGenesisSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
