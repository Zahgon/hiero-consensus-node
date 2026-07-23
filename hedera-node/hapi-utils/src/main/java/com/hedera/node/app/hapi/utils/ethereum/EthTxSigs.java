// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.ethereum;

import static com.hedera.node.app.hapi.utils.EthSigsUtils.recoverAddressFromPubKey;
import static com.hedera.node.app.hapi.utils.ethereum.EthTxData.SECP256K1_EC_COMPRESSED;
import static org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1.CONTEXT;
import static org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1.secp256k1_ecdsa_recover;
import static org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1.secp256k1_ecdsa_recoverable_signature_parse_compact;
import com.esaulpaugh.headlong.rlp.RLPEncoder;
import com.esaulpaugh.headlong.util.Integers;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.sun.jna.ptr.LongByReference;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.apache.commons.codec.binary.Hex;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.jcajce.provider.digest.Keccak;
import org.hyperledger.besu.nativelib.secp256k1.LibSecp256k1;

public record EthTxSigs(byte[] publicKey, byte[] address) {

    private static final BigInteger N = SECNamedCurves.getByName("secp256k1").getN();

    public static EthTxSigs extractSignatures(EthTxData ethTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] calculateSignableMessage(EthTxData ethTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Legacy transactions do not support EIP1559, so only a single gasPrice field is present.
    // Additionally, they do not include access list information.
    static byte[] resolveLegacy(final EthTxData ethTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // A notable difference introduced in EIP1559 is the replacement of the gasPrice field
    // with maxPriorityGas and maxGas fields, enabling more granular control over transaction fees.
    // More details: https://eips.ethereum.org/EIPS/eip-1559
    static byte[] resolveEIP1559(final EthTxData ethTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // EIP2930 introduces the accessList field, which allows specifying a list of
    // addresses and storage keys the transaction will access.
    // More details: https://eips.ethereum.org/EIPS/eip-2930
    static byte[] resolveEIP2930(final EthTxData ethTx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static byte[] recoverCompressedPubKey(LibSecp256k1.secp256k1_pubkey pubKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LibSecp256k1.secp256k1_pubkey extractSig(int recId, byte[] r, byte[] s, byte[] message) {
        // The only meaningful recovery ids are 0 and 1 (even if the high order bytes
        // were used to encode the chain id, the parity is all that matters here)
        recId = Math.floorMod(recId, 2);
        byte[] dataHash = new Keccak.Digest256().digest(message);
        checkInBounds(r);
        checkInBounds(s);
        // The RLP library output won't include leading zeros, which means
        // a simple (r, s) concatenation breaks signature verification below
        byte[] signature = concatLeftPadded(r, s);
        final LibSecp256k1.secp256k1_ecdsa_recoverable_signature parsedSignature = new LibSecp256k1.secp256k1_ecdsa_recoverable_signature();
        if (secp256k1_ecdsa_recoverable_signature_parse_compact(CONTEXT, parsedSignature, signature, recId) == 0) {
            throw new IllegalArgumentException("Could not parse signature");
        }
        final LibSecp256k1.secp256k1_pubkey newPubKey = new LibSecp256k1.secp256k1_pubkey();
        if (secp256k1_ecdsa_recover(CONTEXT, newPubKey, parsedSignature, dataHash) == 0) {
            throw new IllegalArgumentException("Could not recover signature");
        } else {
            return newPubKey;
        }
    }

    @VisibleForTesting
    static byte[] concatLeftPadded(final byte[] r, final byte[] s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether the given curve point is in bounds for the Secp256k1 curve.
     * @param curvePoint the curve point to check
     */
    private static void checkInBounds(@NonNull byte[] curvePoint) {
        final var bi = new BigInteger(1, curvePoint);
        if (bi.compareTo(BigInteger.ONE) < 0) {
            throw new IllegalArgumentException("Curve point must be >= 1");
        }
        if (bi.compareTo(N) >= 0) {
            throw new IllegalArgumentException("Curve point must be < N");
        }
    }
}
