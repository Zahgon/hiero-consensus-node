// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.validators.annotation.internal;

import com.swirlds.config.api.Configuration;
import com.swirlds.config.api.validation.ConfigValidator;
import com.swirlds.config.api.validation.ConfigViolation;
import com.swirlds.config.api.validation.annotation.Negative;
import com.swirlds.config.extensions.reflection.ConfigReflectionUtils;
import com.swirlds.config.impl.internal.ConfigNumberUtils;
import com.swirlds.config.impl.validators.DefaultConfigViolation;
import java.util.stream.Stream;

/**
 * A {@link ConfigValidator} implementation which checks all config data objects for the constraints annotation
 * {@link Negative}.
 */
public class NegativeConstraintsValidation implements ConfigValidator {

    @Override
    public Stream<ConfigViolation> validate(final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
