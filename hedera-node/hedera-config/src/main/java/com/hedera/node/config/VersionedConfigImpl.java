// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.config;

import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

/**
 * Implementation of {@link VersionedConfiguration} that wraps a {@link Configuration} and a version.
 */
public class VersionedConfigImpl implements VersionedConfiguration {

    private final Configuration wrappedConfig;

    private final long version;

    public VersionedConfigImpl(@NonNull final Configuration wrappedConfig, final long version) {
        this.wrappedConfig = Objects.requireNonNull(wrappedConfig, "wrappedConfig must not be null");
        this.version = version;
    }

    @Override
    public long getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Stream<String> getPropertyNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean exists(@NonNull final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isListValue(@NonNull final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getValue(@NonNull final String s) throws NoSuchElementException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getValue(@NonNull final String s, final String s1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getValue(@NonNull final String s, @NonNull final Class<T> aClass) throws NoSuchElementException, IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getValue(@NonNull final String s, @NonNull final Class<T> aClass, final T t) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getValues(@NonNull final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getValues(@NonNull final String s, final List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> getValues(@NonNull final String s, @NonNull final Class<T> aClass) throws NoSuchElementException, IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> getValues(@NonNull final String s, @NonNull final Class<T> aClass, final List<T> list) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public <T extends Record> T getConfigData(@NonNull final Class<T> aClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Collection<Class<? extends Record>> getConfigDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> getValueSet(@NonNull String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> getValueSet(@NonNull String propertyName, @Nullable Set<String> defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Set<T> getValueSet(@NonNull String propertyName, @NonNull Class<T> propertyType) throws NoSuchElementException, IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Set<T> getValueSet(@NonNull String propertyName, @NonNull Class<T> propertyType, @Nullable Set<T> defaultValue) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
