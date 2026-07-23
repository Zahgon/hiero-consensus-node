// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.validators;

import com.swirlds.config.api.validation.ConfigViolation;
import com.swirlds.config.api.validation.PropertyMetadata;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Objects;

/**
 * An immutable default implementation of {@link ConfigViolation}.
 *
 * @param propertyName the name of the property that causes the violation
 * @param value        the value of the property that causes the violation
 * @param exists       defines whether the property that caused the violation exists
 * @param message      message of the violation
 */
public record DefaultConfigViolation(String propertyName, String value, boolean exists, String message) implements ConfigViolation {

    public static ConfigViolation of(@NonNull final PropertyMetadata<?> metadata, final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPropertyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPropertyValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean propertyExists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
