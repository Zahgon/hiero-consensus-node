// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.signature.impl;

import static com.hedera.hapi.node.base.SignaturePair.SignatureOneOfType.ECDSA_SECP256K1;
import static com.hedera.hapi.node.base.SignaturePair.SignatureOneOfType.ED25519;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.Key.KeyOneOfType;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.SignaturePair;
import com.hedera.hapi.node.base.ThresholdKey;
import com.hedera.node.app.hapi.utils.MiscCryptoUtils;
import com.hedera.node.app.signature.ExpandedSignaturePair;
import com.hedera.node.app.signature.SignatureExpander;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Implementation of {@link SignatureExpander}.
 */
public final class SignatureExpanderImpl implements SignatureExpander {

    private static final Logger logger = LogManager.getLogger(SignatureExpanderImpl.class);

    /**
     * All ED25519 keys have a length of 32 bytes.
     */
    private static final int ED25519_KEY_LENGTH = 32;

    /**
     * All ECDSA_SECP256K1 keys have a COMPRESSED length of 33 bytes
     */
    private static final int ECDSA_COMPRESSED_KEY_LENGTH = 33;

    @Inject
    public SignatureExpanderImpl() {
        // Exists for DI
    }

    @Override
    public void expand(@NonNull final List<SignaturePair> sigPairs, @NonNull final Set<ExpandedSignaturePair> expanded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void expand(@NonNull final Key key, @NonNull final List<SignaturePair> originals, @NonNull final Set<ExpandedSignaturePair> expanded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Bytes decompressKey(@Nullable final Bytes keyBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a cryptographic {@link Key} and a list of {@link SignaturePair}s, find any {@link SignaturePair} such that
     * the type of the pair matches the type of the cryptographic key, and the prefix of the pair matches the initial
     * bytes of the cryptographic key.
     *
     * <p>Note that since the list has already been verified to contain no duplicates, and no pairs that are a strict
     * subset of other pairs, we can safely return the first match we find, since only one pair at most can possibly
     * match this key.
     *
     * @param key The cryptographic key to match against
     * @param pairs The list of signature pairs to search
     * @return The matching signature pair, or {@code null} if no match is found
     */
    @Nullable
    private SignaturePair findMatch(@NonNull final Key key, @NonNull final List<SignaturePair> pairs) {
        for (final var pair : pairs) {
            final var prefix = pair.pubKeyPrefix();
            final var sigType = pair.signature().kind();
            switch(sigType) {
                case ED25519 ->
                    {
                        // Only match ED25519 signatures with ED25519 keys.
                        final var matchingKeyType = key.key().kind() == KeyOneOfType.ED25519;
                        // Valid ED25519 keys have a max length of 32 bytes.
                        final var validPrefixLength = prefix.length() <= ED25519_KEY_LENGTH;
                        if (matchingKeyType && validPrefixLength && key.ed25519OrThrow().matchesPrefix(prefix)) {
                            return pair;
                        }
                    }
                case ECDSA_SECP256K1 ->
                    {
                        // Only match ECDSA_SECP256K1 signatures with ECDSA_SECP256K1 keys.
                        final var matchingKeyType = key.key().kind() == KeyOneOfType.ECDSA_SECP256K1;
                        // Valid ECDSA_SECP256K1 keys have a max length of 33 bytes.
                        final var validPrefixLength = prefix.length() <= ECDSA_COMPRESSED_KEY_LENGTH;
                        if (matchingKeyType && validPrefixLength && key.ecdsaSecp256k1OrThrow().matchesPrefix(prefix)) {
                            return pair;
                        }
                    }
                case CONTRACT, ECDSA_384, RSA_3072, UNSET ->
                    {
                        // Skip these signature types. They never match.
                    }
            }
        }
        return null;
    }

    @NonNull
    public static Key asKey(@NonNull final SignaturePair pair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
