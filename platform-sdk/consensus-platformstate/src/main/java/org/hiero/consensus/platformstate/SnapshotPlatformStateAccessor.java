// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.platformstate;

import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.model.PbjConverters.fromPbjTimestamp;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.hapi.platform.state.PlatformState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.model.hashgraph.ConsensusConstants;

/**
 * Provides access to a snapshot of the platform state.
 */
public class SnapshotPlatformStateAccessor implements PlatformStateAccessor {

    private final PlatformState state;

    /**
     * Constructs a new accessor for the given state.
     *
     * @param state the state to access
     */
    public SnapshotPlatformStateAccessor(@NonNull final PlatformState state) {
        this.state = requireNonNull(state);
    }

    @Override
    @NonNull
    public SemanticVersion getCreationSoftwareVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Hash getLegacyRunningEventHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getAncientThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRoundsNonAncient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public ConsensusSnapshot getSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Instant getFreezeTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public Instant getLastFrozenTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLatestFreezeRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private PlatformState stateOrThrow() {
        return requireNonNull(state);
    }
}
