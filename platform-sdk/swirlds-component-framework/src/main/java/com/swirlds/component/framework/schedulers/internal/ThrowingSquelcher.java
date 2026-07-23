// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.schedulers.internal;

/**
 * A squelcher object that does not support squelching.
 */
public class ThrowingSquelcher implements Squelcher {

    @Override
    public void startSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stopSquelching() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean shouldSquelch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
