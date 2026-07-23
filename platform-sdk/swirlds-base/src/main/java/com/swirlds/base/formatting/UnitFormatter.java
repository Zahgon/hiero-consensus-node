// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.formatting;

import com.swirlds.base.units.Unit;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * This class generates formatted strings for numbers with units.
 */
public class UnitFormatter {

    private boolean abbreviate = true;

    private int decimalPlaces = 1;

    private boolean showUnit = true;

    private boolean showSpaceInBetween = true;

    private UnitFormat unitFormat = UnitFormat.SINGLE_SIMPLIFIED;

    private Long longQuantity;

    private Double doubleQuantity;

    private final Unit<?> unit;

    /**
     * The lowest unit that will be displayed when using the MULTI_SIMPLIFIED format. This value must not be set if
     * a {@link #unitCount} is set.
     */
    private Unit<?> lowestUnit;

    /**
     * The number of units that will be displayed when using the MULTI_SIMPLIFIED format. This value must not be set if
     * a {@link #lowestUnit} is set.
     */
    private int unitCount;

    /**
     * Create a new unit formatter.
     *
     * @param quantity the quantity
     * @param unit     the unit of the quantity
     */
    public UnitFormatter(final long quantity, final Unit<?> unit) {
        setQuantity(quantity);
        this.unit = unit;
    }

    /**
     * Create a new unit formatter.
     *
     * @param quantity the quantity
     * @param unit     the unit of the quantity
     */
    public UnitFormatter(final double quantity, final Unit<?> unit) {
        setQuantity(quantity);
        this.unit = unit;
    }

    /**
     * Create a new unit formatter.
     */
    public UnitFormatter(final Unit<?> unit) {
        setQuantity(0L);
        this.unit = unit;
    }

    @NonNull
    public UnitFormatter setUnitFormat(@NonNull final UnitFormat unitFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setQuantity(final long quantity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setQuantity(final double quantity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setAbbreviate(final boolean abbreviate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setDecimalPlaces(final int decimalPlaces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setShowUnit(final boolean showUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setLowestUnit(@NonNull final Unit<?> lowestUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setUnitCount(final int unitCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public UnitFormatter setShowSpaceInBetween(final boolean showSpaceInBetween) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String render() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks whether the given quantity string requires a plural unit
     * <p>
     * Any number other than 1.0 is considered to be plural.
     *
     * @param quantityString the quantity string
     * @return true if the quantity string requires a plural unit
     */
    private boolean isQuantityPlural(@NonNull final String quantityString) {
        return Double.parseDouble(quantityString.replace(",", "")) != 1.0;
    }

    /**
     * Append the unit to the string builder.
     *
     * @param stringBuilder  the string builder to append to
     * @param quantityString the quantity string
     * @param finalUnit      the unit to append
     */
    private void appendUnit(@NonNull final StringBuilder stringBuilder, @NonNull final String quantityString, @NonNull final Unit<?> finalUnit) {
        if (showSpaceInBetween) {
            stringBuilder.append(" ");
        }
        if (abbreviate) {
            stringBuilder.append(finalUnit.getAbbreviation());
        } else {
            if (isQuantityPlural(quantityString)) {
                stringBuilder.append(finalUnit.getPluralName());
            } else {
                stringBuilder.append(finalUnit.getName());
            }
        }
    }

    /**
     * Format the number with no unit simplification. The printed unit will be the original unit
     *
     * @param stringBuilder the string builder to write the rendered string to
     */
    private void formatWithUnsimplifiedUnit(@NonNull final StringBuilder stringBuilder) {
        final double quantity = longQuantity == null ? doubleQuantity : (double) longQuantity;
        final String quantityString = StringFormattingUtils.commaSeparatedNumber(quantity, decimalPlaces);
        stringBuilder.append(quantityString);
        if (showUnit) {
            appendUnit(stringBuilder, quantityString, unit);
        }
    }

    /**
     * Format the number with a single simplified unit
     *
     * @param stringBuilder the string builder to write the rendered string to
     */
    private void formatWithSingleSimplifiedUnit(@NonNull final StringBuilder stringBuilder) {
        final Unit.SimplifiedQuantity<?> simplifiedQuantity;
        if (longQuantity == null) {
            simplifiedQuantity = unit.simplify(doubleQuantity);
        } else {
            simplifiedQuantity = unit.simplify(longQuantity);
        }
        final String quantityString = StringFormattingUtils.commaSeparatedNumber(simplifiedQuantity.quantity(), decimalPlaces);
        stringBuilder.append(quantityString);
        if (showUnit) {
            appendUnit(stringBuilder, quantityString, simplifiedQuantity.unit());
        }
    }

    /**
     * Add a term to the string builder, and return the remainder
     *
     * @param stringBuilder    the string builder to write the rendered string to
     * @param startingQuantity the starting quantity
     * @param finalUnitOrdinal the lowest unit ordinal that may be displayed
     * @return the remainder
     */
    @NonNull
    private Unit.SimplifiedQuantity<?> addTerm(@NonNull final StringBuilder stringBuilder, @NonNull final Unit.SimplifiedQuantity<?> startingQuantity, int finalUnitOrdinal) {
        final long roundedDownQuantity = (long) startingQuantity.quantity();
        final Unit.SimplifiedQuantity<?> remainder = new Unit.SimplifiedQuantity<>(startingQuantity.quantity() - roundedDownQuantity, startingQuantity.unit());
        final Unit.SimplifiedQuantity<?> simplifiedRemainder = remainder.unit().simplify(remainder.quantity());
        final String termString;
        if (simplifiedRemainder.unit().ordinal() < finalUnitOrdinal) {
            termString = StringFormattingUtils.commaSeparatedNumber(startingQuantity.quantity(), decimalPlaces);
        } else {
            termString = StringFormattingUtils.commaSeparatedNumber(roundedDownQuantity, 0);
        }
        stringBuilder.append(termString);
        // multi simplified format always displays the unit
        appendUnit(stringBuilder, termString, startingQuantity.unit());
        return simplifiedRemainder;
    }

    /**
     * Format the number with multiple units.
     *
     * @param stringBuilder the string builder to write the rendered string to
     */
    private void formatWithMultiSimplifiedUnits(@NonNull final StringBuilder stringBuilder) {
        double originalQuantity = longQuantity == null ? doubleQuantity : (double) longQuantity;
        final Unit.SimplifiedQuantity<?> firstTerm = new Unit.SimplifiedQuantity<>(originalQuantity, unit).unit().simplify(originalQuantity);
        final int finalUnitOrdinal;
        if (lowestUnit != null) {
            finalUnitOrdinal = lowestUnit.ordinal();
        } else if (unitCount != 0) {
            finalUnitOrdinal = Math.max(0, firstTerm.unit().ordinal() - unitCount + 1);
        } else {
            finalUnitOrdinal = unit.ordinal();
        }
        Unit.SimplifiedQuantity<?> remainder = addTerm(stringBuilder, firstTerm, finalUnitOrdinal);
        while (remainder.unit().ordinal() >= finalUnitOrdinal) {
            stringBuilder.append(" ");
            remainder = addTerm(stringBuilder, remainder, finalUnitOrdinal);
        }
    }

    public void render(@NonNull final StringBuilder stringBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
