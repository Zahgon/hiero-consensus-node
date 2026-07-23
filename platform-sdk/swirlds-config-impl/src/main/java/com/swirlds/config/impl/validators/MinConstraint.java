// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.validators;

import com.swirlds.config.api.validation.ConfigPropertyConstraint;
import com.swirlds.config.api.validation.ConfigViolation;
import com.swirlds.config.api.validation.PropertyMetadata;
import com.swirlds.config.impl.internal.ConfigNumberUtils;
import java.util.Objects;

/**
 * An implementation of {@link ConfigPropertyConstraint} that will result in a violation if the property value is lower
 * than a defined minimum value.
 *
 * @param <T> type of the property value
 */
public class MinConstraint<T extends Number> implements ConfigPropertyConstraint<T> {

    private final T min;

    /**
     * Creates the constraint.
     *
     * @param min the minimum value that is allowed
     */
    public MinConstraint(final T min) {
        this.min = min;
    }

    @Override
    public ConfigViolation check(final PropertyMetadata<T> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
