// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable;

import java.util.function.Supplier;

/**
 * @deprecated see {@link ConstructableRegistry#registerConstructable(ClassConstructorPair)}
 */
@Deprecated(forRemoval = true)
public class ClassConstructorPair {

    private final Class<? extends RuntimeConstructable> aClass;

    private final Supplier<? extends RuntimeConstructable> constructor;

    public ClassConstructorPair(final Class<? extends RuntimeConstructable> aClass, final Supplier<? extends RuntimeConstructable> constructor) {
        this.aClass = aClass;
        this.constructor = constructor;
    }

    public Class<? extends RuntimeConstructable> getConstructableClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Supplier<? extends RuntimeConstructable> getConstructor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean classEquals(ClassConstructorPair pair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
