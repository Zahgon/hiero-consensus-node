// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.validators;

import com.swirlds.config.api.converter.ConfigConverter;
import com.swirlds.config.api.validation.ConfigPropertyConstraint;
import com.swirlds.config.api.validation.ConfigViolation;
import com.swirlds.config.api.validation.PropertyMetadata;
import java.util.Objects;

/**
 * Implementation of {@link ConfigPropertyConstraint} that results in a violation if the value of the property can not be
 * converted.
 *
 * @param <T> type of the value
 */
public class PropertyValueConvertableConstraint<T> implements ConfigPropertyConstraint<T> {

    @Override
    public ConfigViolation check(final PropertyMetadata<T> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
