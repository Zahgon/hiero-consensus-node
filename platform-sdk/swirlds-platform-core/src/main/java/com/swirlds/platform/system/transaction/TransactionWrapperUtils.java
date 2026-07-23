// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.system.transaction;

import com.hedera.pbj.runtime.OneOf;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.consensus.model.transaction.TransactionWrapper;

/**
 * Utility class for creating {@link TransactionWrapper} instances.
 */
public final class TransactionWrapperUtils {

    private TransactionWrapperUtils() {
        // Utility class
    }

    @NonNull
    public static TransactionWrapper createAppPayloadWrapper(final byte[] payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static TransactionWrapper createAppPayloadWrapper(@NonNull final Bytes payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
