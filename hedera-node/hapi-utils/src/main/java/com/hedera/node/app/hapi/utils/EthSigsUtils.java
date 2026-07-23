// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import static java.lang.System.arraycopy;
import static java.util.Objects.requireNonNull;
import static org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1.CONTEXT;
import static org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1.SECP256K1_EC_UNCOMPRESSED;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.sun.jna.ptr.LongByReference;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.ByteBuffer;
import org.bouncycastle.jcajce.provider.digest.Keccak;
import org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1;

/**
 * Utility class for recovering EVM addresses from keys.
 */
public final class EthSigsUtils {

    private EthSigsUtils() {
    }

    public static byte[] recoverAddressFromPrivateKey(@NonNull final byte[] privateKeyBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] recoverAddressFromPubKey(@NonNull final byte[] pubKeyBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Bytes recoverAddressFromPubKey(@NonNull final Bytes pubKeyBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] recoverAddressFromPubKey(@NonNull final LibSecp256k1.secp256k1_pubkey pubKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
