// SPDX-License-Identifier: Apache-2.0
package com.swirlds.base.units;

import static com.swirlds.base.units.UnitConstants.BYTES_TO_BITS;
import com.swirlds.base.units.internal.UnitConverter;

/**
 * Units for measurements of data quantity.
 */
public enum DataUnit implements Unit<DataUnit> {

    UNIT_BITS(1, "bit", "b"),
    UNIT_BYTES(BYTES_TO_BITS, "byte", "B"),
    UNIT_KILOBYTES(1024, "kilobyte", "KB"),
    UNIT_MEGABYTES(1024, "megabyte", "MB"),
    UNIT_GIGABYTES(1024, "gigabyte", "GB"),
    UNIT_TERABYTES(1024, "terabyte", "TB"),
    UNIT_PETABYTES(1024, "petabyte", "PB");

    private static final UnitConverter<DataUnit> converter = new UnitConverter<>(DataUnit.values());

    private final int conversionFactor;

    private final String name;

    private final String abbreviation;

    DataUnit(final int conversionFactor, final String name, final String abbreviation) {
        this.conversionFactor = conversionFactor;
        this.name = name;
        this.abbreviation = abbreviation;
    }

    @Override
    public SimplifiedQuantity<DataUnit> simplify(final double quantity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double convertTo(final double quantity, final DataUnit to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double convertTo(final long quantity, final DataUnit to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getConversionFactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPluralName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAbbreviation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
