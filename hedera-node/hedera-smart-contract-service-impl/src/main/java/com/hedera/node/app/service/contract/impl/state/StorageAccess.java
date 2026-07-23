// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.state;

import static com.hedera.node.app.service.contract.impl.utils.ConversionUtils.tuweniToPbjBytes;
import static java.util.Objects.requireNonNull;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import org.apache.tuweni.units.bigints.UInt256;

/**
 * Represents a storage access, which could be either a read or a mutation.
 *
 * <p>The type of access (read or mutation) is decided by whether the {@link StorageAccess#writtenValue}
 * field is null. If null, this access was just a read. Otherwise, it was a write.
 *
 * @param key the key of the access
 * @param value the value read or overwritten
 * @param writtenValue if not null, the overwriting value
 */
public record StorageAccess(@NonNull UInt256 key, @NonNull UInt256 value, @Nullable UInt256 writtenValue) {

    public StorageAccess {
        requireNonNull(key, "Key cannot be null");
        requireNonNull(value, "Current value cannot be null");
    }

    public Bytes trimmedKeyBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes trimmedValueBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StorageAccess newRead(@NonNull UInt256 key, @NonNull UInt256 value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StorageAccess newWrite(@NonNull UInt256 key, @NonNull UInt256 oldValue, @NonNull UInt256 newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRemoval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLogicalChange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isZeroIntoEmptySlot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInsertion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUpdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum StorageAccessType {

        UNKNOWN,
        READ_ONLY,
        REMOVAL,
        INSERTION,
        UPDATE,
        ZERO_INTO_EMPTY_SLOT;

        public static StorageAccessType getAccessType(@NonNull final StorageAccess storageAccess) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
