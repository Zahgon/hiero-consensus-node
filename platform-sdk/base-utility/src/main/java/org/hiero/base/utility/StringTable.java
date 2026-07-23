// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.utility;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;

/**
 * A formatted text table with a fluent API.
 *
 * <p>Columns can be named or headless, typed (int/float) or untyped (string),
 * and may carry a fixed value that is repeated in every row without consuming
 * a value from {@link #addRow}.
 */
public class StringTable {

    private enum ColumnType {

        STRING, INT, FLOAT
    }

    private static class ColumnDef {

        String header;

        ColumnType type = ColumnType.STRING;

        int width;

        int precision;

        String fixedValue;
    }

    private final List<ColumnDef> columns;

    private final List<Object[]> rows = new ArrayList<>();

    private StringTable(@NonNull final List<ColumnDef> columns) {
        this.columns = List.copyOf(columns);
    }

    public void addRow(@NonNull final Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    private static String formatCell(@NonNull final ColumnDef col, @NonNull final Object value) {
        if (col.fixedValue != null) {
            return col.fixedValue;
        }
        return switch(col.type) {
            case INT ->
                String.format("%d", ((Number) value).longValue());
            case FLOAT ->
                String.format("%." + col.precision + "f", ((Number) value).doubleValue());
            case STRING ->
                String.valueOf(value);
        };
    }

    @NonNull
    private static String padRight(@NonNull final String s, final int width) {
        return s.length() >= width ? s : s + " ".repeat(width - s.length());
    }

    @NonNull
    private static String padLeft(@NonNull final String s, final int width) {
        return s.length() >= width ? s : " ".repeat(width - s.length()) + s;
    }

    @NonNull
    public static Builder column(@NonNull final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fluent builder for {@link StringTable}.
     */
    public static class Builder {

        private final List<ColumnDef> columns = new ArrayList<>();

        private Builder() {
        }

        @NonNull
        private ColumnDef lastColumn() {
            return columns.getLast();
        }

        @NonNull
        public Builder column(@NonNull final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder column() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder typeFloat(final int width, final int precision) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder typeInt(final int width) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder withFixedValue(@NonNull final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public Builder fixedValue(@NonNull final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public StringTable build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
