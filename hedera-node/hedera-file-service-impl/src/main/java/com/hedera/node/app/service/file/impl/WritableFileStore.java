// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.file.impl;

import static com.hedera.node.app.service.file.impl.schemas.V0490FileSchema.FILES_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.FileID;
import com.hedera.hapi.node.state.file.File;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.entityid.WritableEntityCounters;
import com.swirlds.state.spi.WritableKVState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Optional;
import java.util.Set;

/**
 * Provides write methods for modifying underlying data storage mechanisms for working with Files.
 *
 * <p>This class is not exported from the module. It is an internal implementation detail. This
 * class is not complete, it will be extended with other methods like remove, update etc.,
 */
public class WritableFileStore extends ReadableFileStoreImpl {

    /**
     * The underlying data storage class that holds the file data.
     */
    private final WritableKVState<FileID, File> filesState;

    private final WritableEntityCounters entityCounters;

    /**
     * Create a new {@link WritableFileStore} instance.
     *
     * @param states The state to use.
     */
    public WritableFileStore(@NonNull final WritableStates states, @NonNull final WritableEntityCounters entityCounters) {
        super(states, entityCounters);
        this.filesState = requireNonNull(states.get(FILES_STATE_ID));
        this.entityCounters = entityCounters;
    }

    public void put(@NonNull final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAndIncrementCount(@NonNull final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Optional<File> get(final FileID fileId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Set<FileID> modifiedFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeFile(final FileID fileId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
