// SPDX-License-Identifier: Apache-2.0
package com.swirlds.logging.api.internal.configuration;

import com.swirlds.config.api.converter.ConfigConverter;
import com.swirlds.logging.api.internal.level.MarkerState;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;

/**
 * A class that implements the {@link ConfigConverter} interface for converting configuration values to {@link MarkerState}.
 * It is used to convert strings to {@link MarkerState} enum values based on the string representation.
 *
 * @see ConfigConverter
 * @see MarkerState
 */
public class MarkerStateConverter implements ConfigConverter<MarkerState> {

    @Nullable
    @Override
    public MarkerState convert(@NonNull final String value) throws IllegalArgumentException, NullPointerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
