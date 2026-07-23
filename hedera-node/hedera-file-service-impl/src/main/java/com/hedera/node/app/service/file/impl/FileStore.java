// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl;

import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.file.File;
import com.hedera.node.app.service.file.FileMetadata;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * Base class for {@link ReadableFileStoreImpl} and {@link WritableFileStore}.
 */
public abstract class FileStore {

    protected FileStore() {
        // We have only static methods here. There is no need to initialize the class
    }

    @NonNull
    protected static FileMetadata fileMetaFrom(@NonNull final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
