// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import static org.hiero.base.crypto.SigningImplementation.ED25519_SODIUM;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.EnumMap;
import java.util.Map;
import org.hiero.base.crypto.internal.JcaSigner;
import org.hiero.base.crypto.internal.JcaVerifier;
import org.hiero.base.crypto.internal.SodiumSigner;
import org.hiero.base.crypto.internal.SodiumVerifier;

/**
 * Factory for creating instances to use for the supported signing schemas.
 */
public final class SigningFactory {

    private SigningFactory() {
    }

    /**
     * The default implementations to use for each schema.
     */
    private static final Map<SigningSchema, SigningImplementation> defaultImplementations = new EnumMap<>(Map.of(SigningSchema.RSA, SigningImplementation.RSA_BC, SigningSchema.ED25519, ED25519_SODIUM));

    @NonNull
    public static KeyPair generateKeyPair(@NonNull final SigningSchema signingSchema, @NonNull final SecureRandom secureRandom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BytesSigner createSigner(@NonNull final KeyPair keyPair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BytesSigner createSigner(@NonNull final SigningImplementation signType, @NonNull final KeyPair keyPair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BytesSignatureVerifier createVerifier(@NonNull final PublicKey publicKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static BytesSignatureVerifier createVerifier(@NonNull final SigningImplementation signType, @NonNull final PublicKey publicKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
