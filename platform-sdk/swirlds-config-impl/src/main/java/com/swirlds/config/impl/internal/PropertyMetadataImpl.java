// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.internal;

import com.swirlds.config.api.converter.ConfigConverter;
import com.swirlds.config.api.validation.PropertyMetadata;

/**
 * Implementation of the {@link PropertyMetadata} interface.
 *
 * @param name      the property name
 * @param value     the property value
 * @param valueType the property type
 * @param present   true if the property is present
 * @param converter the converter for the property
 * @param <T>       the type
 */
public record PropertyMetadataImpl<T>(String name, String value, Class<T> valueType, boolean present, ConfigConverter<T> converter) implements PropertyMetadata<T> {

    @Override
    public String getRawValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<T> getValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigConverter<T> getConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean exists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
