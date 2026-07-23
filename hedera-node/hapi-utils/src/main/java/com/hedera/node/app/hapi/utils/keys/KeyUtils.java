// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.hapi.utils.keys;

import static com.hedera.node.app.hapi.utils.keys.Ed25519Utils.isValidEd25519Key;
import static com.hedera.node.app.hapi.utils.keys.Secp256k1Utils.isValidEcdsaSecp256k1Key;
import static com.hedera.node.app.hapi.utils.keys.Secp256k1Utils.isValidEvmAddress;
import com.hedera.hapi.node.base.ContractID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.KeyList;
import com.hedera.hapi.node.base.ThresholdKey;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.DrbgParameters;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openssl.PKCS8Generator;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.bouncycastle.openssl.jcajce.JcaPEMWriter;
import org.bouncycastle.openssl.jcajce.JcaPKCS8Generator;
import org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8DecryptorProviderBuilder;
import org.bouncycastle.openssl.jcajce.JceOpenSSLPKCS8EncryptorBuilder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.pkcs.PKCS8EncryptedPrivateKeyInfo;
import org.bouncycastle.pkcs.PKCSException;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;

/**
 * Utility class for working with algorithm-agnostic cryptographic keys
 */
public final class KeyUtils {

    public static final Key IMMUTABILITY_SENTINEL_KEY = Key.newBuilder().keyList(KeyList.DEFAULT).build();

    public static final String TEST_CLIENTS_PREFIX = "hedera-node" + File.separator + "test-clients" + File.separator;

    public static final Provider BC_PROVIDER = new BouncyCastleProvider();

    private static final int ENCRYPTOR_ITERATION_COUNT = 10_000;

    private static final String RESOURCE_PATH_SEGMENT = "src/main/resource";

    private static final int MAX_PEM_BYTES = 64 * 1024;

    public static final String ENCRYPTED_PRIVATE_KEY = "ENCRYPTED PRIVATE KEY";

    private KeyUtils() {
        throw new UnsupportedOperationException("Utility Class");
    }

    private static final DrbgParameters.Instantiation DRBG_INSTANTIATION = DrbgParameters.instantiation(256, DrbgParameters.Capability.RESEED_ONLY, null);

    public static Path relocatedIfNotPresentInWorkingDir(final Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File relocatedIfNotPresentInWorkingDir(final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static File relocatedIfNotPresentWithCurrentPathPrefix(final File file, final String firstSegmentToRelocate, final String newPathPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends PrivateKey> T readKeyFrom(final File pem, final String passphrase, final Provider pemKeyProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends PrivateKey> T readKeyFrom(@NonNull final InputStream in, @NonNull final String passphrase, @NonNull final Provider pemKeyProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeKeyTo(final PrivateKey key, final String pemLoc, final String passphrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEmpty(@Nullable final Key pbjKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the given key is empty.
     * For a KeyList type checks if the list is empty.
     * For a ThresholdKey type checks if the list is empty.
     * For an Ed25519 or EcdsaSecp256k1 type checks if there are zero bytes.
     * @param pbjKey the key to check
     * @param honorImmutable if true, the key is NOT considered EMPTY if it is the IMMUTABILITY_SENTINEL_KEY
     * @return true if the key is empty, false otherwise
     */
    private static boolean isEmptyInternal(@Nullable final Key pbjKey, boolean honorImmutable) {
        if (pbjKey == null) {
            return true;
        }
        final var key = pbjKey.key();
        if (key == null || Key.KeyOneOfType.UNSET.equals(key.kind())) {
            return true;
        }
        if (honorImmutable && IMMUTABILITY_SENTINEL_KEY.equals(pbjKey)) {
            return false;
        }
        if (pbjKey.hasKeyList()) {
            final var keyList = (KeyList) key.value();
            if (keyList.keys().isEmpty()) {
                return true;
            }
            for (final var k : keyList.keys()) {
                if (!isEmpty(k)) {
                    return false;
                }
            }
            return true;
        } else if (pbjKey.hasThresholdKey()) {
            final var thresholdKey = (ThresholdKey) key.value();
            if ((!thresholdKey.hasKeys() || thresholdKey.keys().keys().size() == 0)) {
                return true;
            }
            for (final var k : thresholdKey.keys().keys()) {
                if (!isEmpty(k)) {
                    return false;
                }
            }
            return true;
        } else if (pbjKey.hasEd25519()) {
            return ((Bytes) key.value()).length() == 0;
        } else if (pbjKey.hasEcdsaSecp256k1()) {
            return ((Bytes) key.value()).length() == 0;
        } else if (pbjKey.hasDelegatableContractId() || pbjKey.hasContractID()) {
            return ((ContractID) key.value()).contractNumOrElse(0L) == 0 && ((ContractID) key.value()).evmAddressOrElse(Bytes.EMPTY).length() == 0L;
        }
        // ECDSA_384 and RSA_3072 are not supported yet
        return true;
    }

    public static boolean isValid(@Nullable final Key pbjKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrivateKey readUnknownTypeKeyFrom(final File pem, final String passphrase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrivateKey readUnknownTypeKeyFrom(final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String withDedupedHederaNodePathSegments(@NonNull final String loc) {
        final var firstSegmentI = loc.indexOf("hedera-node");
        if (firstSegmentI == -1) {
            return loc;
        }
        final var lastSegmentI = loc.lastIndexOf("hedera-node");
        if (lastSegmentI != firstSegmentI) {
            return loc.substring(0, firstSegmentI) + loc.substring(lastSegmentI);
        } else {
            return loc;
        }
    }
}
