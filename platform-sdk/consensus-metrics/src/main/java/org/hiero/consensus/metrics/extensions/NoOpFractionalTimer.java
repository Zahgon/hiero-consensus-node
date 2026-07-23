// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.extensions;

import com.swirlds.metrics.api.Metrics;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * A NoOp implementation of {@link FractionalTimer}.
 */
public class NoOpFractionalTimer implements FractionalTimer {

    private static final NoOpFractionalTimer INSTANCE = new NoOpFractionalTimer();

    private NoOpFractionalTimer() {
    }

    public static FractionalTimer getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerMetric(@NonNull Metrics metrics, @NonNull String category, @NonNull String name, @NonNull String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void activate(final long now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void activate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deactivate(final long now) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deactivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getActiveFraction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getAndReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
