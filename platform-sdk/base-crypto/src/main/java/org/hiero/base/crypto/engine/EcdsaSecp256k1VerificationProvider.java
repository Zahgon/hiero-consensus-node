// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto.engine;

import static com.swirlds.logging.legacy.LogMarker.TESTING_EXCEPTIONS;
import static org.hiero.base.utility.CommonUtils.hex;
import com.swirlds.logging.legacy.LogMarker;
import java.security.NoSuchAlgorithmException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hiero.base.crypto.CryptographyException;
import org.hiero.base.crypto.SignatureType;
import org.hiero.base.crypto.TransactionSignature;

/**
 * Implementation of a ECDSA_SECP256K1 signature verification provider. This implementation only supports
 * ECDSA_SECP256K1 signatures.
 */
public class EcdsaSecp256k1VerificationProvider extends CachingOperationProvider<TransactionSignature, Void, Boolean, EcdsaSecp256k1Verifier, SignatureType> {

    private static final Logger logger = LogManager.getLogger(EcdsaSecp256k1VerificationProvider.class);

    /**
     * Default Constructor.
     */
    public EcdsaSecp256k1VerificationProvider() {
        super();
    }

    protected boolean compute(final byte[] message, final byte[] signature, final byte[] publicKey, final SignatureType algorithmType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EcdsaSecp256k1Verifier handleAlgorithmRequired(final SignatureType algorithmType) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Boolean handleItem(final EcdsaSecp256k1Verifier algorithm, final SignatureType algorithmType, final TransactionSignature sig, final Void optionalData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean verified(final EcdsaSecp256k1Verifier algorithm, final SignatureType algorithmType, final byte[] message, final byte[] signature, final byte[] publicKey) {
        final boolean isValid = algorithm.verify(signature, message, publicKey);
        if (!isValid && logger.isDebugEnabled()) {
            logger.debug(TESTING_EXCEPTIONS.getMarker(), "Adv Crypto Subsystem: Signature Verification Failure for signature type {}" + " [ publicKey = {}, signature = {} ]", algorithmType, hex(publicKey), hex(signature));
        }
        return isValid;
    }
}
