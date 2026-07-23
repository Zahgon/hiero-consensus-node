// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.extensions.reflection;

import com.swirlds.config.api.ConfigData;
import com.swirlds.config.api.ConfigProperty;
import com.swirlds.config.api.Configuration;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.RecordComponent;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Some methods that are needed for the initialization of the config that internally use reflection.
 */
public final class ConfigReflectionUtils {

    private ConfigReflectionUtils() {
    }

    public static Type getSingleGenericTypeArgument(final ParameterizedType parameterizedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isPublic(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getPropertyNameForConfigDataProperty(final String prefix, final RecordComponent component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getPropertyNameForConfigDataProperty(final String prefix, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getNamePrefixForConfigDataRecord(final AnnotatedElement type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends Annotation, V> List<AnnotatedProperty<A, V>> getAllMatchingPropertiesForConstraintAnnotation(final Class<A> constraintAnnotationType, final Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a {@link AnnotatedProperty} for the given values.
     *
     * @param annotationType the type of the annotation
     * @param configuration  the configuration
     * @param component      the component
     * @param <A>            type of the annotation
     * @param <V>            type of the value
     * @return the AnnotatedProperty
     */
    private static <A extends Annotation, V> AnnotatedProperty<A, V> createData(final Class<A> annotationType, final Configuration configuration, final RecordComponent component) {
        try {
            final A annotation = component.getAnnotation(annotationType);
            final Class<? extends Record> recordType = (Class<? extends Record>) component.getDeclaringRecord();
            final String propertyNamePrefix = getNamePrefixForConfigDataRecord(recordType);
            final Object recordInstance = configuration.getConfigData(recordType);
            final V propertyValue;
            propertyValue = (V) component.getAccessor().invoke(recordInstance);
            final String propertyName = getPropertyNameForConfigDataProperty(propertyNamePrefix, component);
            final Class<V> propertyType = (Class<V>) component.getType();
            return new AnnotatedProperty<>(annotation, component, propertyName, propertyValue, propertyType);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new IllegalArgumentException("Can not get the needed metadata for the given type", e);
        }
    }

    public record AnnotatedProperty<A extends Annotation, V>(A annotation, RecordComponent component, String propertyName, V propertyValue, Class<V> propertyType) {
    }
}
