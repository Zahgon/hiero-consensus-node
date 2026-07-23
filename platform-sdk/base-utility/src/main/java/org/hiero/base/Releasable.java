// SPDX-License-Identifier: Apache-2.0
package org.hiero.base;

import org.hiero.base.exceptions.ReferenceCountException;

/**
 * A Releasable object is an object that expects to be deleted when it is done being used.
 * This paradigm is needed when objects manage resources that are not automatically cleaned
 * by the java garbage collector.
 */
public interface Releasable {

    default boolean release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isDestroyed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfDestroyed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void throwIfDestroyed(final String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
