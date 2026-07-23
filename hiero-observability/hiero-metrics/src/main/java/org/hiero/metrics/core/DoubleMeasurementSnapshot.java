// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.function.DoubleSupplier;

/**
 * A snapshot of a measurement that holds a {@code double} value.
 */
public final class DoubleMeasurementSnapshot extends MeasurementSnapshot {

    private double value;

    private final DoubleSupplier valueSupplier;

    public DoubleMeasurementSnapshot(@NonNull LabelValues dynamicLabelValues, DoubleSupplier valueSupplier) {
        super(dynamicLabelValues);
        this.valueSupplier = valueSupplier;
        update();
    }

    public double get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
