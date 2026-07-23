// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.signature.impl;

import static java.util.Objects.requireNonNull;
import static org.hiero.base.crypto.VerificationStatus.VALID;
import com.hedera.hapi.node.base.Key;
import com.hedera.node.app.signature.SignatureVerificationFuture;
import com.hedera.node.app.spi.signatures.SignatureVerification;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.hiero.base.crypto.TransactionSignature;

/**
 * A {@link Future} that waits on a {@link TransactionSignature} to complete signature checks, and yields a
 * {@link SignatureVerification}.
 */
public final class SignatureVerificationFutureImpl implements SignatureVerificationFuture {

    /**
     * The Key we verified. This will *never* be null, because we would not have attempted signature verification
     * without having a key. If an EVM address was used, we would have already extracted the key, so it can be
     * provided here.
     */
    private final Key key;

    /**
     * Optional: used only with ECDSA_SECP256K1 keys, the EVM address associated with the key.
     */
    private final Bytes evmAlias;

    /**
     * The {@link TransactionSignature} that holds the {@link Future} used to determine when the cryptographic
     * signature check is complete,
     */
    private final TransactionSignature txSig;

    /**
     * Whether *this* future has been canceled. Used for properly implementing {@link Future} semantics.
     */
    private boolean canceled = false;

    /**
     * Create a new instance.
     *
     * @param key The key associated with this sig check. Cannot be null.
     * @param evmAlias The evm address alias, if any (always set if the key is an ECDSA_SECP256K1 key)
     * @param txSig The {@link TransactionSignature}s, from which the pass/fail status of the
     * {@link SignatureVerification} is derived. This list must contain at least one element.
     */
    public SignatureVerificationFutureImpl(@NonNull final Key key, @Nullable final Bytes evmAlias, @NonNull final TransactionSignature txSig) {
        this.key = requireNonNull(key);
        this.evmAlias = evmAlias;
        this.txSig = requireNonNull(txSig);
    }

    @Nullable
    @Override
    public Bytes evmAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Key key() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public TransactionSignature txSig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public SignatureVerification get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public SignatureVerification get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
