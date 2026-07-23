// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.internal;

import com.swirlds.base.ArgumentUtils;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

class ConfigurationImpl implements Configuration, ConfigLifecycle {

    private final ConfigPropertiesService propertiesService;

    private final ConverterService converterService;

    private final ConfigDataService configDataService;

    private final ConfigValidationService validationService;

    private boolean initialized = false;

    ConfigurationImpl(@NonNull final ConfigPropertiesService propertiesService, @NonNull final ConverterService converterService, @NonNull final ConfigValidationService validationService) {
        this.propertiesService = Objects.requireNonNull(propertiesService, "propertiesService must not be null");
        this.converterService = Objects.requireNonNull(converterService, "converterService must not be null");
        this.validationService = Objects.requireNonNull(validationService, "validationService must not be null");
        this.configDataService = new ConfigDataService(this, converterService);
    }

    @NonNull
    @Override
    public Stream<String> getPropertyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean exists(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isListValue(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Nullable
    @Override
    public <T> T getValue(@NonNull final String propertyName, @NonNull final Class<T> propertyType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public <T> T getValue(@NonNull final String propertyName, @NonNull final Class<T> propertyType, @Nullable final T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public String getValue(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public String getValue(@NonNull final String propertyName, @Nullable final String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public List<String> getValues(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public List<String> getValues(@NonNull final String propertyName, @Nullable final List<String> defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public <T> List<T> getValues(@NonNull final String propertyName, @NonNull final Class<T> propertyType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public <T> List<T> getValues(@NonNull final String propertyName, @NonNull final Class<T> propertyType, @Nullable final List<T> defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an immutable set with a stable iteration order out of the provided collection.
     * @param collection a nullable collection
     * @param propertyType a non-null type of elements in the collection
     * @return null, or a set with a stable iteration order
     * @param <T> the type of elements in the set
     */
    private <T> Set<T> createStableSet(@Nullable final Collection<T> collection, @NonNull final Class<T> propertyType) {
        if (collection == null) {
            return null;
        }
        if (collection.isEmpty()) {
            return Collections.emptySet();
        }
        if (Enum.class.isAssignableFrom(propertyType)) {
            return Collections.unmodifiableSet(EnumSet.copyOf((Collection<? extends Enum>) collection));
        }
        if (Comparable.class.isAssignableFrom(propertyType)) {
            return Collections.unmodifiableSortedSet(new TreeSet<>(collection));
        }
        // For non-sortable elements, we retain the order in which they're listed in the original collection
        return Collections.unmodifiableSet(new LinkedHashSet<>(collection));
    }

    @Override
    @Nullable
    public Set<String> getValueSet(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Set<String> getValueSet(@NonNull final String propertyName, @Nullable final Set<String> defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public <T> Set<T> getValueSet(@NonNull final String propertyName, @NonNull final Class<T> propertyType) throws NoSuchElementException, IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public <T> Set<T> getValueSet(@NonNull final String propertyName, @NonNull final Class<T> propertyType, @Nullable final Set<T> defaultValue) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public <T extends Record> T getConfigData(@NonNull final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Record> void addConfigDataType(@NonNull final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Collection<Class<? extends Record>> getConfigDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
