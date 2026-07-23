// SPDX-License-Identifier: Apache-2.0
package com.hedera.statevalidation.util;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.hiero.base.crypto.Hash;

/**
 * This future object is used to represent the eventual hash of a Merkle tree.
 */
public class FutureMerkleHash implements Future<Hash> {

    private volatile Hash hash;

    private volatile Throwable exception;

    private final CountDownLatch latch;

    /**
     * Create a future that will eventually have the hash specified.
     */
    public FutureMerkleHash() {
        latch = new CountDownLatch(1);
    }

    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void cancelWithException(@NonNull final Throwable t) {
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

    /**
     * If there were any exceptions encountered during hashing, rethrow that exception.
     */
    private void rethrowException() throws ExecutionException {
        if (exception != null) {
            throw new ExecutionException(exception);
        }
    }

    @Override
    public Hash get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Hash get(final long timeout, final TimeUnit unit) throws InterruptedException, TimeoutException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void set(Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
