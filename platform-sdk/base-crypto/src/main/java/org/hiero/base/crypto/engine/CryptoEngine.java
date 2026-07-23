// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto.engine;

import com.swirlds.logging.legacy.LogMarker;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.List;
import java.util.Objects;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.hiero.base.crypto.Cryptography;
import org.hiero.base.crypto.CryptographyException;
import org.hiero.base.crypto.Hash;
import org.hiero.base.crypto.Message;
import org.hiero.base.crypto.SerializableHashable;
import org.hiero.base.crypto.SignatureType;
import org.hiero.base.crypto.TransactionSignature;
import org.hiero.base.crypto.VerificationStatus;
import org.hiero.base.io.SelfSerializable;

public class CryptoEngine implements Cryptography {

    static {
        // Register the BouncyCastle Provider instance with the JVM
        Security.addProvider(new BouncyCastleProvider());
    }

    /**
     * The digest provider instance that is used to generate hashes of SelfSerializable objects.
     */
    private final SerializationDigestProvider serializationDigestProvider;

    /**
     * The digest provider instance that is used to generate running hashes.
     */
    private final RunningHashProvider runningHashProvider;

    /**
     * The digest provider instance that is used to compute hashes of {@link Message} instances and byte arrays.
     */
    private final DigestProvider digestProvider;

    /**
     * The verification provider used to perform signature verification of {@link TransactionSignature} instances.
     */
    private final Ed25519VerificationProvider ed25519VerificationProvider;

    /**
     * The verification provider used to perform signature verification of {@link TransactionSignature} instances.
     */
    private final EcdsaSecp256k1VerificationProvider ecdsaSecp256k1VerificationProvider;

    /**
     * Constructor.
     */
    public CryptoEngine() {
        this.digestProvider = new DigestProvider();
        this.ed25519VerificationProvider = new Ed25519VerificationProvider();
        this.ecdsaSecp256k1VerificationProvider = new EcdsaSecp256k1VerificationProvider();
        this.serializationDigestProvider = new SerializationDigestProvider();
        this.runningHashProvider = new RunningHashProvider();
    }

    /**
     * Common private utility method for performing synchronous signature verification.
     *
     * @param signature the signature to be verified
     * @param provider  the underlying provider to be used
     * @return true if the signature is valid; otherwise false
     */
    private static boolean verifySyncInternal(final TransactionSignature signature, final OperationProvider<TransactionSignature, Void, Boolean, ?, SignatureType> provider) {
        final boolean isValid;
        try {
            isValid = provider.compute(signature, signature.getSignatureType());
            signature.setSignatureStatus(isValid ? VerificationStatus.VALID : VerificationStatus.INVALID);
        } catch (final NoSuchAlgorithmException ex) {
            throw new CryptographyException(ex, LogMarker.EXCEPTION);
        }
        return isValid;
    }

    @NonNull
    @Override
    public Hash digestSync(@NonNull final byte[] message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] digestBytesSync(@NonNull final SelfSerializable serializable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Hash digestSync(@NonNull final SerializableHashable serializableHashable, final boolean setHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public byte[] digestBytesSync(@NonNull final byte[] message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifySync(@NonNull final TransactionSignature signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifySync(@NonNull final List<TransactionSignature> signatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean verifySync(@NonNull final byte[] data, @NonNull final byte[] signature, @NonNull final byte[] publicKey, @NonNull final SignatureType signatureType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Hash calcRunningHash(@NonNull final Hash runningHash, @NonNull final Hash newHashToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Common private utility method for performing synchronous digest computations.
     *
     * @param message  the message contents to be hashed
     * @param provider the underlying provider to be used
     * @return the cryptographic hash for the given message contents
     */
    @NonNull
    private byte[] digestSyncInternal(@NonNull final byte[] message, @NonNull final DigestProvider provider) {
        Objects.requireNonNull(message, "message must not be null");
        Objects.requireNonNull(provider, "provider must not be null");
        try {
            return provider.compute(message, Cryptography.DEFAULT_DIGEST_TYPE);
        } catch (final NoSuchAlgorithmException ex) {
            throw new CryptographyException(ex, LogMarker.EXCEPTION);
        }
    }
}
