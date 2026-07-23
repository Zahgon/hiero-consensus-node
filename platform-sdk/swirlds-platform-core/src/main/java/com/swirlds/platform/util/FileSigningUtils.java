// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.util;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Objects;
import org.hiero.base.crypto.SignatureType;

/**
 * Class containing utilities for creating signature files
 */
public final class FileSigningUtils {

    /**
     * Hidden constructor for utility class
     */
    private FileSigningUtils() {
    }

    /**
     * The suffix to append to file name when generating corresponding signature file
     */
    public static final String SIGNATURE_FILE_NAME_SUFFIX = "_sig";

    /**
     * Type of the keyStore
     */
    private static final String KEYSTORE_TYPE = "pkcs12";

    @NonNull
    public static Path buildSignatureFilePath(@NonNull final Path destinationDirectory, @NonNull final Path sourceFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static byte[] signData(@NonNull final byte[] data, @NonNull final KeyPair keyPair) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static KeyPair loadPfxKey(@NonNull final Path keyFile, @NonNull final String password, @NonNull final String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
