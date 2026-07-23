// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.signed;

import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import static com.swirlds.platform.state.snapshot.SignedStateFileReader.readState;
import static org.hiero.consensus.platformstate.PlatformStateUtils.creationSoftwareVersionOf;
import static org.hiero.consensus.state.signed.ReservedSignedState.createNullReservation;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.hapi.util.HapiUtils;
import com.hedera.pbj.runtime.ParseException;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.logging.legacy.payload.SavedStateLoadedPayload;
import com.swirlds.platform.internal.SignedStateLoadingException;
import com.swirlds.platform.state.snapshot.DeserializedSignedState;
import com.swirlds.platform.state.snapshot.SavedStateInfo;
import com.swirlds.platform.state.snapshot.SignedStateFilePath;
import com.swirlds.state.StateLifecycleManager;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.io.RecycleBin;
import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.state.config.StateConfig;
import org.hiero.consensus.state.signed.ReservedSignedState;
import org.hiero.consensus.state.signed.SignedState;

/**
 * Utilities for loading and manipulating state files at startup time.
 */
public final class StartupStateUtils {

    private static final Logger logger = LogManager.getLogger(StartupStateUtils.class);

    private StartupStateUtils() {
    }

    @NonNull
    public static DeserializedSignedState loadStateFile(@NonNull final RecycleBin recycleBin, @NonNull final NodeId selfId, @NonNull final String mainClassName, @NonNull final String swirldName, @NonNull final SemanticVersion currentSoftwareVersion, @NonNull final PlatformContext platformContext, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Log the states that were discovered on disk.
     *
     * @param savedStateInfoList the states that were discovered on disk
     */
    private static void logStatesFound(@NonNull final List<SavedStateInfo> savedStateInfoList) {
        if (savedStateInfoList.isEmpty()) {
            logger.info(STARTUP.getMarker(), "No saved states were found on disk.");
            return;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("The following saved states were found on disk:");
        for (final SavedStateInfo savedStateInfo : savedStateInfoList) {
            sb.append("\n  - ").append(savedStateInfo.stateDirectory());
        }
        logger.info(STARTUP.getMarker(), sb.toString());
    }

    public static DeserializedSignedState loadLatestState(@NonNull final RecycleBin recycleBin, @NonNull final SemanticVersion currentSoftwareVersion, @NonNull final List<SavedStateInfo> savedStateList, @NonNull final PlatformContext platformContext, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) throws SignedStateLoadingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load the requested state from file. If state can not be loaded, recycle the file and return null.
     *
     * @param currentSoftwareVersion the current software version
     * @param savedStateInfo         the state to load
     * @param platformContext        the platform context
     * @param stateLifecycleManager  state lifecycle manager
     * @return the loaded deserialized state (with original hash), or null if the state could not be loaded
     */
    @Nullable
    private static DeserializedSignedState loadStateFile(@NonNull final RecycleBin recycleBin, @NonNull final SemanticVersion currentSoftwareVersion, @NonNull final SavedStateInfo savedStateInfo, @NonNull final PlatformContext platformContext, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) throws SignedStateLoadingException {
        logger.info(STARTUP.getMarker(), "Loading signed state from disk: {}", savedStateInfo.stateDirectory());
        final DeserializedSignedState deserializedSignedState;
        final Configuration configuration = platformContext.getConfiguration();
        try {
            deserializedSignedState = readState(savedStateInfo.stateDirectory(), platformContext, stateLifecycleManager);
        } catch (final IOException | UncheckedIOException | ParseException e) {
            logger.error(EXCEPTION.getMarker(), "unable to load state file {}", savedStateInfo.stateDirectory(), e);
            final StateConfig stateConfig = configuration.getConfigData(StateConfig.class);
            if (stateConfig.deleteInvalidStateFiles()) {
                recycleState(recycleBin, savedStateInfo);
                return null;
            } else {
                throw new SignedStateLoadingException("unable to load state, this is unrecoverable", e);
            }
        }
        final VirtualMapState state = deserializedSignedState.reservedSignedState().get().getState();
        final Hash oldHash = deserializedSignedState.originalHash();
        final Hash newHash = state.getHash();
        final SemanticVersion loadedVersion = creationSoftwareVersionOf(state);
        if (oldHash.equals(newHash)) {
            logger.info(STARTUP.getMarker(), "Loaded state's hash is the same as when it was saved.");
        } else if (HapiUtils.SEMANTIC_VERSION_COMPARATOR.compare(loadedVersion, currentSoftwareVersion) == 0) {
            logger.error(EXCEPTION.getMarker(), "The saved state {} was created with the current version of the software, " + "but the state hash has changed. Unless the state was intentionally modified, " + "this is a good indicator that there is probably a bug.", savedStateInfo.stateDirectory());
        } else {
            logger.warn(STARTUP.getMarker(), "The saved state {} was created with version {}, which is different than the " + "current version {}. The hash of the loaded state is different than the hash of the " + "state when it was first created, which is not abnormal if there have been data " + "migrations.", savedStateInfo.stateDirectory(), loadedVersion, currentSoftwareVersion);
        }
        return deserializedSignedState;
    }

    /**
     * Recycle a state.
     *
     * @param recycleBin  the recycleBin
     * @param stateInfo  the state to recycle
     */
    private static void recycleState(@NonNull final RecycleBin recycleBin, @NonNull final SavedStateInfo stateInfo) {
        logger.warn(STARTUP.getMarker(), "Moving state {} to the recycle bin.", stateInfo.stateDirectory());
        try {
            recycleBin.recycle(stateInfo.stateDirectory());
        } catch (final IOException e) {
            throw new UncheckedIOException("unable to recycle state", e);
        }
    }

    @NonNull
    public static HashedReservedSignedState loadInitialState(@NonNull final RecycleBin recycleBin, @NonNull final SemanticVersion softwareVersion, @NonNull final String mainClassName, @NonNull final String swirldName, @NonNull final NodeId selfId, @NonNull final PlatformContext platformContext, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
