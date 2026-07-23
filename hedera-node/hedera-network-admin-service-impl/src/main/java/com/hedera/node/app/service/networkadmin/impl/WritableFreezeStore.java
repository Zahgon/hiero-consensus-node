// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.networkadmin.impl;

import static com.hedera.node.app.service.networkadmin.impl.schemas.V0490FreezeSchema.FREEZE_TIME_STATE_ID;
import static com.hedera.node.app.service.networkadmin.impl.schemas.V0490FreezeSchema.UPGRADE_FILE_HASH_STATE_ID;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Timestamp;
import com.hedera.hapi.node.state.primitives.ProtoBytes;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.state.spi.WritableSingletonState;
import com.swirlds.state.spi.WritableStates;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * Provides write methods for modifying underlying data storage mechanisms for
 * working with freeze states.
 */
public class WritableFreezeStore extends ReadableFreezeStoreImpl {

    /**
     * The underlying data storage classes that hold the freeze state data.
     */
    private final WritableSingletonState<Timestamp> freezeTimeState;

    /**
     * The underlying data storage class that holds the update file hash.
     */
    private final WritableSingletonState<ProtoBytes> updateFileHash;

    /**
     * Create a new {@link WritableFreezeStore} instance.
     *
     * @param states The state to use.
     */
    public WritableFreezeStore(@NonNull final WritableStates states) {
        super(states);
        requireNonNull(states);
        freezeTimeState = states.getSingleton(FREEZE_TIME_STATE_ID);
        updateFileHash = states.getSingleton(UPGRADE_FILE_HASH_STATE_ID);
    }

    public void freezeTime(@NonNull final Timestamp freezeTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Timestamp freezeTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateFileHash(@NonNull final Bytes updateFileHashBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Bytes updateFileHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    static Bytes effectiveUpdateFileHash(@Nullable final ProtoBytes fileHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
