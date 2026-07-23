// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.time.internal;

import com.swirlds.base.time.Time;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.time.Instant;

/**
 * An implementation of {@link Time} that will return the true wall clock time (according to the OS).
 */
public final class OSTime implements Time {

    private static final class InstanceHolder {

        private static final Time INSTANCE = new OSTime();
    }

    private OSTime() {
    }

    @NonNull
    public static Time getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long nanoTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long currentTimeMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Instant now() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
