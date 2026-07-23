// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl.utils;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ENTITY_NOT_ALLOWED_TO_DELETE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.FILE_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_FILE_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_FILE_SIZE_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.UNAUTHORIZED;
import static com.hedera.node.app.spi.validation.Validations.mustExist;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.ResponseCodeEnum;
import com.hedera.hapi.node.base.ThresholdKey;
import com.hedera.hapi.node.state.file.File;
import com.hedera.node.app.service.file.ReadableFileStore;
import com.hedera.node.app.service.file.impl.WritableFileStore;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.app.spi.workflows.PreHandleContext;
import com.hedera.node.config.data.FilesConfig;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.node.config.data.LedgerConfig;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Provides utility methods for file operations.
 */
public class FileServiceUtils {

    private FileServiceUtils() {
        // Utility class
    }

    public static void validateContent(@NonNull byte[] content, @NonNull FilesConfig fileServiceConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void preValidate(@NonNull final FileID fileId, @NonNull final ReadableFileStore fileStore, @NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateAndAddRequiredKeys(@Nullable final File file, @Nullable final KeyList transactionKeys, @NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateAndAddRequiredKeysForDelete(@Nullable final File file, @NonNull final PreHandleContext context) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static File verifyNotSystemFile(@NonNull final LedgerConfig ledgerConfig, @NonNull final WritableFileStore fileStore, @NonNull final FileID fileId, final boolean canBeDeleted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static File verifyNotSystemFile(@NonNull final LedgerConfig ledgerConfig, @NonNull final WritableFileStore fileStore, @NonNull final FileID fileId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean notGenesisCreation(final FileID fileID, @NonNull final Configuration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
