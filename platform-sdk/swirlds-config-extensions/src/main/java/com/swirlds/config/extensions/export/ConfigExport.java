// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.extensions.export;

import com.swirlds.config.api.Configuration;
import com.swirlds.config.extensions.reflection.ConfigReflectionUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.RecordComponent;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Class that provides functionality to print information about the config.
 */
public final class ConfigExport {

    private static final String ERROR_CONFIGURATION_IS_NULL = "configuration should not be null";

    private static final String ERROR_PRINT_STREAM_IS_NULL = "printStream should not be null";

    private static final String ERROR_BUILDER_IS_NULL = "builder should not be null";

    private static final String ERROR_LINE_CONSUMER_IS_NULL = "lineConsumer should not be null";

    private ConfigExport() {
    }

    public static void printConfig(@NonNull final Configuration configuration, @NonNull final Consumer<String> lineConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void printConfig(@NonNull final Configuration configuration, @NonNull final OutputStream printStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> Set<T> combine(final Collection<T> set1, final Collection<T> set2) {
        return Stream.concat(set1.stream(), set2.stream()).collect(Collectors.toSet());
    }

    private static String buildLine(final String name, final Object value, final int maxValueLength, final String suffix) {
        final String valueString = String.valueOf(value);
        return name + ", " + valueString + createSpaces(valueString, maxValueLength) + suffix;
    }

    public static void addConfigContents(@NonNull final Configuration configuration, @NonNull final StringBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<String, Object> getPropertiesForConfigDataRecords(final Configuration configuration) {
        final Map<String, Object> map = new HashMap<>();
        configuration.getConfigDataTypes().forEach(configDataType -> putValuesInMap(configuration.getConfigData(configDataType), map));
        return map;
    }

    private static void putValuesInMap(final Record configData, final Map<String, Object> map) {
        final Class<? extends Record> configDataType = configData.getClass();
        final String propertyNamePrefix = ConfigReflectionUtils.getNamePrefixForConfigDataRecord(configDataType);
        Arrays.stream(configDataType.getRecordComponents()).forEach(component -> {
            final String name = ConfigReflectionUtils.getPropertyNameForConfigDataProperty(propertyNamePrefix, component);
            final Object value = getComponentValue(configData, component);
            map.put(name, value);
        });
    }

    private static Object getComponentValue(final Record configData, final RecordComponent component) {
        try {
            return component.getAccessor().invoke(configData);
        } catch (final Exception e) {
            throw new IllegalStateException("Can not access config value for record type '" + component.getClass() + "." + component.getAccessor().getName() + "'", e);
        }
    }

    private static String createSpaces(final String value, final int maxLength) {
        final int padCount = Math.max(0, maxLength - value.length());
        return " ".repeat(padCount);
    }

    private static int getMaxPropertyLength(final Set<?> values) {
        return values.stream().map(String::valueOf).mapToInt(String::length).max().orElse(0);
    }
}
