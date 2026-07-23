// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.crypto;

import org.hiero.consensus.model.node.NodeId;
import org.hiero.consensus.node.NodeUtilities;

/**
 * Denotes which of the three purposes a key or certificate serves
 */
public enum KeyCertPurpose {

    SIGNING("s"), AGREEMENT("a");

    /**
     * the prefix used for certificate names
     */
    private final String prefix;

    KeyCertPurpose(final String prefix) {
        this.prefix = prefix;
    }

    public String storeName(final NodeId nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String prefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
