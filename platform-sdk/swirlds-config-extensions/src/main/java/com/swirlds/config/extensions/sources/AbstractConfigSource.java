// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.extensions.sources;

import com.swirlds.base.ArgumentUtils;
import com.swirlds.config.api.source.ConfigSource;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/**
 * Abstract implementation of {@link ConfigSource}.
 */
public abstract class AbstractConfigSource implements ConfigSource {

    /**
     * Provides all properties of this config source as {@link Map} instance.
     *
     * @return all properties of this config
     */
    protected abstract Map<String, String> getInternalProperties();

    @NonNull
    @Override
    public final Set<String> getPropertyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getValue(@NonNull final String propertyName) {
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
}
