// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.internal;

import com.swirlds.base.ArgumentUtils;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

/**
 * Service that provides all loaded config properties.
 */
class ConfigPropertiesService implements ConfigLifecycle {

    /**
     * stores all config properties.
     */
    private final Map<String, String> internalProperties;

    /**
     * stores all config properties.
     */
    private final Map<String, List<String>> internalListProperties;

    /**
     * The services that is used to load all properties in the correct order.
     */
    private final ConfigSourceService configSourceService;

    /**
     * Defines if this service is initialized.
     */
    private boolean initialized = false;

    ConfigPropertiesService(@NonNull final ConfigSourceService configSourceService) {
        this.configSourceService = Objects.requireNonNull(configSourceService, "configSourceService must not be null");
        internalProperties = new HashMap<>();
        internalListProperties = new HashMap<>();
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

    @NonNull
    Stream<String> getPropertyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean containsKey(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    String getProperty(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isListProperty(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    List<String> getListProperty(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
