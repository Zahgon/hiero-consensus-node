// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.impl.internal;

import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * This service provides instances of config data objects (see {@link com.swirlds.config.api.ConfigData} for a detailed
 * description).
 */
class ConfigDataService implements ConfigLifecycle {

    /**
     * The factory that create data object instances.
     */
    private final ConfigDataFactory configDataFactory;

    /**
     * A set of all registered data object types.
     */
    private final Queue<Class<? extends Record>> registeredTypes;

    /**
     * A map that contains all created data objects.
     */
    private final Map<Class<? extends Record>, Record> configDataCache;

    /**
     * Defines if the service is initialized.
     */
    private boolean initialized = false;

    ConfigDataService(@NonNull final Configuration configuration, @NonNull final ConverterService converterService) {
        this.configDataFactory = new ConfigDataFactory(configuration, converterService);
        configDataCache = new HashMap<>();
        registeredTypes = new ConcurrentLinkedQueue<>();
    }

    <T extends Record> void addConfigDataType(@NonNull final Class<T> type) {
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

    @NonNull
    <T extends Record> T getConfigData(@NonNull final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public Collection<Class<? extends Record>> getConfigDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
