// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.signature;

import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.ThresholdKey;
import com.hedera.node.app.signature.impl.SignatureVerificationImpl;
import com.hedera.node.app.spi.signatures.SignatureVerification;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.hiero.base.crypto.TransactionSignature;

/**
 * A {@link Future} that waits on a {@link List} of {@link SignatureVerification}s to complete signature checks, and
 * yields a single {@link SignatureVerification} representing the result of all those verifications.
 *
 * <p>For example, if an instance is created with a {@link KeyList} based {@link Key}, then when {@link #get()} or
 * {@link #get(long, TimeUnit)} are called, it will return a {@link SignatureVerification} where the
 * {@link SignatureVerification#key()} is that key, and {@link SignatureVerification#passed()} is true if,
 * and only if, every {@link SignatureVerification} in the List has also passed.
 *
 * <p>If an instance is created with a {@link ThresholdKey} based {@link Key}, then when {@link #get()} or
 * {@link #get(long, TimeUnit)} are called, it will return a {@link SignatureVerification} where the
 * {@link SignatureVerification#key()} is that key, and {@link SignatureVerification#passed()} is true if,
 * and only if, it did not encounter {@link #numCanFail} failing verifications in the list.
 */
final class CompoundSignatureVerificationFuture implements SignatureVerificationFuture {

    /**
     * The Key we verified. This will *never* be null, because we would not have attempted signature verification
     * without having a key. If an EVM address was used, we would have already extracted the key, so it can be
     * provided here.
     */
    private final Key key;

    /**
     * Optional: used only with some ECDSA_SECP256K1 keys, evm alias associated with the key.
     */
    private final Bytes evmAlias;

    /**
     * The list of {@link Future<TransactionSignature>}s. This list cannot be empty or contain null.
     */
    private final List<Future<SignatureVerification>> futures;

    /**
     * Whether *this* future has been canceled. Used for properly implementing {@link Future} semantics.
     */
    private boolean canceled = false;

    /**
     * The number of futures with verifications that can fail (passed == false) before the {@link SignatureVerification}
     * created by this instance will have failed.
     */
    private final int numCanFail;

    /**
     * Create a new instance.
     *
     * @param key The key associated with this sig check. Cannot be null.
     * @param evmAlias The evm alias, if any (only if the key is an ECDSA_SECP256K1 key)
     * @param futures The {@link TransactionSignature}s, from which the pass/fail status of the
     * {@link SignatureVerification} is derived. This list must contain at least one element.
     */
    CompoundSignatureVerificationFuture(@NonNull final Key key, @Nullable final Bytes evmAlias, @NonNull final List<Future<SignatureVerification>> futures, final int numCanFail) {
        this.key = requireNonNull(key);
        this.evmAlias = evmAlias;
        this.futures = requireNonNull(futures);
        this.numCanFail = Math.max(0, numCanFail);
        if (futures.isEmpty()) {
            throw new IllegalArgumentException("The sigs cannot be empty");
        }
    }

    @Nullable
    public Bytes evmAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Key key() {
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

    @Override
    public SignatureVerification get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SignatureVerification get(final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
