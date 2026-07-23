// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.api;

import com.swirlds.config.api.converter.ConfigConverter;
import com.swirlds.config.api.source.ConfigSource;
import com.swirlds.config.api.validation.ConfigValidator;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collections;
import java.util.Set;

/**
 * The {@link ConfigurationExtension} is used to extend the configuration api with additional configuration types,
 * converters, validators and sources. This is useful for plugins or modules that want to add their own configuration
 * types to the configuration api.
 *
 * The extension will be discovered by the configuration api using SPI (Service Provider Interface) and must be
 * registered in the {@code module-info.java} file of the module that contains the extension.
 */
public interface ConfigurationExtension {

    @NonNull
    default Set<Class<? extends Record>> getConfigDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Set<ConverterPair<?>> getConverters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Set<ConfigValidator> getValidators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    default Set<ConfigSource> getConfigSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A pair of type and its corresponding converter.
     *
     * @param type type to convert
     * @param converter converter to use
     * @param <T> type to convert
     */
    record ConverterPair<T>(@NonNull Class<T> type, @NonNull ConfigConverter<T> converter) {

        public static <T> ConverterPair<T> of(Class<T> type, ConfigConverter<T> converter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
