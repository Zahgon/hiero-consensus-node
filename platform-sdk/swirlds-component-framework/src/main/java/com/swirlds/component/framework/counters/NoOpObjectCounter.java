// SPDX-License-Identifier: Apache-2.0
package com.swirlds.component.framework.counters;

/**
 * A counter that doesn't actually count. Saves us from having to do a (counter == null) check in the standard case.
 */
public class NoOpObjectCounter extends ObjectCounter {

    private static final NoOpObjectCounter INSTANCE = new NoOpObjectCounter();

    public static NoOpObjectCounter getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructor.
     */
    private NoOpObjectCounter() {
    }

    @Override
    public void onRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean attemptOnRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forceOnRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void offRamp(final long delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void waitUntilEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
