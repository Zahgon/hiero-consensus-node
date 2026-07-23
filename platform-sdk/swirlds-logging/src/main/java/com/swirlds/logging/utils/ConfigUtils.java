// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.utils;

import static com.swirlds.logging.utils.ConfigUtils.DataUnit.BYTE;
import static com.swirlds.logging.utils.ConfigUtils.DataUnit.GIGA_BYTE;
import static com.swirlds.logging.utils.ConfigUtils.DataUnit.KILO_BYTE;
import static com.swirlds.logging.utils.ConfigUtils.DataUnit.MEGA_BYTE;
import static com.swirlds.logging.utils.ConfigUtils.DataUnit.TERA_BYTE;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;

/**
 * Ad-hoc configuration utilities.
 * to-be-fixed: #12310
 * @deprecated Do not extend this class as this should become behaviour of the config api.
 */
@Deprecated(forRemoval = true)
public class ConfigUtils {

    // FUTURE-WORK move all this as features of the config module.
    private ConfigUtils() {
    }

    @NonNull
    public static <T> T configValueOrElse(@NonNull final Configuration configuration, @NonNull final String propertyName, @NonNull final Class<T> propertyType, @NonNull final T orElseValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Long readDataSizeInBytes(@NonNull final Configuration configuration, @NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public record DataSize(long value, DataUnit unit) {

        @NonNull
        public static DataSize parseFrom(@NonNull final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long asBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum DataUnit {

        BYTE(""), KILO_BYTE("kb"), MEGA_BYTE("mb"), GIGA_BYTE("gb"), TERA_BYTE("tb");

        final String symbol;

        DataUnit(@NonNull final String symbol) {
            this.symbol = symbol;
        }

        public long convertToBytes(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double convertFromBytes(double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double convertTo(DataUnit targetUnit, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getSymbol() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getValueFromString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
