// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.config;

import static org.hiero.base.file.FileUtils.getAbsolutePath;
import com.swirlds.config.api.Configuration;
import com.swirlds.config.api.ConfigurationBuilder;
import com.swirlds.config.api.source.ConfigSource;
import com.swirlds.config.extensions.sources.LegacyFileConfigSource;
import com.swirlds.platform.config.internal.ConfigMappings;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Path;

/**
 * A utility class for building a basic configuration with the default configuration sources and paths.
 * <p>
 * Can be used in cli tools to build a basic configuration.
 */
public class DefaultConfiguration {

    private DefaultConfiguration() {
        // Avoid instantiation for utility class
    }

    @NonNull
    public static Configuration buildBasicConfiguration(@NonNull final ConfigurationBuilder configurationBuilder) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Configuration buildBasicConfiguration(@NonNull final ConfigurationBuilder configurationBuilder, @NonNull final Path settingsPath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
