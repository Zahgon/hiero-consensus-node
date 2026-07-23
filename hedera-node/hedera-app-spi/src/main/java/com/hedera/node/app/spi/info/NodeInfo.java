// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.spi.info;

import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

/**
 * Summarizes useful information about the nodes in the AddressBook from the Platform. In
 * the future, there may be events that require re-reading the book; but at present nodes may treat
 * the initializing book as static.
 */
public interface NodeInfo {

    default boolean zeroWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the node ID. This is a separate identifier from the node's account. This IS NOT IN ANY WAY related to the
     * node AccountID.
     *
     * <p>FUTURE: Should we expose NodeId from the platform? It would make this really hard to misuse as the node
     * accountID, whereas as a long, it could be.
     *
     * @return The node ID.
     */
    long nodeId();

    /**
     * Returns the account ID corresponding with this node.
     *
     * @return the account ID of the node.
     * @throws IllegalStateException if the book did not contain the id, or was missing an account for the id
     */
    AccountID accountId();

    /**
     * The stake weight of this node.
     * @return the stake weight
     */
    long weight();

    /**
     * The signing x509 certificate bytes of the member
     * @return the signing x509 certificate bytes
     */
    Bytes sigCertBytes();

    /**
     * The list of gossip endpoints of this node, as known by the internal and external worlds.
     * This has an IP address and port.
     *
     * @return The host name (IP Address) of this node
     */
    List<ServiceEndpoint> gossipEndpoints();

    /**
     * The list of HAPI endpoints of this node.
     */
    @NonNull
    List<ServiceEndpoint> hapiEndpoints();

    /**
     * Declines node reward if true
     * @return if node declines rewards
     */
    boolean declineReward();

    default X509Certificate sigCert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    default Bytes grpcCertHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
