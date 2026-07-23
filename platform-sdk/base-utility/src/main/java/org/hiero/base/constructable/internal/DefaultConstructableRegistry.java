// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable.internal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.hiero.base.constructable.ClassConstructorPair;
import org.hiero.base.constructable.ConstructableRegistry;
import org.hiero.base.constructable.ConstructableRegistryException;
import org.hiero.base.constructable.ConstructorRegistry;
import org.hiero.base.constructable.NoArgsConstructor;
import org.hiero.base.constructable.RuntimeConstructable;

public class DefaultConstructableRegistry implements ConstructableRegistry {

    private final Map<Class<?>, GenericConstructorRegistry<?>> allRegistries = new ConcurrentHashMap<>();

    @Override
    @SuppressWarnings("unchecked")
    public <T> ConstructorRegistry<T> getRegistry(final Class<T> constructorType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NoArgsConstructor getConstructor(final long classId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends RuntimeConstructable> T createObject(final long classId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerConstructable(final ClassConstructorPair pair) throws ConstructableRegistryException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private <T> GenericConstructorRegistry<T> getOrCreate(final Class<T> constructor) {
        return (GenericConstructorRegistry<T>) allRegistries.computeIfAbsent(constructor, GenericConstructorRegistry::new);
    }
}
