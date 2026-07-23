// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto.engine;

import static com.swirlds.logging.legacy.LogMarker.TESTING_EXCEPTIONS;
import static org.hiero.base.utility.CommonUtils.hex;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1;

/**
 * Verifies signatures created with an ECDSA(secp256k1) private key.
 */
public class EcdsaSecp256k1Verifier {

    /**
     * Record for caching thread local variables to avoid allocating memory for each verification.
     */
    private record ThreadLocalCache(LibSecp256k1.secp256k1_ecdsa_signature signature, LibSecp256k1.secp256k1_pubkey publicKey, byte[] uncompressedPublicKeyInput) {

        public ThreadLocalCache() {
            this(new LibSecp256k1.secp256k1_ecdsa_signature(), new LibSecp256k1.secp256k1_pubkey(), new byte[ECDSA_UNCOMPRESSED_KEY_SIZE_WITH_HEADER_BYTE]);
            // set the type header byte for uncompressed public keys, this is always the same
            uncompressedPublicKeyInput[0] = 0x04;
        }
    }

    /**
     * Length of a Keccak256 hash
     */
    public static final int ECDSA_KECCAK_256_SIZE = 32;

    /**
     * Length of an uncompressed ECDSA public key
     */
    public static final int ECDSA_UNCOMPRESSED_KEY_SIZE = 64;

    /**
     * Length of an ECDSA signature
     */
    public static final int ECDSA_SIGNATURE_SIZE = 64;

    /**
     * Length of an uncompressed ECDSA public key including a header byte
     */
    private static final int ECDSA_UNCOMPRESSED_KEY_SIZE_WITH_HEADER_BYTE = ECDSA_UNCOMPRESSED_KEY_SIZE + 1;

    /**
     * Thread local caches to avoid allocating memory for each verification. They will leak memory for each thread used
     * for verification but only just over 100 bytes to totally worth it.
     */
    private static final ThreadLocal<ThreadLocalCache> CACHE = ThreadLocal.withInitial(ThreadLocalCache::new);

    /**
     * Logger
     */
    private static final Logger logger = LogManager.getLogger(EcdsaSecp256k1Verifier.class);

    public boolean verify(@NonNull final byte[] rawSig, @NonNull final byte[] msgHash, @NonNull final byte[] pubKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
