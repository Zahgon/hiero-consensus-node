// SPDX-License-Identifier: Apache-2.0
package org.hiero.metrics.core;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * Represents a set of label values for a specific combination of dynamic labels.
 */
public final class LabelValues {

    static final LabelValues EMPTY = new LabelValues();

    private final String[] namesAndValues;

    private int hashCode = 0;

    /**
     * Create label values instance with where values are provided together with label names as single array of pairs.
     */
    LabelValues(String... namesAndValues) {
        this.namesAndValues = namesAndValues;
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
