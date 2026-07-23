// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils;

import static org.hiero.base.crypto.SignatureType.ECDSA_SECP256K1;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPrivateKey;
import net.i2p.crypto.eddsa.EdDSAEngine;
import net.i2p.crypto.eddsa.EdDSAPrivateKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public final class SignatureGenerator {

    private SignatureGenerator() {
        throw new UnsupportedOperationException("Utility Class");
    }

    public static final Provider BOUNCYCASTLE_PROVIDER = new BouncyCastleProvider();

    public static byte[] signBytes(final byte[] msg, final PrivateKey privateKey) throws InvalidKeyException, SignatureException, NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static byte[] rawEcdsaSigFromAsn1Der(final byte[] derSig) {
        final var rLenIndex = 3;
        final var rawBytes = new byte[64];
        final var origRLen = derSig[rLenIndex] & 0xff;
        int finalRLen = origRLen;
        int rStart = rLenIndex + 1;
        while (finalRLen > 32) {
            rStart++;
            finalRLen--;
        }
        System.arraycopy(derSig, rStart, rawBytes, 32 - finalRLen, Math.min(32, origRLen));
        final var sLenPos = rLenIndex + (derSig[rLenIndex] & 0xff) + 2;
        final var origSLen = derSig[sLenPos] & 0xff;
        int finalSLen = origSLen;
        int sStart = sLenPos + 1;
        while (finalSLen > 32) {
            sStart++;
            finalSLen--;
        }
        System.arraycopy(derSig, sStart, rawBytes, 32 + (32 - finalSLen), Math.min(32, origSLen));
        return rawBytes;
    }
}
