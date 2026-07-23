// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable;

import org.hiero.base.constructable.internal.DefaultConstructableRegistry;
import org.hiero.base.constructable.internal.GenericConstructorRegistry;

/**
 * Creates instances of {@link ConstructableRegistry} and {@link ConstructorRegistry}
 */
public final class ConstructableRegistryFactory {

    private ConstructableRegistryFactory() {
    }

    public static ConstructableRegistry createConstructableRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ConstructorRegistry<T> createConstructorRegistry(final Class<T> constructorType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
