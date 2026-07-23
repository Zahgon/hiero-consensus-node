// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import java.security.PublicKey;

public enum KeyType {

    EC(1, "SunEC"), RSA(2, "BC");

    private final int algorithmIdentifier;

    private final String provider;

    KeyType(int algorithmIdentifier, String provider) {
        this.algorithmIdentifier = algorithmIdentifier;
        this.provider = provider;
    }

    String getAlgorithmName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAlgorithmIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static KeyType getKeyType(int algorithmIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static KeyType getKeyType(PublicKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
