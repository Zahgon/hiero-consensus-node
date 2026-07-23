// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl;

import static com.hedera.node.app.service.file.impl.schemas.V0490FileSchema.FILES_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.state.file.File;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.ReadableEntityCounters;
import com.hedera.node.app.service.file.FileMetadata;
import com.hedera.node.app.service.file.ReadableFileStore;
import com.swirlds.state.spi.ReadableKVState;
import com.swirlds.state.spi.ReadableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Provides read-only methods for interacting with the underlying data storage mechanisms for
 * working with Files.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail.
 */
public class ReadableFileStoreImpl extends FileStore implements ReadableFileStore {

    /**
     * The underlying data storage class that holds the file data.
     */
    private final ReadableKVState<FileID, File> fileState;

    private final ReadableEntityCounters entityCounters;

    /**
     * Create a new {@link ReadableFileStoreImpl} instance.
     *
     * @param states The state to use.
     */
    public ReadableFileStoreImpl(@NonNull final ReadableStates states, @NonNull final ReadableEntityCounters entityCounters) {
        this.fileState = requireNonNull(states.get(FILES_STATE_ID));
        this.entityCounters = requireNonNull(entityCounters);
    }

    @Nullable
    public FileMetadata getFileMetadata(@NonNull final FileID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public File getFileLeaf(@NonNull FileID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long sizeOfState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
