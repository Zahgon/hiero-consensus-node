// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.converters;

import com.swirlds.config.api.converter.ConfigConverter;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Objects;

/**
 * Implementation of {@code ConfigConverter} specifically for converting enums.
 */
public class EnumConverter<T extends Enum<T>> implements ConfigConverter<T> {

    private final Class<T> valueType;

    /**
     * @param valueType enum type this converter is associated to
     * @throws NullPointerException if {@code valueType} is {@code null}
     */
    public EnumConverter(@NonNull Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType, "valueType must not be null");
    }

    @Nullable
    @Override
    public T convert(@NonNull String value) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
