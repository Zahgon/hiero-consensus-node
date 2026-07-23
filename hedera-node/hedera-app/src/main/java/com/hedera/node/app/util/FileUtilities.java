// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.util;

import static com.hedera.node.app.service.file.impl.schemas.V0490FileSchema.FILES_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.state.file.File;
import com.hedera.node.app.service.file.FileService;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import com.swirlds.state.State;
import edu.umd.cs.findbugs.annotations.NonNull;

public class FileUtilities {

    private FileUtilities() {
        throw new IllegalStateException("Utility class");
    }

    @NonNull
    public static Bytes getFileContent(@NonNull final State state, @NonNull final FileID fileID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Observes the properties and permissions of the network from a saved state.
     */
    @FunctionalInterface
    public interface SpecialFilesObserver {

        /**
         * Accepts the properties and permissions of the network from a saved state.
         *
         * @param properties the raw bytes of the properties file
         * @param permissions the raw bytes of the permissions file
         */
        void acceptPropertiesAndPermissions(Bytes properties, Bytes permissions);
    }

    public static void observePropertiesAndPermissions(@NonNull final State state, @NonNull final Configuration config, @NonNull final SpecialFilesObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void observePropertiesAndPermissions(@NonNull final State state, @NonNull final FileID propertiesId, @NonNull final FileID permissionsId, @NonNull final SpecialFilesObserver observer) {
        observer.acceptPropertiesAndPermissions(getFileContent(state, propertiesId), getFileContent(state, permissionsId));
    }

    public static FileID createFileID(final long fileNum, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
