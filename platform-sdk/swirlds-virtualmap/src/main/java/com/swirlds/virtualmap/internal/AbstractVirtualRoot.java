// SPDX-License-Identifier: Apache-2.0
package com.swirlds.virtualmap.internal;

import com.swirlds.base.state.Mutable;
import org.hiero.base.AbstractReservable;
import org.hiero.base.crypto.Hash;

/**
 * This class implements boilerplate functionality for a VirtualRoot.
 */
public abstract class AbstractVirtualRoot extends AbstractReservable implements Mutable, VirtualRoot {

    private boolean immutable;

    private Hash hash = null;

    protected AbstractVirtualRoot() {
        immutable = false;
    }

    @Override
    public Hash getHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHash(final Hash hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImmutable(final boolean immutable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void destroyNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onDestroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
