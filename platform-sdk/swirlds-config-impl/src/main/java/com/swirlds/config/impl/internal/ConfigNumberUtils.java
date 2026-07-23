// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.internal;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * Class that contains some utility methods regarding the usage of {@link Number} values.
 */
public final class ConfigNumberUtils {

    private ConfigNumberUtils() {
    }

    public static <T extends Number> int compare(@NonNull final T value, @NonNull final Class<T> valueType, @NonNull final Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getLongValue(@NonNull final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumber(@NonNull final Class<?> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
