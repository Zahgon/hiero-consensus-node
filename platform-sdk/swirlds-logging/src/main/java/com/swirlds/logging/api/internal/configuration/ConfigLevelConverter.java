// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal.configuration;

import com.swirlds.config.api.converter.ConfigConverter;
import com.swirlds.logging.api.internal.level.ConfigLevel;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A class that implements the {@link ConfigConverter} interface for converting configuration values to {@link ConfigLevel}.
 * It is used to convert strings to {@link ConfigLevel} enum values based on the string representation.
 *
 * @see ConfigConverter
 * @see ConfigLevel
 */
public class ConfigLevelConverter implements ConfigConverter<ConfigLevel> {

    @Nullable
    @Override
    public ConfigLevel convert(@NonNull final String value) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
