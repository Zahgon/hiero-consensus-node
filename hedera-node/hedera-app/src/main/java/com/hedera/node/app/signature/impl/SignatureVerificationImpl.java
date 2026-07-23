// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.signature.impl;

import com.hedera.hapi.node.base.Key;
import com.hedera.node.app.spi.signatures.SignatureVerification;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * An implementation of {@link SignatureVerification}.
 *
 * @param key The key, if any
 * @param evmAlias The evm alias of the key if supplied.
 * @param passed Whether the verification passed (VALID) or not.
 */
public record SignatureVerificationImpl(@Nullable Key key, @Nullable Bytes evmAlias, boolean passed) implements SignatureVerification {

    public static SignatureVerification passedVerification(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SignatureVerification failedVerification(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SignatureVerification passedVerification(@NonNull final Bytes evmAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SignatureVerification failedVerification(@NonNull final Bytes evmAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
