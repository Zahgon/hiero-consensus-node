// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.schedulers.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * A squelcher that actually supports squelching.
 */
public class DefaultSquelcher implements Squelcher {

    /**
     * Whether or not tasks should actively be squelched.
     */
    private final AtomicBoolean squelchFlag = new AtomicBoolean(false);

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
