// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.crypto;

import static org.hiero.consensus.concurrent.manager.AdHocThreadManager.getStaticThreadManager;
import static org.hiero.consensus.crypto.KeyCertPurpose.AGREEMENT;
import static org.hiero.consensus.crypto.KeyCertPurpose.SIGNING;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.hiero.base.concurrent.futures.FutureUtils;
import org.hiero.base.crypto.CertificateUtils;
import org.hiero.base.crypto.CryptoConstants;
import org.hiero.base.crypto.DetRandomProvider;
import org.hiero.base.crypto.KeyGeneratingException;
import org.hiero.base.crypto.SigningFactory;
import org.hiero.base.crypto.SigningSchema;
import org.hiero.consensus.concurrent.framework.config.ThreadConfiguration;
import org.hiero.consensus.model.node.KeysAndCerts;
import org.hiero.consensus.model.node.NodeId;

/**
 * This class is responsible for generating the keys and certificates {@link KeysAndCerts} used in the system.
 * <p>
 * The algorithms and key sizes used here are chosen in accordance with the IAD-NSA Commercial National Security
 * Algorithm (CNSA) Suite, and TLS 1.2, as implemented by the SUN and SunEC security providers, using the JCE Unlimited
 * Strength Jurisdiction files. The TLS suite used here is called TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384. Java uses the
 * NIST p-384 curve specified by the CNSA for ECDH and ECDSA.
 */
public class KeysAndCertsGenerator {

    private static final int MASTER_KEY_MULTIPLIER = 157;

    private static final int SWIRLD_ID_MULTIPLIER = 163;

    private static final int BITS_IN_BYTE = 8;

    private static final int SIG_SEED = 2;

    private static final int AGR_SEED = 0;

    private KeysAndCertsGenerator() {
    }

    public static KeysAndCerts generate(final NodeId nodeId) throws NoSuchAlgorithmException, NoSuchProviderException, KeyStoreException, KeyGeneratingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static KeysAndCerts generate(final NodeId nodeId, @NonNull final SigningSchema schema) throws NoSuchAlgorithmException, NoSuchProviderException, KeyStoreException, KeyGeneratingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static KeysAndCerts generate(@NonNull final NodeId nodeId, @NonNull final SigningSchema schema, @NonNull final SecureRandom sigDetRandom, @NonNull final SecureRandom agrDetRandom) throws NoSuchAlgorithmException, NoSuchProviderException, KeyGeneratingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Map<NodeId, KeysAndCerts> generateKeysAndCerts(@NonNull final Collection<NodeId> nodeIds) throws ExecutionException, InterruptedException, KeyStoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static KeyPair generateAgreementKeyPair() throws NoSuchAlgorithmException, NoSuchProviderException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static byte[] intToBytes(final int value) {
        final byte[] dst = new byte[Integer.BYTES];
        for (int i = 0; i < Integer.BYTES; i++) {
            final int shift = i * 8;
            dst[i] = (byte) (0xff & (value >> shift));
        }
        return dst;
    }
}
