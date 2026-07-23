// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.signature;

import static com.hedera.node.app.spi.signatures.SignatureVerifier.MessageType.KECCAK_256_HASH;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.SignatureMap;
import com.hedera.node.app.spi.signatures.SignatureVerifier;
import com.hedera.node.config.data.HederaConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Implements the {@link SignatureVerifier} interface for verifying signatures using the same components
 * as used by the app workflows.
 */
@Singleton
public class AppSignatureVerifier implements SignatureVerifier {

    private static final int EDDSA_COUNT_INDEX = 0;

    private static final int ECDSA_COUNT_INDEX = 1;

    private final HederaConfig hederaConfig;

    private final SignatureExpander signatureExpander;

    private final com.hedera.node.app.signature.SignatureVerifier signatureVerifier;

    @Inject
    public AppSignatureVerifier(@NonNull final HederaConfig hederaConfig, @NonNull final SignatureExpander signatureExpander, @NonNull final com.hedera.node.app.signature.SignatureVerifier signatureVerifier) {
        this.hederaConfig = requireNonNull(hederaConfig);
        this.signatureExpander = requireNonNull(signatureExpander);
        this.signatureVerifier = requireNonNull(signatureVerifier);
    }

    @Override
    public boolean verifySignature(@NonNull final Key key, @NonNull final Bytes bytes, @NonNull final MessageType messageType, @NonNull final SignatureMap signatureMap, @Nullable final Function<Key, SimpleKeyStatus> simpleKeyVerifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public KeyCounts countSimpleKeys(@NonNull final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void countSimpleKeys(@NonNull final Key key, @NonNull final int[] counts) {
        switch(key.key().kind()) {
            case ED25519 ->
                counts[EDDSA_COUNT_INDEX]++;
            case ECDSA_SECP256K1 ->
                counts[ECDSA_COUNT_INDEX]++;
            case KEY_LIST ->
                key.keyListOrThrow().keys().forEach(k -> countSimpleKeys(k, counts));
            case THRESHOLD_KEY ->
                key.thresholdKeyOrThrow().keysOrThrow().keys().forEach(k -> countSimpleKeys(k, counts));
            default ->
                {
                    // No-op, we only count these two key types
                }
        }
    }
}
