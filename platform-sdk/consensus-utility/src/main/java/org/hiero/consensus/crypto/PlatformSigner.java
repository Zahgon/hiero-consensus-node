// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.crypto;

import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import org.hiero.base.crypto.BytesSigner;
import org.hiero.base.crypto.Signature;
import org.hiero.base.crypto.SignatureType;
import org.hiero.base.crypto.Signer;
import org.hiero.base.crypto.SigningFactory;
import org.hiero.base.crypto.SigningSchema;
import org.hiero.consensus.model.node.KeysAndCerts;

/**
 * An instance capable of signing data with the platforms private signing key. This class is not thread safe.
 */
public class PlatformSigner implements Signer, BytesSigner {

    private final BytesSigner signer;

    private final SignatureType signatureType;

    /**
     * @param keysAndCerts the platform's keys and certificates
     */
    public PlatformSigner(@NonNull final KeysAndCerts keysAndCerts) {
        this.signer = SigningFactory.createSigner(keysAndCerts.sigKeyPair());
        final SigningSchema schema = SigningSchema.fromKeyType(keysAndCerts.sigKeyPair().getPrivate());
        this.signatureType = switch(schema) {
            case RSA ->
                SignatureType.RSA;
            case ED25519 ->
                SignatureType.ED25519;
        };
    }

    @Override
    @NonNull
    public Signature sign(@NonNull final byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Bytes sign(@NonNull final Bytes data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
