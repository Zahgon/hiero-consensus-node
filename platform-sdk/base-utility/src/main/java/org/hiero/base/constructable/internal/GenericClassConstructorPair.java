// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.constructable.internal;

import org.hiero.base.constructable.RuntimeConstructable;

/**
 * A {@link RuntimeConstructable} class with its constructor
 *
 * @param constructable
 * 		a {@link RuntimeConstructable} class
 * @param constructor
 * 		its constructor
 * @param <T>
 * 		the type of constructor
 */
public record GenericClassConstructorPair<T>(Class<? extends RuntimeConstructable> constructable, T constructor) {

    public boolean classEquals(final GenericClassConstructorPair<?> pair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
