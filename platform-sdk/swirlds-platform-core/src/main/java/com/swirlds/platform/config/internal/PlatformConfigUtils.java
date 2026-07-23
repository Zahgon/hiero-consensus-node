// SPDX-License-Identifier: Apache-2.0
package com.swirlds.platform.config.internal;

import static com.swirlds.logging.legacy.LogMarker.CONFIG;
import static com.swirlds.logging.legacy.LogMarker.EXCEPTION;
import static com.swirlds.logging.legacy.LogMarker.STARTUP;
import com.swirlds.config.api.Configuration;
import com.swirlds.config.extensions.reflection.ConfigReflectionUtils;
import com.swirlds.config.extensions.sources.ConfigMapping;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * This class contains utility methods for the platform config.
 */
public class PlatformConfigUtils {

    private static final Logger logger = LogManager.getLogger(PlatformConfigUtils.class);

    public static final String SETTING_USED_FILENAME = "settingsUsed.txt";

    private static final String ERROR_CONFIGURATION_IS_NULL = "configuration should not be null";

    private static final String ERROR_DIRECTORY_IS_NULL = "directory should not be null";

    private static final String ERROR_STRING_BUILDER_IS_NULL = "stringBuilder should not be null";

    private PlatformConfigUtils() {
        // Utility class
    }

    public static void checkConfiguration(@NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logs all configuration properties that are not known by any configuration data type as
     * {@code DEBUG} events; it is harmless to provide extra properties but could be useful to
     * see these messages during development.
     */
    private static void logNotKnownConfigProperties(@NonNull final Configuration configuration, @NonNull final Set<String> configNames) {
        ConfigMappings.MAPPINGS.stream().map(ConfigMapping::originalName).forEach(configNames::add);
        configuration.getPropertyNames().filter(name -> !configNames.contains(name)).forEach(name -> {
            final String message = "Configuration property '%s' is not used by any configuration data type".formatted(name);
            logger.debug(CONFIG.getMarker(), message);
        });
    }

    static void logAppliedMappedProperties(@NonNull final Set<String> configNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collects all configuration property names from all sources.
     *
     * @return the set of all configuration property names
     */
    @NonNull
    private static Set<String> getConfigNames(@NonNull final Configuration configuration) {
        return configuration.getConfigDataTypes().stream().flatMap(configDataType -> {
            final String propertyNamePrefix = ConfigReflectionUtils.getNamePrefixForConfigDataRecord(configDataType);
            return Arrays.stream(configDataType.getRecordComponents()).map(component -> ConfigReflectionUtils.getPropertyNameForConfigDataProperty(propertyNamePrefix, component));
        }).collect(Collectors.toSet());
    }

    public static void writeSettingsUsed(@NonNull final Path directory, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void generateSettingsUsed(@NonNull final StringBuilder stringBuilder, @NonNull final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
