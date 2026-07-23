// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.extensions.sources;

import com.swirlds.base.ArgumentUtils;
import com.swirlds.config.api.source.ConfigSource;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/**
 * A {@link com.swirlds.config.api.source.ConfigSource} implementation that provides values from the system properties.
 * The class is defined as a singleton.
 */
public final class SystemEnvironmentConfigSource implements ConfigSource {

    private static SystemEnvironmentConfigSource instance;

    private SystemEnvironmentConfigSource() {
    }

    public static SystemEnvironmentConfigSource getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public Set<String> getPropertyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getValue(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isListProperty(@NonNull final String propertyName) throws NoSuchElementException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public List<String> getListValue(@NonNull final String propertyName) throws NoSuchElementException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getOrdinal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
