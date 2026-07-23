// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.state.snapshot;

import static com.swirlds.platform.state.snapshot.SignedStateFileUtils.SIGNATURE_SET_FILE_NAME;
import static java.nio.file.Files.exists;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.SemanticVersion;
import com.hedera.pbj.runtime.ParseException;
import com.hedera.pbj.runtime.io.stream.ReadableStreamingData;
import com.swirlds.common.context.PlatformContext;
import com.swirlds.config.api.Configuration;
import com.swirlds.platform.state.service.schemas.V0540RosterBaseSchema;
import com.swirlds.state.StateLifecycleManager;
import com.swirlds.state.lifecycle.Schema;
import com.swirlds.state.lifecycle.StateDefinition;
import com.swirlds.state.lifecycle.StateMetadata;
import com.swirlds.state.merkle.VirtualMapState;
import com.swirlds.virtualmap.VirtualMap;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.Hash;
import org.hiero.consensus.platformstate.PlatformStateService;
import org.hiero.consensus.platformstate.V0540PlatformStateSchema;
import org.hiero.consensus.roster.RosterStateId;
import org.hiero.consensus.state.signed.SigSet;
import org.hiero.consensus.state.signed.SignedState;

/**
 * Utility methods for reading a signed state from disk.
 */
public final class SignedStateFileReader {

    private SignedStateFileReader() {
    }

    @NonNull
    public static DeserializedSignedState readState(@NonNull final Path stateDir, @NonNull final PlatformContext platformContext, @NonNull final StateLifecycleManager<VirtualMapState, VirtualMap> stateLifecycleManager) throws IOException, ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check the path of a signed state file
     *
     * @param stateDirectory the path to check
     */
    private static void checkSignedStateFilePath(@NonNull final Path stateDirectory) throws IOException {
        final Path signedStatePbjPath = stateDirectory.resolve(SIGNATURE_SET_FILE_NAME);
        if (!exists(signedStatePbjPath)) {
            throw new IOException("Directory " + stateDirectory.toAbsolutePath() + " does not contain a signature set!");
        }
    }

    public static void registerServiceStates(@NonNull final SignedState signedState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerServiceStates(@NonNull final VirtualMapState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void registerServiceState(@NonNull final VirtualMapState state, @NonNull final Schema<SemanticVersion> schema, @NonNull final String name) {
        schema.statesToCreate().stream().sorted(Comparator.comparing(StateDefinition::stateKey)).forEach(def -> {
            final var md = new StateMetadata<>(name, def);
            if (def.singleton() || def.keyValue()) {
                state.initializeState(md);
            } else {
                throw new IllegalStateException("Only singletons and keyValue virtual maps are supported as stub states");
            }
        });
    }
}
