// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.crypto;

import static org.hiero.consensus.crypto.KeyCertPurpose.AGREEMENT;
import static org.hiero.consensus.crypto.KeyCertPurpose.SIGNING;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Objects;
import java.util.stream.Stream;
import org.hiero.base.crypto.CryptoConstants;
import org.hiero.base.crypto.CryptoUtils;
import org.hiero.base.crypto.CryptographyException;
import org.hiero.consensus.crypto.KeyCertPurpose;
import org.hiero.consensus.model.node.NodeId;

/**
 * Public certificates for all the members of the network
 *
 * @param agrTrustStore
 * 		the trust store for all the sig certs (self-signed signing cert)
 * @param sigTrustStore
 * 		the trust store for all the enc certs (encryption cert, signed by signing key)
 */
public record PublicStores(KeyStore sigTrustStore, KeyStore agrTrustStore) {

    public PublicStores() throws KeyStoreException {
        this(CryptoUtils.createEmptyTrustStore(), CryptoUtils.createEmptyTrustStore());
    }

    public static PublicStores fromAllPublic(final KeyStore allPublic, final Iterable<NodeId> nodeIds) throws KeyStoreException, KeyLoadingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCertificate(final KeyCertPurpose type, final X509Certificate certificate, final NodeId nodeId) throws KeyStoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public X509Certificate getCertificate(final KeyCertPurpose type, final NodeId nodeId) throws KeyLoadingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
