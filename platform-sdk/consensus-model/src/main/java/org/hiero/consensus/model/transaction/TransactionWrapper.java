// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.model.transaction;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.time.Instant;
import java.util.Objects;

/**
 * A transaction that may or may not reach consensus.
 */
public non-sealed class TransactionWrapper implements ConsensusTransaction {

    /**
     * The consensus timestamp of this transaction, or null if consensus has not yet been reached.
     * NOT serialized and not part of object equality or hash code
     */
    private Instant consensusTimestamp;

    /**
     * An optional metadata object set by the application
     */
    private Object metadata;

    /**
     * The hash of the transaction
     */
    private Bytes hash;

    /**
     * The bytes of the transaction
     */
    private final Bytes transaction;

    /**
     * Constructs a new transaction wrapper
     *
     * @param payloadBytes the serialized bytes of the transaction
     *
     * @throws NullPointerException if payloadBytes is null
     */
    public TransactionWrapper(@NonNull final Bytes payloadBytes) {
        this.transaction = payloadBytes;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Instant getConsensusTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsensusTimestamp(@NonNull final Instant consensusTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Bytes getApplicationTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    @Nullable
    public <T> T getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void setMetadata(@Nullable final T metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHash(@NonNull final Bytes hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Bytes getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
