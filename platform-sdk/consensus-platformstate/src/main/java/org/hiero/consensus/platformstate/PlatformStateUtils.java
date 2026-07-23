// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.platformstate;

import static com.hedera.hapi.util.HapiUtils.asInstant;
import static java.util.Objects.requireNonNull;
import static org.hiero.consensus.platformstate.PlatformStateAccessor.GENESIS_ROUND;
import static org.hiero.consensus.platformstate.PlatformStateService.NAME;
import static org.hiero.consensus.platformstate.V0540PlatformStateSchema.PLATFORM_STATE_STATE_ID;
import static org.hiero.consensus.platformstate.V0540PlatformStateSchema.UNINITIALIZED_PLATFORM_STATE;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.hapi.platform.state.MinimumJudgeInfo;
import com.hedera.hapi.platform.state.PlatformState;
import com.swirlds.base.formatting.TextTable;
import com.swirlds.state.State;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.function.Consumer;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Mnemonics;
import org.hiero.consensus.model.hashgraph.Round;

/**
 * This class is an entry point for the platform state. Though the class itself is stateless, given an instance of
 * {@link State}, it can find an instance of {@link PlatformStateAccessor} or {@link PlatformStateModifier} and provide
 * access to particular properties of the platform state.
 */
public final class PlatformStateUtils {

    public static final String HASH_INFO_TEMPLATE = "(root) VirtualMap    state    /    %s";

    public static boolean isFreezeRound(@NonNull final State state, @NonNull final Round round) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SemanticVersion creationSemanticVersionOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isGenesisStateOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInFreezePeriod(@NonNull final Instant consensusTime, @NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInFreezePeriod(@NonNull final Instant consensusTime, @Nullable final Instant freezeTime, @Nullable final Instant lastFrozenTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static SemanticVersion creationSoftwareVersionOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isPlatformStateEmpty(State state) {
        return state.getReadableStates(NAME).isEmpty();
    }

    public static long roundOf(@NonNull final State root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static PlatformState platformStateOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Hash legacyRunningEventHashOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long ancientThresholdOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static ConsensusSnapshot consensusSnapshotOf(@NonNull final State root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Instant consensusTimestampOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant freezeTimeOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updateLastFrozenTime(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Instant lastFrozenTimeOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long latestFreezeRoundOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static PlatformStateModifier getWritablePlatformStateOf(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void bulkUpdateOf(@NonNull final State state, @NonNull Consumer<PlatformStateModifier> updater) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setSnapshotTo(@NonNull final State state, @NonNull ConsensusSnapshot snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setLegacyRunningEventHashTo(@NonNull final State state, @Nullable Hash legacyRunningEventHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setCreationSoftwareVersionTo(@NonNull final State state, @NonNull SemanticVersion creationVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String getInfoString(@NonNull final State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static PlatformStateAccessor readablePlatformStateStore(@NonNull final State state) {
        final ReadableStates readableStates = state.getReadableStates(NAME);
        if (readableStates.isEmpty() || readableStates.getSingleton(PLATFORM_STATE_STATE_ID).get() == null) {
            return new SnapshotPlatformStateAccessor(UNINITIALIZED_PLATFORM_STATE);
        }
        return new ReadablePlatformStateStore(readableStates);
    }

    private static WritablePlatformStateStore writablePlatformStateStore(@NonNull final State state) {
        return new WritablePlatformStateStore(state.getWritableStates(NAME));
    }

    @NonNull
    public static String createInfoString(@NonNull final PlatformStateAccessor platformState, @NonNull final Hash rootHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Default constructor
     */
    private PlatformStateUtils() {
    }
}
