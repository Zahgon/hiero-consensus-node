// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

/**
 * Boilerplate implementation for the Hashable interface.
 */
public abstract class AbstractHashable implements Hashable {

    private Hash hash = null;

    @Override
    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHash(Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
