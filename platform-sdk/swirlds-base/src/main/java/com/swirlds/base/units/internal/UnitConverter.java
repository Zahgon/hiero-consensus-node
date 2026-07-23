// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.units.internal;

import com.swirlds.base.units.Unit;
import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Boilerplate code for converting between units of the same type.
 *
 * @param <T> the type of the unit
 */
public class UnitConverter<T extends Unit<T>> {

    /**
     * Describes a unit with respect to the previous unit in the unit sequence.
     *
     * @param type   the type identifier for this unit
     * @param factor the number which the previous unit must be multiplied by in order to reach this unit
     * @param <T>    the unit family type for this unit
     */
    public record UnitConversion<T>(@NonNull T type, long factor) {
    }

    /**
     * An in-order sequence of units.
     */
    private final T[] types;

    /**
     * Factors for converting between units.
     */
    private final long[] factors;

    /**
     * Create a new unit converter.
     *
     * @param units an in-order array of units
     */
    @SuppressWarnings("unchecked")
    public UnitConverter(@NonNull final T... units) {
        factors = new long[units.length * units.length];
        types = (T[]) new Unit[units.length];
        for (final T from : units) {
            types[from.ordinal()] = from;
            for (final T to : units) {
                final int index = getConversionFactorIndex(from, to);
                factors[index] = 1;
                if (from.ordinal() > to.ordinal()) {
                    for (int i = from.ordinal(); i > to.ordinal(); i--) {
                        factors[index] *= units[i].getConversionFactor();
                    }
                } else {
                    for (int i = to.ordinal(); i > from.ordinal(); i--) {
                        factors[index] *= units[i].getConversionFactor();
                    }
                }
            }
        }
    }

    /**
     * Get the index in {@link #factors} for a particular conversion pair.
     *
     * @param to   the starting unit
     * @param from the resulting unit
     * @return the factor that should be multiplied or divided for the conversion
     */
    private int getConversionFactorIndex(@NonNull final Unit<T> to, @NonNull final Unit<T> from) {
        return to.ordinal() * types.length + from.ordinal();
    }

    @NonNull
    public Unit.SimplifiedQuantity<T> simplify(final double quantity, @NonNull final T unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double convertTo(final double quantity, @NonNull final T from, @NonNull final T to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double convertTo(final long quantity, @NonNull final T from, @NonNull final T to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
