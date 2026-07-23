// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.keys;

import static com.hedera.node.app.hapi.utils.keys.KeyUtils.BC_PROVIDER;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.hederahashgraph.api.proto.java.Key;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.File;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.interfaces.ECPrivateKey;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.spec.ECParameterSpec;
import org.bouncycastle.jce.spec.ECPrivateKeySpec;
import org.bouncycastle.math.ec.ECPoint;

/**
 * Useful methods for interacting with SECP256K1 ECDSA keys.
 */
public class Secp256k1Utils {

    public static final int ECDSA_SECP256K1_COMPRESSED_KEY_LENGTH = 33;

    private static final int EVM_ADDRESS_BYTE_LENGTH = 20;

    private static final byte ODD_PARITY = (byte) 0x03;

    private static final byte EVEN_PARITY = (byte) 0x02;

    static boolean isValidEvmAddress(@NonNull final ContractID contractId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] extractEcdsaPublicKey(final ECPrivateKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] getEvmAddressFromString(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] extractEcdsaPublicKey(final Key key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ECPrivateKey readECKeyFrom(final File pem, final String passphrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ECPrivateKey readECKeyFrom(@NonNull final InputStream in, @NonNull final String passphrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isValidEcdsaSecp256k1Key(@NonNull final Bytes key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ECPrivateKey readECKeyFrom(final byte[] keyBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
