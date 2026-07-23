// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.platformstate;

import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import org.hiero.base.crypto.Hash;

/**
 * As the name suggest, the sole purpose of this class is to accumulate changes, so that they could be applied to the
 * platform state atomically in {@link WritablePlatformStateStore#bulkUpdate(java.util.function.Consumer)} method.
 * It's not meant to be used for other purposes. This class tracks the changes to the fields to prevent resetting original
 * platform state fields to null if they are not updated.
 */
public class PlatformStateValueAccumulator implements PlatformStateModifier {

    /**
     * The round of this state. This state represents the handling of all transactions that have reached consensus in
     * all previous rounds. All transactions from this round will eventually be applied to this state.
     */
    private long round = GENESIS_ROUND;

    private boolean roundUpdated;

    /**
     * The running event hash computed by the consensus event stream. This should be deleted once the consensus event
     * stream is retired.
     */
    private Hash legacyRunningEventHash;

    private boolean legacyRunningEventHashUpdated;

    /**
     * the consensus timestamp for this signed state
     */
    private Instant consensusTimestamp;

    private boolean consensusTimestampUpdated;

    /**
     * The version of the application software that was responsible for creating this state.
     */
    private SemanticVersion creationSoftwareVersion;

    private boolean creationSoftwareVersionUpdated;

    /**
     * The number of non-ancient rounds.
     */
    private int roundsNonAncient;

    private boolean roundsNonAncientUpdated;

    /**
     * A snapshot of the consensus state at the end of the round, used for restart/reconnect
     */
    private ConsensusSnapshot snapshot;

    private boolean snapshotUpdated;

    /**
     * the time when the freeze starts
     */
    private Instant freezeTime;

    private boolean freezeTimeUpdated;

    private long latestFreezeRound;

    private boolean latestFreezeRoundUpdated;

    /**
     * the last time when a freeze was performed
     */
    private Instant lastFrozenTime;

    private boolean lastFrozenTimeUpdated;

    @NonNull
    @Override
    public SemanticVersion getCreationSoftwareVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCreationSoftwareVersion(@NonNull final SemanticVersion creationVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRound(final long round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Hash getLegacyRunningEventHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLegacyRunningEventHash(@Nullable final Hash legacyRunningEventHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setConsensusTimestamp(@NonNull final Instant consensusTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getAncientThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRoundsNonAncient(final int roundsNonAncient) {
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

    @Override
    public void setSnapshot(@NonNull final ConsensusSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Instant getFreezeTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFreezeTime(@Nullable final Instant freezeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Instant getLastFrozenTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLatestFreezeRound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLastFrozenTime(@Nullable final Instant lastFrozenTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLatestFreezeRound(final long latestFreezeRound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRoundUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLegacyRunningEventHashUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConsensusTimestampUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCreationSoftwareVersionUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRoundsNonAncientUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSnapshotUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFreezeTimeUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLastFrozenTimeUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLatestFreezeRoundUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bulkUpdate(@NonNull Consumer<PlatformStateModifier> updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
