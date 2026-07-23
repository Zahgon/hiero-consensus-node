// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.snapshot;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STATE_TO_DISK;
import static com.swirlds.platform.config.internal.PlatformConfigUtils.writeSettingsUsed;
import static com.swirlds.platform.state.snapshot.SignedStateFileUtils.CURRENT_ROSTER_FILE_NAME;
import static com.swirlds.platform.state.snapshot.SignedStateFileUtils.HASH_INFO_FILE_NAME;
import static com.swirlds.platform.state.snapshot.SignedStateFileUtils.SIGNATURE_SET_FILE_NAME;
import static java.util.Objects.requireNonNull;
import static org.hiero.base.file.FileUtils.executeAndRename;
import static org.hiero.consensus.platformstate.PlatformStateUtils.ancientThresholdOf;
import static org.hiero.consensus.platformstate.PlatformStateUtils.getInfoString;
import com.hedera.hapi.node.state.roster.Roster;
import com.hedera.hapi.platform.state.ConsensusSnapshot;
import com.hedera.pbj.runtime.io.stream.WritableStreamingData;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.logging.legacy.payload.StateSavedToDiskPayload;
import com.swirlds.platform.builder.ConsensusModuleBuilder;
import com.swirlds.state.StateLifecycleManager;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.Mnemonics;
import org.hiero.base.file.FileSystemManager;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.pces.PcesModule;
import org.hiero.consensus.platformstate.PlatformStateUtils;
import org.hiero.consensus.state.config.StateConfig;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.SignedState;
import org.hiero.consensus.state.snapshot.StateToDiskReason;

/**
 * Utility methods for writing a signed state to disk.
 */
public final class SignedStateFileWriter {

    private static final Logger logger = LogManager.getLogger(SignedStateFileWriter.class);

    private SignedStateFileWriter() {
    }

    public static void writeHashInfoFile(@NonNull final Path directory, @NonNull final VirtualMapState state) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Write the signed state metadata file
     *
     * @param selfId      the id of the platform
     * @param directory   the directory to write to
     * @param signedState the signed state being written
     */
    private static void writeMetadataFile(@Nullable final NodeId selfId, @NonNull final Path directory, @NonNull final SignedState signedState) throws IOException {
        requireNonNull(directory, "directory must not be null");
        requireNonNull(signedState, "signedState must not be null");
        final Path metadataFile = directory.resolve(SavedStateMetadata.FILE_NAME);
        SavedStateMetadata.create(signedState, selfId, Instant.now()).write(metadataFile);
    }

    public static void writeSignatureSetFile(@NonNull final Path directory, @NonNull final SignedState signedState) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeSignedStateFilesToDirectory(@NonNull final PlatformContext platformContext, @Nullable final NodeId selfId, @NonNull final Path directory, @NonNull final ReservedSignedState reservedSignedState, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Write supplemental files for a state snapshot.
     *
     * @param selfId        the id of the platform
     * @param directory     the directory to write to
     * @param signedState   the signed state being written
     * @param configuration the platform configuration
     */
    private static void writeSnapshotSupplementalFiles(@Nullable final NodeId selfId, @NonNull final Path directory, @NonNull final SignedState signedState, @NonNull final Configuration configuration) throws IOException {
        writeSignatureSetFile(directory, signedState);
        writeHashInfoFile(directory, signedState.getState());
        writeMetadataFile(selfId, directory, signedState);
        writeConsensusSnapshotFile(directory, signedState);
        final Roster currentRoster = signedState.getRoster();
        writeRosterFile(directory, currentRoster);
        writeSettingsUsed(directory, configuration);
    }

    /**
     * Copy PCES files for a state snapshot.
     *
     * @param selfId        the id of the platform
     * @param directory     the directory to write to
     * @param configuration the platform configuration
     * @param fileSystemManager the file system manager
     * @param lowerBound    the lower bound of events that are non-ancient with respect to the saved state
     * @param round         the round of the saved state
     */
    private static void copyPcesFiles(@Nullable final NodeId selfId, @NonNull final Path directory, @NonNull final Configuration configuration, @NonNull final FileSystemManager fileSystemManager, final long lowerBound, final long round) {
        if (selfId == null) {
            return;
        }
        // This is a temporary measure that allows us to move this functionality into the consensus module
        // with the minimal amount of refactoring. The whole approach has to be revisited (issue #23415).
        final PcesModule pcesModule = ConsensusModuleBuilder.createModule(PcesModule.class, configuration);
        pcesModule.copyPcesFilesRetryOnFailure(configuration, selfId, fileSystemManager, directory, lowerBound, round);
    }

    /**
     * Write the consensus snapshot file. This is a JSON file that contains a human-readable summary of the state of
     * consensus at the time the signed state was created. It is useful for debugging and replaying PCES files on top of
     * the state snapshot.
     *
     * @param directory   the directory to write to
     * @param signedState the signed state being written
     */
    private static void writeConsensusSnapshotFile(@NonNull final Path directory, @NonNull final SignedState signedState) {
        final Path consensusSnapshotFile = directory.resolve(SignedStateFileUtils.CONSENSUS_SNAPSHOT_FILE_NAME);
        final ConsensusSnapshot snapshot = PlatformStateUtils.consensusSnapshotOf(signedState.getState());
        if (snapshot == null) {
            logger.error(EXCEPTION.getMarker(), "No consensus snapshot found in state for round {}.", signedState.getRound());
            return;
        }
        try (final BufferedWriter writer = new BufferedWriter(new FileWriter(consensusSnapshotFile.toFile()))) {
            writer.write(ConsensusSnapshot.JSON.toJSON(snapshot));
        } catch (final IOException e) {
            logger.error(EXCEPTION.getMarker(), "Failed to write consensus snapshot file to disk at {}", consensusSnapshotFile, e);
        }
    }

    /**
     * Write the state's roster in human-readable form.
     *
     * @param directory the directory to write to
     * @param roster    the roster to write
     */
    private static void writeRosterFile(@NonNull final Path directory, @NonNull final Roster roster) throws IOException {
        final Path rosterFile = directory.resolve(CURRENT_ROSTER_FILE_NAME);
        try (final BufferedWriter writer = new BufferedWriter(new FileWriter(rosterFile.toFile()))) {
            writer.write(Roster.JSON.toJSON(roster));
        }
    }

    public static void writeSignedStateToDisk(@NonNull final PlatformContext platformContext, @Nullable final NodeId selfId, @NonNull final Path savedStateDirectory, @Nullable final StateToDiskReason stateToDiskReason, @NonNull final ReservedSignedState reservedSignedState, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
