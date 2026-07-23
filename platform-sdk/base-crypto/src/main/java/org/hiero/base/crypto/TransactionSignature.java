// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.base.utility.ToStringBuilder;
import java.util.HashMap;
import java.util.Objects;

/**
 * Encapsulates a cryptographic signature along with the public key to use during verification. In order to maintain the
 * overall throughput and latency profiles of the hashgraph implementation, this class is an immutable representation of
 * a cryptographic signature. Multiple overloaded constructors have been provided to facilitate ease of use when copying
 * an existing signature.
 */
public class TransactionSignature {

    /**
     * Signed message.
     */
    private final Bytes message;

    /**
     * The public key.
     */
    private final Bytes publicKey;

    /**
     * The signature.
     */
    private final Bytes signature;

    /**
     * The type of cryptographic algorithm used to create the signature.
     */
    private final SignatureType signatureType;

    /**
     * Indicates whether the signature is valid/invalid or has yet to be verified.
     */
    private VerificationStatus signatureStatus;

    /**
     * Constructs an immutable signature of the given cryptographic algorithm using the provided signature,
     * public key, and original message.
     *
     * @param message          a pointer to a byte buffer containing the message, signature, and public key
     * @param publicKey   the index where the public key begins in the contents array
     * @param signature        the index where the signature begins in the contents array
     * @param signatureType     the cryptographic algorithm used to create the signature
     */
    public TransactionSignature(final Bytes message, final Bytes publicKey, final Bytes signature, final SignatureType signatureType) {
        this.message = message;
        this.publicKey = publicKey;
        this.signature = signature;
        this.signatureType = signatureType;
        this.signatureStatus = VerificationStatus.UNKNOWN;
    }

    public Bytes getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes getPublicKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bytes getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SignatureType getSignatureType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VerificationStatus getSignatureStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSignatureStatus(final VerificationStatus signatureStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object obj) {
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
}
