// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.converters;

import com.swirlds.config.api.converter.ConfigConverter;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * Concrete {@link ConfigConverter} implementation that provides the support for {@link URL} values in the
 * configuration.
 */
public final class UrlConverter implements ConfigConverter<URL> {

    @Override
    public URL convert(@NonNull final String value) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
