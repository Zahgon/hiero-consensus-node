// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.sun.jna.ptr.LongByReference;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import org.bouncycastle.jcajce.provider.digest.Keccak;
import org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1;

public class MiscCryptoUtils {

    private static final int EVM_ADDRESS_SIZE = 20;

    /**
     * Record for caching thread local variables to avoid allocating memory for each verification.
     */
    private record ThreadLocalCache(LibSecp256k1.secp256k1_pubkey pubKey, byte[] uncompressedPublicKeyInput, ByteBuffer uncompressedPublicKeyByteBuffer, LongByReference length) {

        public ThreadLocalCache() {
            this(new LibSecp256k1.secp256k1_pubkey(), new byte[ECDSA_UNCOMPRESSED_KEY_SIZE_WITH_HEADER_BYTE], ByteBuffer.allocate(ECDSA_UNCOMPRESSED_KEY_SIZE_WITH_HEADER_BYTE), new LongByReference());
            // set the type header byte for uncompressed public keys, this is always the same
            uncompressedPublicKeyInput[0] = 0x04;
        }
    }

    /**
     * Length of an uncompressed ECDSA public key
     */
    private static final int ECDSA_UNCOMPRESSED_KEY_SIZE = 64;

    /**
     * Length of an uncompressed ECDSA public key including a header byte
     */
    private static final int ECDSA_UNCOMPRESSED_KEY_SIZE_WITH_HEADER_BYTE = ECDSA_UNCOMPRESSED_KEY_SIZE + 1;

    /**
     * Thread local caches to avoid allocating memory for each verification. They will leak memory for each thread used
     * for verification but only just over 100 bytes to totally worth it.
     */
    private static final ThreadLocal<ThreadLocalCache> CACHE = ThreadLocal.withInitial(ThreadLocalCache::new);

    private MiscCryptoUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static byte[] keccak256DigestOf(final byte[] msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes keccak256DigestOf(final Bytes msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] decompressSecp256k1(final byte[] compressedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] compressSecp256k1(final byte[] decompressedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] extractEvmAddressFromDecompressedECDSAKey(final byte[] decompressedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
