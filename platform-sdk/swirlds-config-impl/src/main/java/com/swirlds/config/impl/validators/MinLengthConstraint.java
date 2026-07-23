// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.validators;

import com.swirlds.config.api.validation.ConfigPropertyConstraint;
import com.swirlds.config.api.validation.ConfigViolation;
import com.swirlds.config.api.validation.PropertyMetadata;
import java.util.Objects;

/**
 * Implementation of {@link ConfigPropertyConstraint} that results in a violation if the property value has less
 * characters than the defined length.
 */
public class MinLengthConstraint implements ConfigPropertyConstraint<String> {

    private final int minLength;

    /**
     * Creates the constraint.
     *
     * @param minLength the minimal allowed length
     */
    public MinLengthConstraint(final int minLength) {
        this.minLength = minLength;
    }

    @Override
    public ConfigViolation check(final PropertyMetadata<String> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
